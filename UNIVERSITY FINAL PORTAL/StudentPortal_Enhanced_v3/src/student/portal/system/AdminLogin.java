package student.portal.system;
import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.sql.*;
public class AdminLogin extends JFrame implements ActionListener {
    JTextField tfUser; JPasswordField tfPass; JButton btnLogin, btnBack;
    AdminLogin() {
        getContentPane().setBackground(new Color(245,247,250)); setLayout(null);
        setTitle("University Portal - Admin Login");

        JPanel mp=new JPanel(null); mp.setBackground(Color.WHITE);
        mp.setBounds(150,80,500,380);
        mp.setBorder(BorderFactory.createLineBorder(new Color(215,220,230),1)); add(mp);

        JPanel top=new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D)g;
                GradientPaint gp=new GradientPaint(0,0,new Color(192,57,43),getWidth(),0,new Color(231,76,60));
                g2.setPaint(gp); g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
        top.setBounds(0,0,500,68); mp.add(top);
        JLabel h=new JLabel("Admin Login",JLabel.CENTER);
        h.setBounds(0,14,500,40); h.setFont(new Font("Segoe UI",Font.BOLD,26)); h.setForeground(Color.WHITE); top.add(h);

        mp.add(new JLabel("Username"){{setBounds(30,88,160,25);setFont(new Font("Segoe UI",Font.PLAIN,14));setForeground(new Color(70,80,95));}});
        tfUser=new JTextField(); tfUser.setBounds(30,116,440,40);
        tfUser.setFont(new Font("Segoe UI",Font.PLAIN,14));
        tfUser.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200,210,220),1),
            BorderFactory.createEmptyBorder(4,10,4,10)));
        mp.add(tfUser);

        mp.add(new JLabel("Password"){{setBounds(30,168,120,25);setFont(new Font("Segoe UI",Font.PLAIN,14));setForeground(new Color(70,80,95));}});
        tfPass=new JPasswordField(); tfPass.setBounds(30,196,440,40);
        tfPass.setFont(new Font("Segoe UI",Font.PLAIN,14));
        tfPass.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200,210,220),1),
            BorderFactory.createEmptyBorder(4,10,4,10)));
        mp.add(tfPass);

        btnLogin=new JButton("Login"); btnLogin.setBounds(30,265,210,45);
        btnLogin.setBackground(new Color(192,57,43)); btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI",Font.BOLD,16));
        btnLogin.setFocusPainted(false); btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){btnLogin.setBackground(new Color(231,76,60));}
            public void mouseExited(MouseEvent e){btnLogin.setBackground(new Color(192,57,43));}
        });
        btnLogin.addActionListener(this); mp.add(btnLogin);

        btnBack=new JButton("Back"); btnBack.setBounds(260,265,210,45);
        btnBack.setBackground(new Color(52,73,94)); btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI",Font.BOLD,16));
        btnBack.setFocusPainted(false); btnBack.setBorderPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(this); mp.add(btnBack);

        setSize(800,560); setLocation(300,100); setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==btnLogin) {
            try {
                Conn c=new Conn();
                ResultSet rs=c.s.executeQuery("SELECT * FROM admin_users WHERE username='"+tfUser.getText().trim()+"' AND password='"+new String(tfPass.getPassword())+"'");
                if(rs.next()){setVisible(false);new AdminDashboard(rs.getString("full_name"));}
                else JOptionPane.showMessageDialog(this,"Invalid credentials. Please try again.","Login Failed",JOptionPane.ERROR_MESSAGE);
            } catch(Exception e){e.printStackTrace();}
        } else {setVisible(false);new LoginSelector();}
    }
}
