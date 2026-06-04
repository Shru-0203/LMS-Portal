package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddPlacementApplication extends JFrame implements ActionListener {
    
    String rollno;
    Placement parent;
    JTextField tfCompany, tfRole, tfPackage, tfInterviewDate;
    JComboBox<String> status;
    JTextArea taRemarks;
    JButton btnAdd, btnCancel;
    
    AddPlacementApplication(String rollno, Placement parent) {
        this.rollno = rollno;
        this.parent = parent;
        
        setSize(600, 550);
        setLocation(400, 130);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading = new JLabel("Add Placement Application");
        heading.setBounds(150, 20, 350, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setForeground(new Color(52, 73, 94));
        add(heading);
        
        // Company
        JLabel companyLabel = new JLabel("Company:");
        companyLabel.setBounds(50, 80, 150, 25);
        companyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(companyLabel);
        
        tfCompany = new JTextField();
        tfCompany.setBounds(200, 80, 350, 30);
        tfCompany.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfCompany);
        
        // Role
        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(50, 130, 150, 25);
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(roleLabel);
        
        tfRole = new JTextField();
        tfRole.setBounds(200, 130, 350, 30);
        tfRole.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfRole);
        
        // Status
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(50, 180, 150, 25);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(statusLabel);
        
        String[] statuses = {"Pending", "Shortlisted", "Selected", "Rejected"};
        status = new JComboBox<>(statuses);
        status.setBounds(200, 180, 200, 30);
        status.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(status);
        
        // Interview Date
        JLabel interviewLabel = new JLabel("Interview Date:");
        interviewLabel.setBounds(50, 230, 150, 25);
        interviewLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(interviewLabel);
        
        tfInterviewDate = new JTextField();
        tfInterviewDate.setBounds(200, 230, 200, 30);
        tfInterviewDate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfInterviewDate);
        
        JLabel dateHint = new JLabel("(YYYY-MM-DD or leave blank)");
        dateHint.setBounds(200, 265, 200, 15);
        dateHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        dateHint.setForeground(Color.GRAY);
        add(dateHint);
        
        // Package
        JLabel packageLabel = new JLabel("Package (LPA):");
        packageLabel.setBounds(50, 290, 150, 25);
        packageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(packageLabel);
        
        tfPackage = new JTextField();
        tfPackage.setBounds(200, 290, 150, 30);
        tfPackage.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfPackage);
        
        // Remarks
        JLabel remarksLabel = new JLabel("Remarks:");
        remarksLabel.setBounds(50, 340, 150, 25);
        remarksLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(remarksLabel);
        
        taRemarks = new JTextArea();
        taRemarks.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        taRemarks.setLineWrap(true);
        taRemarks.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(taRemarks);
        scrollPane.setBounds(200, 340, 350, 80);
        add(scrollPane);
        
        // Buttons
        btnAdd = new JButton("Add Application");
        btnAdd.setBounds(150, 450, 160, 40);
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(this);
        add(btnAdd);
        
        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(330, 450, 160, 40);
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
            String company = tfCompany.getText();
            String role = tfRole.getText();
            String statusVal = (String) status.getSelectedItem();
            String interviewDate = tfInterviewDate.getText().isEmpty() ? "NULL" : "'" + tfInterviewDate.getText() + "'";
            String packageVal = tfPackage.getText();
            String remarks = taRemarks.getText();
            
            if (company.isEmpty() || role.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                Conn c = new Conn();
                String appliedDate = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
                
                String query = "insert into placement_applications values(NULL, '" + rollno + "', '" + company + "', '" + 
                              role + "', '" + appliedDate + "', '" + statusVal + "', " + interviewDate + ", '" + 
                              packageVal + "', '" + remarks + "')";
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(this, "Application added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                parent.refreshTable();
                setVisible(false);
                
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error adding application!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == btnCancel) {
            setVisible(false);
        }
    }
}
