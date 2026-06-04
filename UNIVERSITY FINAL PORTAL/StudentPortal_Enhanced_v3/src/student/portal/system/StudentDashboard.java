package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentDashboard extends JFrame implements ActionListener {
    
    String rollno;
    JButton btnProfile, btnFees, btnMarks, btnAttendance, btnLeave, btnAchievements, 
            btnTraining, btnPlacement, btnSocialMedia, btnDownload, btnLogout;
    
    StudentDashboard(String rollno) {
        this.rollno = rollno;
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));
        
        // Top Navigation Bar
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(41, 128, 185));
        topPanel.setBounds(0, 0, 1920, 80);
        topPanel.setLayout(null);
        add(topPanel);
        
        JLabel heading = new JLabel("UNIVERSITY PORTAL");
        heading.setBounds(30, 15, 300, 50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        topPanel.add(heading);
        
        // Welcome message with student name
        JLabel welcome = new JLabel();
        try {
            Conn c = new Conn();
            String query = "select name from student where rollno='" + rollno + "'";
            ResultSet rs = c.s.executeQuery(query);
            if (rs.next()) {
                welcome.setText("Welcome, " + rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        welcome.setBounds(1400, 15, 400, 50);
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        welcome.setForeground(Color.WHITE);
        topPanel.add(welcome);
        
        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(52, 73, 94));
        sidebar.setBounds(0, 80, 250, 920);
        sidebar.setLayout(null);
        add(sidebar);
        
        // Dashboard Title
        JLabel dashTitle = new JLabel("Dashboard Menu");
        dashTitle.setBounds(20, 20, 210, 30);
        dashTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        dashTitle.setForeground(Color.WHITE);
        sidebar.add(dashTitle);
        
        // Menu Buttons
        btnProfile = createMenuButton("My Profile", 70);
        btnFees = createMenuButton("Fees Management", 130);
        btnMarks = createMenuButton("Academic Marks", 190);
        btnAttendance = createMenuButton("Attendance", 250);
        btnLeave = createMenuButton("Apply for Leave", 310);
        btnAchievements = createMenuButton("Achievements", 370);
        btnTraining = createMenuButton("Training & Internship", 430);
        btnPlacement = createMenuButton("Placement", 490);
        btnSocialMedia = createMenuButton("Social Media Links", 550);
        btnDownload = createMenuButton("Download Profile PDF", 610);
        btnDownload.setBackground(new Color(192, 57, 43));
        btnLogout = createMenuButton("Logout", 670);
        
        sidebar.add(btnProfile);
        sidebar.add(btnFees);
        sidebar.add(btnMarks);
        sidebar.add(btnAttendance);
        sidebar.add(btnLeave);
        sidebar.add(btnAchievements);
        sidebar.add(btnTraining);
        sidebar.add(btnPlacement);
        sidebar.add(btnSocialMedia);
        sidebar.add(btnDownload);
        sidebar.add(btnLogout);
        
        btnProfile.addActionListener(this);
        btnFees.addActionListener(this);
        btnMarks.addActionListener(this);
        btnAttendance.addActionListener(this);
        btnLeave.addActionListener(this);
        btnAchievements.addActionListener(this);
        btnTraining.addActionListener(this);
        btnPlacement.addActionListener(this);
        btnSocialMedia.addActionListener(this);
        btnDownload.addActionListener(this);
        btnLogout.addActionListener(this);
        
        // Main Content Area
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBounds(270, 100, 1630, 880);
        contentPanel.setLayout(null);
        add(contentPanel);
        
        // Dashboard Cards
        createDashboardCard(contentPanel, "Profile", "View & Update", new Color(52, 152, 219), 50, 50);
        createDashboardCard(contentPanel, "Fees", "Payment Status", new Color(46, 204, 113), 350, 50);
        createDashboardCard(contentPanel, "Marks", "Semester Wise", new Color(155, 89, 182), 650, 50);
        createDashboardCard(contentPanel, "Attendance", "Track Progress", new Color(241, 196, 15), 950, 50);
        
        createDashboardCard(contentPanel, "Leave", "Apply Now", new Color(230, 126, 34), 50, 280);
        createDashboardCard(contentPanel, "Achievements", "Your Success", new Color(231, 76, 60), 350, 280);
        createDashboardCard(contentPanel, "Training", "Skills & Internship", new Color(26, 188, 156), 650, 280);
        createDashboardCard(contentPanel, "Placement", "Career Progress", new Color(52, 73, 94), 950, 280);
        
        // Quick Stats Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(new Color(236, 240, 241));
        statsPanel.setBounds(50, 510, 1250, 320);
        statsPanel.setLayout(null);
        statsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 2),
            "Quick Overview",
            0,
            0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(52, 73, 94)
        ));
        contentPanel.add(statsPanel);
        
        JLabel semLabel = new JLabel("Current Semester:  Loading...");
        semLabel.setBounds(50, 50, 500, 30);
        semLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statsPanel.add(semLabel);

        JLabel cgpaLabel = new JLabel("CGPA:  Loading...");
        cgpaLabel.setBounds(50, 100, 500, 30);
        cgpaLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statsPanel.add(cgpaLabel);

        JLabel attendanceLabel = new JLabel("Overall Attendance:  Loading...");
        attendanceLabel.setBounds(50, 150, 500, 30);
        attendanceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statsPanel.add(attendanceLabel);

        JLabel feesLabel = new JLabel("Fees Status:  Loading...");
        feesLabel.setBounds(50, 200, 500, 30);
        feesLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statsPanel.add(feesLabel);

        SwingWorker<Void,Void> overviewWorker = new SwingWorker<Void,Void>() {
            String sem="N/A",cgpa="N/A",attend="N/A",fees="N/A";
            protected Void doInBackground() throws Exception {
                try {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery(
                        "SELECT semester,cgpa,attendance FROM student WHERE rollno='"+rollno+"'");
                    if(rs.next()){
                        sem    = rs.getString("semester")   != null ? rs.getString("semester")   : "N/A";
                        cgpa   = rs.getString("cgpa")       != null ? rs.getString("cgpa")       : "N/A";
                        attend = rs.getString("attendance") != null ? rs.getString("attendance") : "N/A";
                    }
                    ResultSet fr = c.s.executeQuery(
                        "SELECT status FROM fees WHERE rollno='"+rollno+"' ORDER BY id DESC LIMIT 1");
                    fees = fr.next() ? (fr.getString("status")!=null?fr.getString("status"):"N/A") : "No Record";
                } catch(Exception ex){ ex.printStackTrace(); }
                return null;
            }
            protected void done(){
                semLabel.setText("Current Semester:  " + sem);
                cgpaLabel.setText("CGPA:  " + cgpa);
                attendanceLabel.setText("Overall Attendance:  " + attend);
                feesLabel.setText("Fees Status:  " + fees);
            }
        };
        overviewWorker.execute();
        
        setVisible(true);
    }
    
    private JButton createMenuButton(String text, int y) {
        JButton button = new JButton(text);
        button.setBounds(20, y, 210, 45);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setBackground(new Color(52, 73, 94));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(52, 73, 94));
            }
        });
        
        return button;
    }
    
    private void createDashboardCard(JPanel parent, String title, String subtitle, Color color, int x, int y) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            }
        };
        card.setBackground(color);
        card.setBounds(x, y, 250, 180);
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setBounds(20, 60, 210, 40);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        card.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setBounds(20, 110, 210, 30);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.WHITE);
        card.add(subtitleLabel);
        
        parent.add(card);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnProfile) {
            new StudentProfile(rollno);
        } else if (ae.getSource() == btnFees) {
            new FeesManagement(rollno);
        } else if (ae.getSource() == btnMarks) {
            new AcademicMarks(rollno);
        } else if (ae.getSource() == btnAttendance) {
            new AttendanceView(rollno);
        } else if (ae.getSource() == btnLeave) {
            new ApplyLeave(rollno);
        } else if (ae.getSource() == btnAchievements) {
            new Achievements(rollno);
        } else if (ae.getSource() == btnTraining) {
            new TrainingInternship(rollno);
        } else if (ae.getSource() == btnPlacement) {
            new Placement(rollno);
        } else if (ae.getSource() == btnSocialMedia) {
            new SocialMediaLinks(rollno);
        } else if (ae.getSource() == btnDownload) {
            StudentPDFGenerator.generateStudentPDF(rollno, this);
        } else if (ae.getSource() == btnLogout) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                setVisible(false);
                new Login();
            }
        }
    }
    
    public static void main(String[] args) {
        new StudentDashboard("1001");
    }
}
