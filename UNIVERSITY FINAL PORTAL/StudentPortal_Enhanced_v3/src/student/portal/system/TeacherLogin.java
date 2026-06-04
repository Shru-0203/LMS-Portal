package student.portal.system;
import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.sql.*;
public class TeacherLogin extends JFrame implements ActionListener {
    JTextField tfId; JPasswordField tfPass; JButton btnLogin, btnBack;
    TeacherLogin() {
        getContentPane().setBackground(new Color(245,247,250)); setLayout(null);
        setTitle("University Portal - Teacher Login");

        JPanel mp=new JPanel(null); mp.setBackground(Color.WHITE);
        mp.setBounds(150,80,500,380);
        mp.setBorder(BorderFactory.createLineBorder(new Color(215,220,230),1)); add(mp);

        JPanel top=new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D)g;
                GradientPaint gp=new GradientPaint(0,0,new Color(39,174,96),getWidth(),0,new Color(46,204,113));
                g2.setPaint(gp); g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
        top.setBounds(0,0,500,68); mp.add(top);
        JLabel h=new JLabel("Teacher Login",JLabel.CENTER);
        h.setBounds(0,14,500,40); h.setFont(new Font("Segoe UI",Font.BOLD,26)); h.setForeground(Color.WHITE); top.add(h);

        mp.add(new JLabel("Teacher ID"){{setBounds(30,88,160,25);setFont(new Font("Segoe UI",Font.PLAIN,14));setForeground(new Color(70,80,95));}});
        tfId=new JTextField(); tfId.setBounds(30,116,440,40);
        tfId.setFont(new Font("Segoe UI",Font.PLAIN,14));
        tfId.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200,210,220),1),
            BorderFactory.createEmptyBorder(4,10,4,10)));
        mp.add(tfId);

        mp.add(new JLabel("Password"){{setBounds(30,168,120,25);setFont(new Font("Segoe UI",Font.PLAIN,14));setForeground(new Color(70,80,95));}});
        tfPass=new JPasswordField(); tfPass.setBounds(30,196,440,40);
        tfPass.setFont(new Font("Segoe UI",Font.PLAIN,14));
        tfPass.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200,210,220),1),
            BorderFactory.createEmptyBorder(4,10,4,10)));
        mp.add(tfPass);

        btnLogin=new JButton("Login"); btnLogin.setBounds(30,265,210,45);
        btnLogin.setBackground(new Color(39,174,96)); btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI",Font.BOLD,16));
        btnLogin.setFocusPainted(false); btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){btnLogin.setBackground(new Color(46,204,113));}
            public void mouseExited(MouseEvent e){btnLogin.setBackground(new Color(39,174,96));}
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
                ResultSet rs=c.s.executeQuery("SELECT * FROM teacher WHERE teacher_id='"+tfId.getText().trim()+"' AND password='"+new String(tfPass.getPassword())+"'");
                if(rs.next()){setVisible(false);new TeacherDashboard(tfId.getText().trim(),rs.getString("name"));}
                else JOptionPane.showMessageDialog(this,"Invalid credentials. Please try again.","Login Failed",JOptionPane.ERROR_MESSAGE);
            } catch(Exception e){e.printStackTrace();}
        } else {setVisible(false);new LoginSelector();}
    }
}
