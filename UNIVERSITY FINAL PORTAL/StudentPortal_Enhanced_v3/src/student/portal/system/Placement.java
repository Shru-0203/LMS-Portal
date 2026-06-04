package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Placement extends JFrame implements ActionListener {
    
    String rollno;
    JTable table;
    JButton btnAdd, btnBack;
    JLabel lblPlaced, lblCTC, lblCompany;
    
    Placement(String rollno) {
        this.rollno = rollno;
        
        setSize(1200, 750);
        setLocation(150, 30);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 73, 94));
        headerPanel.setBounds(0, 0, 1200, 80);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel heading = new JLabel("Placement Status");
        heading.setBounds(30, 15, 350, 50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);
        
        JLabel subheading = new JLabel("Track your placement applications and offers");
        subheading.setBounds(30, 60, 400, 20);
        subheading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subheading.setForeground(Color.WHITE);
        headerPanel.add(subheading);
        
        // Placement Status Panel
        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(Color.WHITE);
        statusPanel.setBounds(50, 120, 1100, 120);
        statusPanel.setLayout(null);
        statusPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(52, 73, 94), 2),
            "Current Placement Status",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(52, 73, 94)
        ));
        add(statusPanel);
        
        // Placement Status
        JLabel placedLabel = new JLabel("Status:");
        placedLabel.setBounds(50, 50, 100, 30);
        placedLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statusPanel.add(placedLabel);
        
        lblPlaced = new JLabel("Not Placed");
        lblPlaced.setBounds(150, 50, 200, 30);
        lblPlaced.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPlaced.setForeground(new Color(231, 76, 60));
        statusPanel.add(lblPlaced);
        
        // Company
        JLabel companyLabel = new JLabel("Company:");
        companyLabel.setBounds(400, 50, 100, 30);
        companyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statusPanel.add(companyLabel);
        
        lblCompany = new JLabel("-");
        lblCompany.setBounds(510, 50, 250, 30);
        lblCompany.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblCompany.setForeground(new Color(52, 73, 94));
        statusPanel.add(lblCompany);
        
        // CTC
        JLabel ctcLabel = new JLabel("Package:");
        ctcLabel.setBounds(800, 50, 100, 30);
        ctcLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statusPanel.add(ctcLabel);
        
        lblCTC = new JLabel("-");
        lblCTC.setBounds(900, 50, 150, 30);
        lblCTC.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblCTC.setForeground(new Color(46, 204, 113));
        statusPanel.add(lblCTC);
        
        // Load placement status
        loadPlacementStatus();
        
        // Application History Label
        JLabel historyLabel = new JLabel("Application History");
        historyLabel.setBounds(50, 260, 300, 30);
        historyLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        historyLabel.setForeground(new Color(52, 73, 94));
        add(historyLabel);
        
        // Applications Table
        String[] columns = {"Company", "Role", "Applied Date", "Status", "Interview Date", "Package (LPA)", "Remarks"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);
        
        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(150);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(110);
        table.getColumnModel().getColumn(5).setPreferredWidth(90);
        table.getColumnModel().getColumn(6).setPreferredWidth(200);
        
        // Custom renderer for status column
        table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (value != null) {
                    String status = value.toString();
                    if (status.equals("Selected")) {
                        c.setBackground(new Color(46, 204, 113));
                        c.setForeground(Color.WHITE);
                    } else if (status.equals("Pending")) {
                        c.setBackground(new Color(241, 196, 15));
                        c.setForeground(Color.WHITE);
                    } else if (status.equals("Shortlisted")) {
                        c.setBackground(new Color(52, 152, 219));
                        c.setForeground(Color.WHITE);
                    } else if (status.equals("Rejected")) {
                        c.setBackground(new Color(231, 76, 60));
                        c.setForeground(Color.WHITE);
                    } else {
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                }
                
                if (isSelected) {
                    c.setBackground(table.getSelectionBackground());
                    c.setForeground(table.getSelectionForeground());
                }
                
                return c;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 300, 1100, 350);
        add(scrollPane);
        
        // Load placement applications
        loadApplications(model);
        
        // Buttons
        btnAdd = new JButton("Add Application");
        btnAdd.setBounds(400, 670, 180, 40);
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdd.setFocusPainted(false);
        btnAdd.setBorderPainted(false);
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAdd.addActionListener(this);
        add(btnAdd);
        
        btnBack = new JButton("Back");
        btnBack.setBounds(620, 670, 180, 40);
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
    
    private void loadPlacementStatus() {
        try {
            Conn c = new Conn();
            String query = "select * from placement_status where rollno='" + rollno + "'";
            ResultSet rs = c.s.executeQuery(query);
            
            if (rs.next()) {
                String placed = rs.getString("is_placed");
                if (placed.equals("Yes")) {
                    lblPlaced.setText("Placed");
                    lblPlaced.setForeground(new Color(46, 204, 113));
                    lblCompany.setText(rs.getString("company"));
                    lblCTC.setText(rs.getString("package") + " LPA");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void loadApplications(DefaultTableModel model) {
        try {
            Conn c = new Conn();
            String query = "select * from placement_applications where rollno='" + rollno + "' order by applied_date desc";
            ResultSet rs = c.s.executeQuery(query);
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("company"),
                    rs.getString("role"),
                    rs.getString("applied_date"),
                    rs.getString("status"),
                    rs.getString("interview_date"),
                    rs.getString("package"),
                    rs.getString("remarks")
                };
                model.addRow(row);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading placement data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnAdd) {
            new AddPlacementApplication(rollno, this);
        } else if (ae.getSource() == btnBack) {
            setVisible(false);
        }
    }
    
    public void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        loadApplications(model);
        loadPlacementStatus();
    }
}
