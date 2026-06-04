package student.portal.system;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.regex.*;

public class UpdateProfile extends JFrame implements ActionListener {

    String rollno;
    JTextField tfName, tfEmail, tfPhone, tfAddress;
    JButton btnSave, btnBack;
    JLabel lblStatus;

    UpdateProfile(String rollno) {
        this.rollno = rollno;
        setTitle("Update Profile");
        setSize(700, 600);
        setLocation(300, 80);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Gradient background
        JPanel bg = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(235, 240, 248), getWidth(), getHeight(), new Color(215, 228, 245));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bg.setBounds(0, 0, 700, 600);
        setContentPane(bg);

        // Header
        JPanel header = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(41, 128, 185), getWidth(), 0, new Color(109, 213, 250));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setBounds(0, 0, 700, 70);
        bg.add(header);

        JLabel title = new JLabel("  Update Profile");
        title.setBounds(20, 15, 400, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title);

        // Card
        JPanel card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 14));
                g2.fillRoundRect(6, 6, getWidth() - 2, getHeight() - 2, 14, 14);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() - 8, 14, 14);
            }
        };
        card.setBounds(50, 95, 600, 440);
        card.setOpaque(false);
        bg.add(card);

        int y = 30;
        addRow(card, "Full Name", 30, y); tfName = makeField(); tfName.setBounds(200, y, 360, 38); card.add(tfName); y += 65;
        addRow(card, "Email", 30, y); tfEmail = makeField(); tfEmail.setBounds(200, y, 360, 38); card.add(tfEmail); y += 65;
        addRow(card, "Phone", 30, y); tfPhone = makeField(); tfPhone.setBounds(200, y, 360, 38); card.add(tfPhone); y += 65;
        addRow(card, "Address", 30, y); tfAddress = makeField(); tfAddress.setBounds(200, y, 360, 38); card.add(tfAddress); y += 65;

        // Status label
        lblStatus = new JLabel("", JLabel.CENTER);
        lblStatus.setBounds(30, y, 540, 24);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 13));
        card.add(lblStatus);
        y += 35;

        // Save button
        btnSave = makeGradBtn("Save Changes", new Color(39, 174, 96), new Color(46, 204, 113));
        btnSave.setBounds(100, y, 180, 44);
        btnSave.addActionListener(this);
        card.add(btnSave);

        btnBack = makeGradBtn("Back", new Color(80, 95, 110), new Color(110, 125, 140));
        btnBack.setBounds(310, y, 180, 44);
        btnBack.addActionListener(this);
        card.add(btnBack);

        loadData();
        setVisible(true);
    }

    private void addRow(JPanel p, String label, int x, int y) {
        JLabel l = new JLabel(label + ":");
        l.setBounds(x, y + 8, 160, 22);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(new Color(60, 80, 100));
        p.add(l);
    }

    private JTextField makeField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 215, 230), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        tf.setBackground(new Color(250, 252, 255));
        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(41, 128, 185), 2),
                        BorderFactory.createEmptyBorder(4, 9, 4, 9)));
            }
            public void focusLost(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 215, 230), 1),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)));
            }
        });
        return tf;
    }

    private JButton makeGradBtn(String text, Color c1, Color c2) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), 0, c2);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), (getWidth() - fm.stringWidth(getText())) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadData() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM student WHERE rollno='" + rollno + "'");
            if (rs.next()) {
                tfName.setText(rs.getString("name"));
                tfEmail.setText(rs.getString("email"));
                tfPhone.setText(rs.getString("phone"));
                tfAddress.setText(rs.getString("address"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnBack) { setVisible(false); return; }
        if (ae.getSource() == btnSave) {
            String name    = tfName.getText().trim();
            String email   = tfEmail.getText().trim();
            String phone   = tfPhone.getText().trim();
            String address = tfAddress.getText().trim();

            // Validation
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                showStatus("Please fill in all required fields.", new Color(231, 76, 60)); return;
            }
            if (!Pattern.matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$", email)) {
                showStatus("Please enter a valid email address.", new Color(231, 76, 60)); return;
            }
            if (!Pattern.matches("^[6-9]\\d{9}$", phone)) {
                showStatus("Please enter a valid 10-digit Indian phone number.", new Color(231, 76, 60)); return;
            }

            try {
                Conn c = new Conn();
                PreparedStatement ps = c.c.prepareStatement(
                    "UPDATE student SET name=?, email=?, phone=?, address=? WHERE rollno=?");
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.setString(4, address);
                ps.setString(5, rollno);
                ps.executeUpdate();
                showStatus("Profile Updated Successfully!", new Color(39, 174, 96));
            } catch (Exception e) {
                e.printStackTrace();
                showStatus("Error updating profile. Please try again.", new Color(231, 76, 60));
            }
        }
    }

    private void showStatus(String msg, Color color) {
        lblStatus.setText(msg);
        lblStatus.setForeground(color);
    }
}
