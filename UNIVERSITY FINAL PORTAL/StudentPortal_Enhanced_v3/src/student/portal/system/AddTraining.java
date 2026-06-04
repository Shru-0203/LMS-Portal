package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddTraining extends JFrame implements ActionListener {
    
    String rollno;
    TrainingInternship parent;
    JComboBox<String> type, status, hasCertificate;
    JTextField tfCompany, tfRole, tfDuration, tfStartDate, tfEndDate;
    JButton btnAdd, btnCancel;
    
    AddTraining(String rollno, TrainingInternship parent) {
        this.rollno = rollno;
        this.parent = parent;
        
        setSize(650, 600);
        setLocation(380, 100);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading = new JLabel("Add Training/Internship");
        heading.setBounds(180, 20, 300, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setForeground(new Color(26, 188, 156));
        add(heading);
        
        // Type
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setBounds(50, 80, 150, 25);
        typeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(typeLabel);
        
        String[] types = {"Training", "Internship"};
        type = new JComboBox<>(types);
        type.setBounds(220, 80, 380, 30);
        type.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(type);
        
        // Company
        JLabel companyLabel = new JLabel("Company:");
        companyLabel.setBounds(50, 130, 150, 25);
        companyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(companyLabel);
        
        tfCompany = new JTextField();
        tfCompany.setBounds(220, 130, 380, 30);
        tfCompany.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfCompany);
        
        // Role
        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(50, 180, 150, 25);
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(roleLabel);
        
        tfRole = new JTextField();
        tfRole.setBounds(220, 180, 380, 30);
        tfRole.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfRole);
        
        // Duration
        JLabel durationLabel = new JLabel("Duration:");
        durationLabel.setBounds(50, 230, 150, 25);
        durationLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(durationLabel);
        
        tfDuration = new JTextField();
        tfDuration.setBounds(220, 230, 380, 30);
        tfDuration.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfDuration);
        
        JLabel durationHint = new JLabel("(e.g., 3 months, 6 weeks)");
        durationHint.setBounds(220, 265, 200, 15);
        durationHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        durationHint.setForeground(Color.GRAY);
        add(durationHint);
        
        // Start Date
        JLabel startLabel = new JLabel("Start Date:");
        startLabel.setBounds(50, 290, 150, 25);
        startLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(startLabel);
        
        tfStartDate = new JTextField();
        tfStartDate.setBounds(220, 290, 180, 30);
        tfStartDate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfStartDate);
        
        JLabel startHint = new JLabel("(YYYY-MM-DD)");
        startHint.setBounds(220, 325, 120, 15);
        startHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        startHint.setForeground(Color.GRAY);
        add(startHint);
        
        // End Date
        JLabel endLabel = new JLabel("End Date:");
        endLabel.setBounds(50, 350, 150, 25);
        endLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(endLabel);
        
        tfEndDate = new JTextField();
        tfEndDate.setBounds(220, 350, 180, 30);
        tfEndDate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfEndDate);
        
        JLabel endHint = new JLabel("(YYYY-MM-DD)");
        endHint.setBounds(220, 385, 120, 15);
        endHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        endHint.setForeground(Color.GRAY);
        add(endHint);
        
        // Status
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(50, 410, 150, 25);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(statusLabel);
        
        String[] statuses = {"Completed", "Ongoing", "Upcoming"};
        status = new JComboBox<>(statuses);
        status.setBounds(220, 410, 180, 30);
        status.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(status);
        
        // Has Certificate
        JLabel certLabel = new JLabel("Certificate:");
        certLabel.setBounds(420, 410, 100, 25);
        certLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(certLabel);
        
        String[] certOptions = {"Yes", "No"};
        hasCertificate = new JComboBox<>(certOptions);
        hasCertificate.setBounds(520, 410, 80, 30);
        hasCertificate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(hasCertificate);
        
        // Buttons
        btnAdd = new JButton("Add");
        btnAdd.setBounds(180, 480, 130, 40);
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(this);
        add(btnAdd);
        
        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(340, 480, 130, 40);
        btnCancel.setBackground(new Color(52, 73, 94));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(this);
        add(btnCancel);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnAdd) {
            String typeVal = (String) type.getSelectedItem();
            String company = tfCompany.getText();
            String role = tfRole.getText();
            String duration = tfDuration.getText();
            String startDate = tfStartDate.getText();
            String endDate = tfEndDate.getText();
            String statusVal = (String) status.getSelectedItem();
            String certificate = (String) hasCertificate.getSelectedItem();
            
            if (company.isEmpty() || role.isEmpty() || duration.isEmpty() || startDate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                Conn c = new Conn();
                String query = "insert into training values(NULL, '" + rollno + "', '" + typeVal + "', '" + 
                              company + "', '" + role + "', '" + duration + "', '" + startDate + "', '" + 
                              endDate + "', '" + statusVal + "', '" + certificate + "')";
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(this, "Record added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                parent.refreshTable();
                setVisible(false);
                
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error adding record!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == btnCancel) {
            setVisible(false);
        }
    }
}
