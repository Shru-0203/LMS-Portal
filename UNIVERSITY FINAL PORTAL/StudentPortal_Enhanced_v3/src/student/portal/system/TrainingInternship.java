package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TrainingInternship extends JFrame implements ActionListener {
    
    String rollno;
    JTable table;
    JButton btnAdd, btnUpdate, btnDelete, btnBack;
    
    TrainingInternship(String rollno) {
        this.rollno = rollno;
        
        setSize(1200, 700);
        setLocation(150, 50);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(26, 188, 156));
        headerPanel.setBounds(0, 0, 1200, 80);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel heading = new JLabel("Training & Internships");
        heading.setBounds(30, 15, 400, 50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);
        
        JLabel subheading = new JLabel("Manage your training programs and internship experiences");
        subheading.setBounds(30, 60, 500, 20);
        subheading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subheading.setForeground(Color.WHITE);
        headerPanel.add(subheading);
        
        // Training/Internship Table
        String[] columns = {"Type", "Company/Organization", "Role", "Duration", "Start Date", "End Date", "Status", "Certificate"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);
        
        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(180);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);
        table.getColumnModel().getColumn(6).setPreferredWidth(100);
        table.getColumnModel().getColumn(7).setPreferredWidth(80);
        
        // Custom renderer for status column
        table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (value != null) {
                    String status = value.toString();
                    if (status.equals("Completed")) {
                        c.setBackground(new Color(46, 204, 113));
                        c.setForeground(Color.WHITE);
                    } else if (status.equals("Ongoing")) {
                        c.setBackground(new Color(52, 152, 219));
                        c.setForeground(Color.WHITE);
                    } else if (status.equals("Upcoming")) {
                        c.setBackground(new Color(241, 196, 15));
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
        scrollPane.setBounds(50, 120, 1100, 450);
        add(scrollPane);
        
        // Load training data
        loadTrainingData(model);
        
        // Buttons
        btnAdd = new JButton("Add New");
        btnAdd.setBounds(250, 600, 150, 40);
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdd.setFocusPainted(false);
        btnAdd.setBorderPainted(false);
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAdd.addActionListener(this);
        add(btnAdd);
        
        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(430, 600, 150, 40);
        btnUpdate.setBackground(new Color(52, 152, 219));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnUpdate.setFocusPainted(false);
        btnUpdate.setBorderPainted(false);
        btnUpdate.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnUpdate.addActionListener(this);
        add(btnUpdate);
        
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(610, 600, 150, 40);
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDelete.setFocusPainted(false);
        btnDelete.setBorderPainted(false);
        btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDelete.addActionListener(this);
        add(btnDelete);
        
        btnBack = new JButton("Back");
        btnBack.setBounds(790, 600, 150, 40);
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
    
    private void loadTrainingData(DefaultTableModel model) {
        try {
            Conn c = new Conn();
            String query = "select * from training where rollno='" + rollno + "' order by start_date desc";
            ResultSet rs = c.s.executeQuery(query);
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("type"),
                    rs.getString("company"),
                    rs.getString("role"),
                    rs.getString("duration"),
                    rs.getString("start_date"),
                    rs.getString("end_date"),
                    rs.getString("status"),
                    rs.getString("has_certificate")
                };
                model.addRow(row);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading training data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnAdd) {
            new AddTraining(rollno, this);
        } else if (ae.getSource() == btnUpdate) {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a training/internship to update!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // new UpdateTraining(rollno, this, row);
            JOptionPane.showMessageDialog(this, "Update feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
        } else if (ae.getSource() == btnDelete) {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a training/internship to delete!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    String company = (String) table.getValueAt(row, 1);
                    Conn c = new Conn();
                    String query = "delete from training where rollno='" + rollno + "' and company='" + company + "'";
                    c.s.executeUpdate(query);
                    
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    model.removeRow(row);
                    
                    JOptionPane.showMessageDialog(this, "Record deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error deleting record!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (ae.getSource() == btnBack) {
            setVisible(false);
        }
    }
    
    public void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        loadTrainingData(model);
    }
}
