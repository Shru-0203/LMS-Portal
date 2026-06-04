package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FeesManagement extends JFrame implements ActionListener {
    
    String rollno;
    JTable table;
    JButton btnPay, btnBack;
    JLabel lblTotalFees, lblPaidFees, lblPendingFees;
    
    FeesManagement(String rollno) {
        this.rollno = rollno;
        
        setSize(1100, 700);
        setLocation(200, 50);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(46, 204, 113));
        headerPanel.setBounds(0, 0, 1100, 80);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel heading = new JLabel("Fees Management");
        heading.setBounds(30, 15, 350, 50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);
        
        // Summary Panel
        JPanel summaryPanel = new JPanel();
        summaryPanel.setBackground(Color.WHITE);
        summaryPanel.setBounds(50, 120, 1000, 120);
        summaryPanel.setLayout(null);
        summaryPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(46, 204, 113), 2),
            "Fees Summary",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(46, 204, 113)
        ));
        add(summaryPanel);
        
        // Total Fees
        JLabel totalLabel = new JLabel("Total Fees:");
        totalLabel.setBounds(50, 40, 150, 30);
        totalLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        summaryPanel.add(totalLabel);
        
        lblTotalFees = new JLabel("₹0");
        lblTotalFees.setBounds(200, 40, 150, 30);
        lblTotalFees.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotalFees.setForeground(new Color(41, 128, 185));
        summaryPanel.add(lblTotalFees);
        
        // Paid Fees
        JLabel paidLabel = new JLabel("Paid Fees:");
        paidLabel.setBounds(400, 40, 150, 30);
        paidLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        summaryPanel.add(paidLabel);
        
        lblPaidFees = new JLabel("₹0");
        lblPaidFees.setBounds(550, 40, 150, 30);
        lblPaidFees.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPaidFees.setForeground(new Color(46, 204, 113));
        summaryPanel.add(lblPaidFees);
        
        // Pending Fees
        JLabel pendingLabel = new JLabel("Pending Fees:");
        pendingLabel.setBounds(750, 40, 150, 30);
        pendingLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        summaryPanel.add(pendingLabel);
        
        lblPendingFees = new JLabel("₹0");
        lblPendingFees.setBounds(900, 40, 150, 30);
        lblPendingFees.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPendingFees.setForeground(new Color(231, 76, 60));
        summaryPanel.add(lblPendingFees);
        
        // Payment History Table
        JLabel historyLabel = new JLabel("Payment History");
        historyLabel.setBounds(50, 260, 200, 30);
        historyLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        historyLabel.setForeground(new Color(52, 73, 94));
        add(historyLabel);
        
        String[] columns = {"Semester", "Fee Type", "Amount", "Status", "Payment Date", "Transaction ID"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(35);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 300, 1000, 280);
        add(scrollPane);
        
        // Load fees data
        loadFeesData(model);
        
        // Buttons
        btnPay = new JButton("Pay Fees");
        btnPay.setBounds(350, 610, 180, 40);
        btnPay.setBackground(new Color(46, 204, 113));
        btnPay.setForeground(Color.WHITE);
        btnPay.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnPay.setFocusPainted(false);
        btnPay.setBorderPainted(false);
        btnPay.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnPay.addActionListener(this);
        add(btnPay);
        
        btnBack = new JButton("Back");
        btnBack.setBounds(570, 610, 180, 40);
        btnBack.setBackground(new Color(52, 73, 94));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(this);
        add(btnBack);
        
        setVisible(true);
    }
    
    private void loadFeesData(DefaultTableModel model) {
        try {
            Conn c = new Conn();
            
            // Calculate summary
            String summaryQuery = "select sum(amount) as total, sum(case when status='Paid' then amount else 0 end) as paid from fees where rollno='" + rollno + "'";
            ResultSet rsSum = c.s.executeQuery(summaryQuery);
            
            if (rsSum.next()) {
                int total = rsSum.getInt("total");
                int paid = rsSum.getInt("paid");
                int pending = total - paid;
                
                lblTotalFees.setText("₹" + total);
                lblPaidFees.setText("₹" + paid);
                lblPendingFees.setText("₹" + pending);
            }
            
            // Load payment history
            String query = "select * from fees where rollno='" + rollno + "' order by semester desc";
            ResultSet rs = c.s.executeQuery(query);
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("semester"),
                    rs.getString("fee_type"),
                    "₹" + rs.getString("amount"),
                    rs.getString("status"),
                    rs.getString("payment_date"),
                    rs.getString("transaction_id")
                };
                model.addRow(row);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading fees data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnPay) {
            new PayFees(rollno);
        } else if (ae.getSource() == btnBack) {
            setVisible(false);
        }
    }
}
