package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

// Legacy class kept for backward compatibility.
// New flow uses AchievementDialog directly from Achievements.java
public class AddAchievement extends JFrame implements ActionListener {

    String rollno;
    Achievements parent;
    JComboBox<String> achievementType;
    JTextField tfTitle, tfDate;
    JTextArea taDescription;
    JComboBox<String> hasCertificate;
    JButton btnAdd, btnCancel;

    AddAchievement(String rollno, Achievements parent) {
        this.rollno = rollno;
        this.parent = parent;

        setSize(600, 500);
        setLocation(400, 150);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Add New Achievement");
        heading.setBounds(180, 20, 250, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setForeground(new Color(231, 76, 60));
        add(heading);

        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setBounds(50, 80, 150, 25);
        typeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(typeLabel);
        String[] types = {"Competition", "Project", "Award", "Certification", "Publication", "Other"};
        achievementType = new JComboBox<>(types);
        achievementType.setBounds(200, 80, 350, 30);
        achievementType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(achievementType);

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(50, 130, 150, 25);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(titleLabel);
        tfTitle = new JTextField();
        tfTitle.setBounds(200, 130, 350, 30);
        tfTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfTitle);

        JLabel descLabel = new JLabel("Description:");
        descLabel.setBounds(50, 180, 150, 25);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(descLabel);
        taDescription = new JTextArea();
        taDescription.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        taDescription.setLineWrap(true);
        taDescription.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(taDescription);
        scrollPane.setBounds(200, 180, 350, 100);
        add(scrollPane);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(50, 300, 150, 25);
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(dateLabel);
        tfDate = new JTextField();
        tfDate.setBounds(200, 300, 350, 30);
        tfDate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(tfDate);

        JLabel certLabel = new JLabel("Certificate:");
        certLabel.setBounds(50, 360, 150, 25);
        certLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(certLabel);
        String[] certOptions = {"Yes", "No"};
        hasCertificate = new JComboBox<>(certOptions);
        hasCertificate.setBounds(200, 360, 150, 30);
        hasCertificate.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(hasCertificate);

        btnAdd = new JButton("Add Achievement");
        btnAdd.setBounds(150, 420, 160, 35);
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(this);
        add(btnAdd);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(330, 420, 160, 35);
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
            String type = (String) achievementType.getSelectedItem();
            String title = tfTitle.getText();
            String description = taDescription.getText();
            String date = tfDate.getText();
            String certificate = (String) hasCertificate.getSelectedItem();
            if (title.isEmpty() || description.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                Conn c = new Conn();
                PreparedStatement ps = c.c.prepareStatement(
                    "INSERT INTO achievements (rollno, achievement_type, title, description, achievement_date, has_certificate, document_path) VALUES (?,?,?,?,?,?,?)");
                ps.setString(1, rollno); ps.setString(2, type); ps.setString(3, title);
                ps.setString(4, description); ps.setString(5, date); ps.setString(6, certificate);
                ps.setString(7, ""); ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Achievement added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                parent.loadAchievements();
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error adding achievement!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == btnCancel) {
            setVisible(false);
        }
    }
}
