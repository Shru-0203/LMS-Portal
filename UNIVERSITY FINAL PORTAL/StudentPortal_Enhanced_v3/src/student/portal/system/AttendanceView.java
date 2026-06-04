package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AttendanceView extends JFrame implements ActionListener {
    
    String rollno;
    JTable table;
    JButton btnBack;
    JLabel lblOverallAttendance, lblTotalClasses, lblAttended;
    JProgressBar progressBar;
    
    AttendanceView(String rollno) {
        this.rollno = rollno;
        
        setSize(1100, 700);
        setLocation(200, 50);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(241, 196, 15));
        headerPanel.setBounds(0, 0, 1100, 80);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel heading = new JLabel("Attendance Record");
        heading.setBounds(30, 15, 350, 50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);
        
        // Summary Panel
        JPanel summaryPanel = new JPanel();
        summaryPanel.setBackground(Color.WHITE);
        summaryPanel.setBounds(50, 120, 1000, 180);
        summaryPanel.setLayout(null);
        summaryPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(241, 196, 15), 2),
            "Attendance Summary",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(241, 196, 15)
        ));
        add(summaryPanel);
        
        // Overall Attendance Percentage
        JLabel overallLabel = new JLabel("Overall Attendance:");
        overallLabel.setBounds(50, 50, 200, 30);
        overallLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        summaryPanel.add(overallLabel);
        
        lblOverallAttendance = new JLabel("0%");
        lblOverallAttendance.setBounds(260, 40, 150, 50);
        lblOverallAttendance.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblOverallAttendance.setForeground(new Color(46, 204, 113));
        summaryPanel.add(lblOverallAttendance);
        
        // Progress Bar
        progressBar = new JProgressBar(0, 100);
        progressBar.setBounds(450, 50, 500, 30);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        progressBar.setForeground(new Color(46, 204, 113));
        summaryPanel.add(progressBar);
        
        // Total Classes
        JLabel totalLabel = new JLabel("Total Classes:");
        totalLabel.setBounds(50, 110, 150, 25);
        totalLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        summaryPanel.add(totalLabel);
        
        lblTotalClasses = new JLabel("0");
        lblTotalClasses.setBounds(200, 110, 100, 25);
        lblTotalClasses.setFont(new Font("Segoe UI", Font.BOLD, 16));
        summaryPanel.add(lblTotalClasses);
        
        // Attended Classes
        JLabel attendedLabel = new JLabel("Attended:");
        attendedLabel.setBounds(350, 110, 100, 25);
        attendedLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        summaryPanel.add(attendedLabel);
        
        lblAttended = new JLabel("0");
        lblAttended.setBounds(450, 110, 100, 25);
        lblAttended.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblAttended.setForeground(new Color(46, 204, 113));
        summaryPanel.add(lblAttended);
        
        // Absent Classes
        JLabel absentLabel = new JLabel("Absent:");
        absentLabel.setBounds(600, 110, 100, 25);
        absentLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        summaryPanel.add(absentLabel);
        
        JLabel lblAbsent = new JLabel("0");
        lblAbsent.setBounds(680, 110, 100, 25);
        lblAbsent.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblAbsent.setForeground(new Color(231, 76, 60));
        summaryPanel.add(lblAbsent);
        
        // Subject-wise Attendance Table
        JLabel tableLabel = new JLabel("Subject-wise Attendance");
        tableLabel.setBounds(50, 320, 300, 30);
        tableLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tableLabel.setForeground(new Color(52, 73, 94));
        add(tableLabel);
        
        String[] columns = {"Subject Code", "Subject Name", "Total Classes", "Attended", "Absent", "Percentage"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);
        
        // Custom renderer for percentage column
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (value != null && value.toString().endsWith("%")) {
                    String percentStr = value.toString().replace("%", "");
                    try {
                        double percent = Double.parseDouble(percentStr);
                        if (percent >= 75) {
                            c.setBackground(new Color(46, 204, 113));
                        } else if (percent >= 65) {
                            c.setBackground(new Color(241, 196, 15));
                        } else {
                            c.setBackground(new Color(231, 76, 60));
                        }
                        c.setForeground(Color.WHITE);
                    } catch (NumberFormatException e) {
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
        scrollPane.setBounds(50, 360, 1000, 240);
        add(scrollPane);
        
        // Load attendance data
        loadAttendanceData(model, lblAbsent);
        
        // Back Button
        btnBack = new JButton("Back to Dashboard");
        btnBack.setBounds(450, 620, 200, 40);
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
    
    private void loadAttendanceData(DefaultTableModel model, JLabel lblAbsent) {
        try {
            Conn c = new Conn();
            
            // Load overall attendance
            String summaryQuery = "select sum(total_classes) as total, sum(attended) as attended from attendance where rollno='" + rollno + "'";
            ResultSet rsSum = c.s.executeQuery(summaryQuery);
            
            if (rsSum.next()) {
                int total = rsSum.getInt("total");
                int attended = rsSum.getInt("attended");
                int absent = total - attended;
                
                lblTotalClasses.setText(String.valueOf(total));
                lblAttended.setText(String.valueOf(attended));
                lblAbsent.setText(String.valueOf(absent));
                
                if (total > 0) {
                    double percentage = (attended * 100.0) / total;
                    lblOverallAttendance.setText(String.format("%.1f%%", percentage));
                    progressBar.setValue((int) percentage);
                    progressBar.setString(String.format("%.1f%%", percentage));
                    
                    // Color code the attendance
                    if (percentage >= 75) {
                        lblOverallAttendance.setForeground(new Color(46, 204, 113));
                        progressBar.setForeground(new Color(46, 204, 113));
                    } else if (percentage >= 65) {
                        lblOverallAttendance.setForeground(new Color(241, 196, 15));
                        progressBar.setForeground(new Color(241, 196, 15));
                    } else {
                        lblOverallAttendance.setForeground(new Color(231, 76, 60));
                        progressBar.setForeground(new Color(231, 76, 60));
                    }
                }
            }
            
            // Load subject-wise attendance
            String query = "select * from attendance where rollno='" + rollno + "'";
            ResultSet rs = c.s.executeQuery(query);
            
            while (rs.next()) {
                int total = rs.getInt("total_classes");
                int attended = rs.getInt("attended");
                int absent = total - attended;
                double percentage = (total > 0) ? (attended * 100.0) / total : 0;
                
                String[] row = {
                    rs.getString("subject_code"),
                    rs.getString("subject_name"),
                    String.valueOf(total),
                    String.valueOf(attended),
                    String.valueOf(absent),
                    String.format("%.1f%%", percentage)
                };
                model.addRow(row);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading attendance data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnBack) {
            setVisible(false);
        }
    }
}
