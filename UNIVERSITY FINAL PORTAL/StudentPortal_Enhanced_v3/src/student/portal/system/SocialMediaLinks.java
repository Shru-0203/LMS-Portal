package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SocialMediaLinks extends JFrame implements ActionListener {
    
    String rollno;
    JTextField tfLinkedIn, tfGitHub, tfHackerRank, tfCodeChef, tfLeetCode, tfPortfolio;
    JButton btnSave, btnBack, btnOpenLinkedIn, btnOpenGitHub, btnOpenHackerRank, 
            btnOpenCodeChef, btnOpenLeetCode, btnOpenPortfolio;
    
    SocialMediaLinks(String rollno) {
        this.rollno = rollno;
        
        setSize(900, 700);
        setLocation(300, 50);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 119, 181)); // LinkedIn Blue
        headerPanel.setBounds(0, 0, 900, 80);
        headerPanel.setLayout(null);
        add(headerPanel);
        
        JLabel heading = new JLabel("Social Media & Coding Profiles");
        heading.setBounds(30, 15, 500, 50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);
        
        JLabel subheading = new JLabel("Manage your professional and coding platform profiles");
        subheading.setBounds(30, 60, 500, 20);
        subheading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subheading.setForeground(Color.WHITE);
        headerPanel.add(subheading);
        
        // Main Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBounds(50, 120, 800, 470);
        contentPanel.setLayout(null);
        contentPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        add(contentPanel);
        
        int yPos = 30;
        int spacing = 65;
        
        // LinkedIn
        JLabel linkedinLabel = new JLabel("LinkedIn:");
        linkedinLabel.setBounds(30, yPos, 120, 25);
        linkedinLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(linkedinLabel);
        
        tfLinkedIn = new JTextField();
        tfLinkedIn.setBounds(160, yPos, 450, 35);
        tfLinkedIn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfLinkedIn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        contentPanel.add(tfLinkedIn);
        
        btnOpenLinkedIn = createOpenButton(630, yPos);
        contentPanel.add(btnOpenLinkedIn);
        yPos += spacing;
        
        // GitHub
        JLabel githubLabel = new JLabel("GitHub:");
        githubLabel.setBounds(30, yPos, 120, 25);
        githubLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(githubLabel);
        
        tfGitHub = new JTextField();
        tfGitHub.setBounds(160, yPos, 450, 35);
        tfGitHub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfGitHub.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        contentPanel.add(tfGitHub);
        
        btnOpenGitHub = createOpenButton(630, yPos);
        contentPanel.add(btnOpenGitHub);
        yPos += spacing;
        
        // HackerRank
        JLabel hackerrankLabel = new JLabel("HackerRank:");
        hackerrankLabel.setBounds(30, yPos, 120, 25);
        hackerrankLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(hackerrankLabel);
        
        tfHackerRank = new JTextField();
        tfHackerRank.setBounds(160, yPos, 450, 35);
        tfHackerRank.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfHackerRank.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        contentPanel.add(tfHackerRank);
        
        btnOpenHackerRank = createOpenButton(630, yPos);
        contentPanel.add(btnOpenHackerRank);
        yPos += spacing;
        
        // CodeChef
        JLabel codechefLabel = new JLabel("CodeChef:");
        codechefLabel.setBounds(30, yPos, 120, 25);
        codechefLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(codechefLabel);
        
        tfCodeChef = new JTextField();
        tfCodeChef.setBounds(160, yPos, 450, 35);
        tfCodeChef.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfCodeChef.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        contentPanel.add(tfCodeChef);
        
        btnOpenCodeChef = createOpenButton(630, yPos);
        contentPanel.add(btnOpenCodeChef);
        yPos += spacing;
        
        // LeetCode
        JLabel leetcodeLabel = new JLabel("LeetCode:");
        leetcodeLabel.setBounds(30, yPos, 120, 25);
        leetcodeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(leetcodeLabel);
        
        tfLeetCode = new JTextField();
        tfLeetCode.setBounds(160, yPos, 450, 35);
        tfLeetCode.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfLeetCode.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        contentPanel.add(tfLeetCode);
        
        btnOpenLeetCode = createOpenButton(630, yPos);
        contentPanel.add(btnOpenLeetCode);
        yPos += spacing;
        
        // Portfolio Website
        JLabel portfolioLabel = new JLabel("Portfolio:");
        portfolioLabel.setBounds(30, yPos, 120, 25);
        portfolioLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(portfolioLabel);
        
        tfPortfolio = new JTextField();
        tfPortfolio.setBounds(160, yPos, 450, 35);
        tfPortfolio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfPortfolio.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        contentPanel.add(tfPortfolio);
        
        btnOpenPortfolio = createOpenButton(630, yPos);
        contentPanel.add(btnOpenPortfolio);
        
        // Load existing links
        loadSocialMediaLinks();
        
        // Save Button
        btnSave = new JButton("Save Changes");
        btnSave.setBounds(250, 610, 180, 40);
        btnSave.setBackground(new Color(46, 204, 113));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSave.setFocusPainted(false);
        btnSave.setBorderPainted(false);
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSave.addActionListener(this);
        add(btnSave);
        
        // Back Button
        btnBack = new JButton("Back");
        btnBack.setBounds(470, 610, 180, 40);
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
    
    private JButton createOpenButton(int x, int y) {
        JButton btn = new JButton("Open");
        btn.setBounds(x, y, 100, 35);
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);
        return btn;
    }
    
    private void loadSocialMediaLinks() {
        try {
            Conn c = new Conn();
            String query = "select * from social_media where rollno='" + rollno + "'";
            ResultSet rs = c.s.executeQuery(query);
            
            if (rs.next()) {
                tfLinkedIn.setText(rs.getString("linkedin"));
                tfGitHub.setText(rs.getString("github"));
                tfHackerRank.setText(rs.getString("hackerrank"));
                tfCodeChef.setText(rs.getString("codechef"));
                tfLeetCode.setText(rs.getString("leetcode"));
                tfPortfolio.setText(rs.getString("portfolio"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void openURL(String url) {
        if (url == null || url.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No URL provided!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Desktop.getDesktop().browse(new java.net.URI(url));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error opening URL: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnSave) {
            String linkedin = tfLinkedIn.getText();
            String github = tfGitHub.getText();
            String hackerrank = tfHackerRank.getText();
            String codechef = tfCodeChef.getText();
            String leetcode = tfLeetCode.getText();
            String portfolio = tfPortfolio.getText();
            
            try {
                Conn c = new Conn();
                
                // Check if record exists
                String checkQuery = "select * from social_media where rollno='" + rollno + "'";
                ResultSet rs = c.s.executeQuery(checkQuery);
                
                String query;
                if (rs.next()) {
                    // Update existing record
                    query = "update social_media set linkedin='" + linkedin + "', github='" + github + 
                            "', hackerrank='" + hackerrank + "', codechef='" + codechef + 
                            "', leetcode='" + leetcode + "', portfolio='" + portfolio + 
                            "' where rollno='" + rollno + "'";
                } else {
                    // Insert new record
                    query = "insert into social_media values('" + rollno + "', '" + linkedin + "', '" + github + 
                            "', '" + hackerrank + "', '" + codechef + "', '" + leetcode + "', '" + portfolio + "')";
                }
                
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(this, "Social media links saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error saving social media links!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == btnOpenLinkedIn) {
            openURL(tfLinkedIn.getText());
        } else if (ae.getSource() == btnOpenGitHub) {
            openURL(tfGitHub.getText());
        } else if (ae.getSource() == btnOpenHackerRank) {
            openURL(tfHackerRank.getText());
        } else if (ae.getSource() == btnOpenCodeChef) {
            openURL(tfCodeChef.getText());
        } else if (ae.getSource() == btnOpenLeetCode) {
            openURL(tfLeetCode.getText());
        } else if (ae.getSource() == btnOpenPortfolio) {
            openURL(tfPortfolio.getText());
        } else if (ae.getSource() == btnBack) {
            setVisible(false);
        }
    }
}
