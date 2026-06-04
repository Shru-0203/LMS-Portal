package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField tfRollno;
    JPasswordField tfPassword;
    JButton btnLogin, btnBack, btnShowPass;
    JLabel lblStatus;
    boolean passVisible = false;

    Login() {
        setTitle("University Portal - Student Login");
        setSize(820, 580);
        setLocation(300, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JPanel bg = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(235, 240, 248), getWidth(), getHeight(), new Color(210, 225, 245));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bg.setBounds(0, 0, 820, 580);
        setContentPane(bg);

        // Card
        JPanel card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 18));
                g2.fillRoundRect(6, 6, getWidth() - 2, getHeight() - 2, 18, 18);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() - 8, 18, 18);
            }
        };
        card.setBounds(145, 55, 520, 445);
        card.setOpaque(false);
        bg.add(card);

        // Header
        JPanel top = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(30, 110, 180), getWidth(), 0, new Color(52, 152, 219));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() + 20, 18, 18);
                g2.fillRect(0, getHeight() - 20, getWidth() - 8, 20);
            }
        };
        top.setBounds(0, 0, 520, 78);
        top.setOpaque(false);
        card.add(top);

        JLabel h = new JLabel("  Student Login", JLabel.CENTER);
        h.setBounds(0, 18, 512, 44);
        h.setFont(new Font("Segoe UI", Font.BOLD, 26));
        h.setForeground(Color.WHITE);
        top.add(h);

        // Roll Number
        addLabel(card, "Roll Number", 40, 96);
        tfRollno = new JTextField();
        styleField(tfRollno);
        tfRollno.setBounds(40, 120, 432, 42);
        card.add(tfRollno);

        // Password
        addLabel(card, "Password", 40, 175);
        tfPassword = new JPasswordField();
        styleField(tfPassword);
        tfPassword.setBounds(40, 199, 432, 42);
        card.add(tfPassword);

        // Show/hide toggle
        btnShowPass = new JButton("Show");
        btnShowPass.setBounds(400, 206, 60, 28);
        btnShowPass.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btnShowPass.setBorderPainted(false);
        btnShowPass.setFocusPainted(false);
        btnShowPass.setBackground(new Color(230, 240, 255));
        btnShowPass.setForeground(new Color(41, 128, 185));
        btnShowPass.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnShowPass.addActionListener(e -> {
            passVisible = !passVisible;
            tfPassword.setEchoChar(passVisible ? (char) 0 : '*');
            btnShowPass.setText(passVisible ? "Hide" : "Show");
        });
        card.add(btnShowPass);

        // Status
        lblStatus = new JLabel("", JLabel.CENTER);
        lblStatus.setBounds(40, 250, 432, 22);
        lblStatus.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblStatus.setForeground(new Color(231, 76, 60));
        card.add(lblStatus);

        // Buttons
        btnLogin = makeBtn("Login", new Color(30, 110, 180), new Color(52, 152, 219));
        btnLogin.setBounds(40, 280, 200, 44);
        btnLogin.addActionListener(this);
        card.add(btnLogin);

        btnBack = makeBtn("Back", new Color(80, 95, 110), new Color(110, 125, 140));
        btnBack.setBounds(262, 280, 200, 44);
        btnBack.addActionListener(this);
        card.add(btnBack);

        // Default hint removed (Req 7)

        setVisible(true);
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 300, 22);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        l.setForeground(new Color(80, 95, 115));
        p.add(l);
    }

    private void styleField(JTextField tf) {
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 215, 230), 1),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)));
        tf.setBackground(new Color(250, 252, 255));
        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                        BorderFactory.createEmptyBorder(4, 11, 4, 11)));
            }
            public void focusLost(FocusEvent e) {
                tf.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 215, 230), 1),
                        BorderFactory.createEmptyBorder(5, 12, 5, 12)));
            }
        });
    }

    private JButton makeBtn(String text, Color c1, Color c2) {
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
                int tx = (getWidth() - fm.stringWidth(getText())) / 2;
                int ty = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), tx, ty);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setFont(new Font("Segoe UI", Font.BOLD, 16)); btn.repaint(); }
            public void mouseExited(MouseEvent e)  { btn.setFont(new Font("Segoe UI", Font.BOLD, 15)); btn.repaint(); }
        });
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnLogin) {
            String roll = tfRollno.getText().trim();
            String pass = new String(tfPassword.getPassword());
            if (roll.isEmpty() || pass.isEmpty()) {
                lblStatus.setForeground(new Color(231, 76, 60));
                lblStatus.setText("Please enter Roll Number and Password.");
                return;
            }
            lblStatus.setForeground(new Color(41, 128, 185));
            lblStatus.setText("Logging in...");
            btnLogin.setEnabled(false);
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                String name = "";
                protected Boolean doInBackground() throws Exception {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery(
                        "SELECT * FROM student WHERE rollno='" + roll + "' AND password='" + pass + "'");
                    if (rs.next()) { name = rs.getString("name"); return true; }
                    return false;
                }
                protected void done() {
                    try {
                        if (get()) {
                            lblStatus.setForeground(new Color(39, 174, 96));
                            lblStatus.setText("Welcome, " + name + "! Loading dashboard...");
                            Timer t = new Timer(700, ev -> { setVisible(false); new StudentDashboard(roll); });
                            t.setRepeats(false); t.start();
                        } else {
                            lblStatus.setForeground(new Color(231, 76, 60));
                            lblStatus.setText("Invalid credentials. Please try again.");
                            btnLogin.setEnabled(true);
                        }
                    } catch (Exception ex) { ex.printStackTrace(); btnLogin.setEnabled(true); }
                }
            };
            worker.execute();
        } else {
            setVisible(false);
            new LoginSelector();
        }
    }
}
