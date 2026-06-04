package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginSelector extends JFrame implements ActionListener {

    JButton btnStudent, btnTeacher, btnAdmin;

    LoginSelector() {
        setLayout(null);
        setSize(900, 680);
        setLocation(250, 70);
        setTitle("University Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Gradient background panel
        JPanel bgPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                // Deep navy-to-teal gradient
                GradientPaint bg = new GradientPaint(0, 0, new Color(13, 27, 62), getWidth(), getHeight(), new Color(24, 110, 113));
                g2.setPaint(bg); g2.fillRect(0, 0, getWidth(), getHeight());
                // Decorative soft circles
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.07f));
                g2.setColor(Color.WHITE);
                g2.fillOval(-90, -90, 320, 320);
                g2.fillOval(710, 480, 300, 300);
                g2.fillOval(740, -60, 220, 220);
                g2.fillOval(-40, 490, 200, 200);
                g2.fillOval(290, 30, 380, 380);
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
                // Top accent bar
                GradientPaint bar = new GradientPaint(0, 0, new Color(41, 128, 185, 200), getWidth(), 0, new Color(26, 188, 156, 200));
                g2.setPaint(bar); g2.fillRect(0, 0, getWidth(), 5);
            }
        };
        bgPanel.setBounds(0, 0, 900, 680);
        setContentPane(bgPanel);

        // Logo icon
        JLabel logoIcon = new JLabel("\uD83C\uDFEB", JLabel.CENTER);
        logoIcon.setBounds(0, 38, 900, 65);
        logoIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
        bgPanel.add(logoIcon);

        // Main title
        JLabel portalTitle = new JLabel("UNIVERSITY PORTAL", JLabel.CENTER);
        portalTitle.setBounds(0, 108, 900, 50);
        portalTitle.setFont(new Font("Segoe UI", Font.BOLD, 40));
        portalTitle.setForeground(Color.WHITE);
        bgPanel.add(portalTitle);



        // Divider
        JPanel divider = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint l = new GradientPaint(0,0,new Color(255,255,255,0),getWidth()/2,0,new Color(255,255,255,110));
                g2.setPaint(l); g2.fillRect(0,0,getWidth()/2,2);
                GradientPaint r = new GradientPaint(getWidth()/2,0,new Color(255,255,255,110),getWidth(),0,new Color(255,255,255,0));
                g2.setPaint(r); g2.fillRect(getWidth()/2,0,getWidth()/2,2);
            }
        };
        divider.setOpaque(false); divider.setBounds(150, 196, 600, 3); bgPanel.add(divider);

        // "Select your role" label
        JLabel selectLbl = new JLabel("Select your role to continue", JLabel.CENTER);
        selectLbl.setBounds(0, 208, 900, 26);
        selectLbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        selectLbl.setForeground(new Color(155, 200, 240));
        bgPanel.add(selectLbl);

        // Three login cards
        bgPanel.add(buildCard("Student Login",
            "Access academics, marks,\nattendance & achievements.",
            new Color(41, 128, 185), new Color(52, 152, 219), 55, 250,
            btnStudent = new JButton("Student Login")));

        bgPanel.add(buildCard("Teacher Login",
            "Manage profile, certifications\n& achievements.",
            new Color(39, 174, 96), new Color(46, 204, 113), 330, 250,
            btnTeacher = new JButton("Teacher Login")));

        bgPanel.add(buildCard("Admin Login",
            "Full system management,\nstudents & faculty.",
            new Color(192, 57, 43), new Color(231, 76, 60), 605, 250,
            btnAdmin = new JButton("Admin Login")));

        btnStudent.addActionListener(this);
        btnTeacher.addActionListener(this);
        btnAdmin.addActionListener(this);

        // Feature badges row


        // Footer
        JLabel footer = new JLabel("University Portal  \u2022  Academic Management System", JLabel.CENTER);
        footer.setBounds(0, 640, 900, 22);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(new Color(90, 130, 165));
        bgPanel.add(footer);

        setVisible(true);
    }

    private JPanel buildCard(String title, String desc, Color c1, Color c2, int x, int y, JButton btn) {
        JPanel card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 18));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(255, 255, 255, 38));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
            }
        };
        card.setOpaque(false); card.setBounds(x, y, 240, 255);

        // Header bar
        JPanel hdr = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), 0, c2);
                g2.setPaint(gp); g2.fillRoundRect(0, 0, getWidth(), getHeight()+12, 14, 14);
            }
        };
        hdr.setOpaque(false); hdr.setBounds(0, 0, 240, 52); card.add(hdr);
        JLabel titleLbl = new JLabel(title, JLabel.CENTER);
        titleLbl.setBounds(0, 10, 240, 32);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLbl.setForeground(Color.WHITE); hdr.add(titleLbl);

        // Description
        JTextArea descArea = new JTextArea(desc);
        descArea.setBounds(15, 62, 210, 52);
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descArea.setForeground(new Color(195, 225, 255));
        descArea.setOpaque(false); descArea.setEditable(false);
        descArea.setLineWrap(true); descArea.setWrapStyleWord(true);
        card.add(descArea);

        // Login button
        btn.setBounds(20, 178, 200, 48);
        btn.setBackground(c1); btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(c2); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(c1); }
        });
        card.add(btn);
        return card;
    }

    private void addBadge(JPanel parent, String text, int x, int y) {
        JPanel badge = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255,255,255,22)); g2.fillRoundRect(0,0,getWidth(),getHeight(),28,28);
                g2.setColor(new Color(255,255,255,55)); g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,28,28);
            }
        };
        badge.setOpaque(false); badge.setBounds(x, y, 130, 34);
        JLabel lbl = new JLabel(text, JLabel.CENTER);
        lbl.setBounds(0, 0, 130, 34);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(new Color(195, 228, 255));
        badge.add(lbl); parent.add(badge);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnStudent)      { setVisible(false); new Login(); }
        else if (ae.getSource() == btnTeacher) { setVisible(false); new TeacherLogin(); }
        else if (ae.getSource() == btnAdmin)   { setVisible(false); new AdminLogin(); }
    }

    public static void main(String[] args) { new LoginSelector(); }
}
