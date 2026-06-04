package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ApplyLeave extends JFrame implements ActionListener {
    
    String rollno;
    JTextField tfFromDate, tfToDate;
    JTextArea taReason;
    JButton btnApply, btnBack;
    JTable table;
    JComboBox<String> leaveType;
    
    ApplyLeave(String rollno) {
        this.rollno = rollno;
        
        setSize(1100, 750);
        setLocation(200, 30);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(230, 126, 34));
        headerPanel.setBounds(0, 0, 1100, 80);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel heading = new JLabel("Leave Application");
        heading.setBounds(30, 15, 350, 50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);
        
        // Apply Leave Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBounds(50, 120, 500, 400);
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(230, 126, 34), 2),
            "Apply for Leave",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(230, 126, 34)
        ));
        add(formPanel);
        
        // Leave Type
        JLabel typeLabel = new JLabel("Leave Type:");
        typeLabel.setBounds(30, 50, 120, 25);
        typeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(typeLabel);
        
        String[] types = {"Sick Leave", "Casual Leave", "Emergency Leave", "Personal Leave"};
        leaveType = new JComboBox<>(types);
        leaveType.setBounds(160, 50, 300, 30);
        leaveType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        leaveType.setBackground(Color.WHITE);
        formPanel.add(leaveType);
        
        // From Date
        JLabel fromLabel = new JLabel("From Date:");
        fromLabel.setBounds(30, 100, 120, 25);
        fromLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(fromLabel);
        
        tfFromDate = new JTextField();
        tfFromDate.setBounds(160, 100, 300, 30);
        tfFromDate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tfFromDate.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(tfFromDate);
        
        JLabel fromHint = new JLabel("(YYYY-MM-DD)");
        fromHint.setBounds(160, 135, 120, 15);
        fromHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        fromHint.setForeground(Color.GRAY);
        formPanel.add(fromHint);
        
        // To Date
        JLabel toLabel = new JLabel("To Date:");
        toLabel.setBounds(30, 160, 120, 25);
        toLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(toLabel);
        
        tfToDate = new JTextField();
        tfToDate.setBounds(160, 160, 300, 30);
        tfToDate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tfToDate.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(tfToDate);
        
        JLabel toHint = new JLabel("(YYYY-MM-DD)");
        toHint.setBounds(160, 195, 120, 15);
        toHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        toHint.setForeground(Color.GRAY);
        formPanel.add(toHint);
        
        // Reason
        JLabel reasonLabel = new JLabel("Reason:");
        reasonLabel.setBounds(30, 220, 120, 25);
        reasonLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(reasonLabel);
        
        taReason = new JTextArea();
        taReason.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        taReason.setLineWrap(true);
        taReason.setWrapStyleWord(true);
        taReason.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JScrollPane reasonScroll = new JScrollPane(taReason);
        reasonScroll.setBounds(160, 220, 300, 100);
        formPanel.add(reasonScroll);
        
        // Apply Button
        btnApply = new JButton("Submit Application");
        btnApply.setBounds(160, 340, 300, 40);
        btnApply.setBackground(new Color(46, 204, 113));
        btnApply.setForeground(Color.WHITE);
        btnApply.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnApply.setFocusPainted(false);
        btnApply.setBorderPainted(false);
        btnApply.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnApply.addActionListener(this);
        formPanel.add(btnApply);
        
        // Leave History Table
        JLabel historyLabel = new JLabel("Leave Application History");
        historyLabel.setBounds(570, 120, 300, 30);
        historyLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        historyLabel.setForeground(new Color(52, 73, 94));
        add(historyLabel);
        
        String[] columns = {"Leave Type", "From Date", "To Date", "Status", "Applied On"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);
        
        // Custom renderer for status column
        table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (value != null) {
                    String status = value.toString();
                    if (status.equals("Approved")) {
                        c.setBackground(new Color(46, 204, 113));
                        c.setForeground(Color.WHITE);
                    } else if (status.equals("Pending")) {
                        c.setBackground(new Color(241, 196, 15));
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
        scrollPane.setBounds(570, 160, 480, 360);
        add(scrollPane);
        
        // Load leave history
        loadLeaveHistory(model);
        
        // Back Button
        btnBack = new JButton("Back to Dashboard");
        btnBack.setBounds(50, 670, 200, 40);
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
    
    private void loadLeaveHistory(DefaultTableModel model) {
        try {
            Conn c = new Conn();
            String query = "select * from leaves where rollno='" + rollno + "' order by applied_date desc";
            ResultSet rs = c.s.executeQuery(query);
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("leave_type"),
                    rs.getString("from_date"),
                    rs.getString("to_date"),
                    rs.getString("status"),
                    rs.getString("applied_date")
                };
                model.addRow(row);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnApply) {
            String type = (String) leaveType.getSelectedItem();
            String fromDate = tfFromDate.getText();
            String toDate = tfToDate.getText();
            String reason = taReason.getText();
            
            if (fromDate.isEmpty() || toDate.isEmpty() || reason.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                Conn c = new Conn();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String appliedDate = sdf.format(new Date());
                
                String query = "insert into leaves (rollno, leave_type, from_date, to_date, reason, status, applied_date) values('" 
                    + rollno + "', '" + type + "', '" + fromDate + "', '" + toDate + "', '" 
                    + reason + "', 'Pending', '" + appliedDate + "')";
                
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(this, "Leave application submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear form
                tfFromDate.setText("");
                tfToDate.setText("");
                taReason.setText("");
                
                // Refresh table
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                model.setRowCount(0);
                loadLeaveHistory(model);
                
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error submitting leave application!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == btnBack) {
            setVisible(false);
        }
    }
}
