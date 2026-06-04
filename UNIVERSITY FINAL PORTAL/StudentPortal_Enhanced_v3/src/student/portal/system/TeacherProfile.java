package student.portal.system;
import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.sql.*;
public class TeacherProfile extends JFrame implements ActionListener {
    String teacherId; JButton btnPDF, btnBack;
    JLabel lblName,lblDob,lblGender,lblEmail,lblPhone,lblAddress,lblEdu,lblSubject,lblExp,lblJoining,lblSalary;
    TeacherProfile(String teacherId) {
        this.teacherId=teacherId;
        setSize(1000,720); setLocation(250,50); setLayout(null); getContentPane().setBackground(new Color(248,249,250));
        JPanel hp=new JPanel(); hp.setBackground(new Color(39,174,96)); hp.setBounds(0,0,1000,80); hp.setLayout(null); add(hp);
        hp.add(new JLabel("Teacher Profile"){{setBounds(30,15,300,50);setFont(new Font("Segoe UI",Font.BOLD,32));setForeground(Color.WHITE);}});
        JPanel cp=new JPanel(); cp.setBackground(Color.WHITE); cp.setBounds(50,100,900,530); cp.setLayout(null); cp.setBorder(BorderFactory.createLineBorder(new Color(220,220,220),1)); add(cp);
        JPanel photo=new JPanel(); photo.setBackground(new Color(39,174,96)); photo.setBounds(50,30,130,130); cp.add(photo);
        photo.add(new JLabel("PHOTO",JLabel.CENTER){{setFont(new Font("Segoe UI",Font.BOLD,14));setForeground(Color.WHITE);}});
        cp.add(sec("Personal Information",220,30));
        lblName=row(cp,"Full Name:",220,80); cp.add(new JLabel("Teacher ID:  "+teacherId){{setBounds(220,115,400,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); 
        lblDob=row(cp,"Date of Birth:",220,150); lblGender=row(cp,"Gender:",50,200); lblEmail=row(cp,"Email:",50,235); lblPhone=row(cp,"Phone:",50,270); lblAddress=row(cp,"Address:",50,305);
        cp.add(sec("Professional Information",50,355));
        lblEdu=row(cp,"Education:",50,400); lblSubject=row(cp,"Subject:",50,435); lblExp=row(cp,"Experience:",450,400); lblJoining=row(cp,"Joining Date:",450,435); lblSalary=row(cp,"Salary:",50,470);
        loadData(); 
        btnPDF=new JButton("Download Profile PDF"); btnPDF.setBounds(50,650,220,40); btnPDF.setBackground(new Color(231,76,60)); btnPDF.setForeground(Color.WHITE); btnPDF.setFont(new Font("Segoe UI",Font.BOLD,13)); btnPDF.setFocusPainted(false); btnPDF.setBorderPainted(false); btnPDF.addActionListener(this); add(btnPDF);
        btnBack=new JButton("Back to Dashboard"); btnBack.setBounds(300,650,200,40); btnBack.setBackground(new Color(52,73,94)); btnBack.setForeground(Color.WHITE); btnBack.setFont(new Font("Segoe UI",Font.BOLD,13)); btnBack.setFocusPainted(false); btnBack.setBorderPainted(false); btnBack.addActionListener(this); add(btnBack);
        setVisible(true);
    }
    private JLabel sec(String t, int x, int y){JLabel l=new JLabel(t); l.setBounds(x,y,280,28); l.setFont(new Font("Segoe UI",Font.BOLD,18)); l.setForeground(new Color(39,174,96)); return l;}
    private JLabel row(JPanel p, String label, int x, int y) {
        final int fx=x,fy=y; p.add(new JLabel(label){{setBounds(fx,fy,160,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); 
        JLabel v=new JLabel(); v.setBounds(x+170,y,300,25); v.setFont(new Font("Segoe UI",Font.BOLD,13)); p.add(v); return v;
    }
    private void loadData() {
        try { Conn c=new Conn(); ResultSet rs=c.s.executeQuery("SELECT * FROM teacher WHERE teacher_id='"+teacherId+"'");
            if(rs.next()){lblName.setText(rs.getString("name"));lblDob.setText(""+rs.getDate("dob"));lblGender.setText(rs.getString("gender"));
            lblEmail.setText(rs.getString("email"));lblPhone.setText(rs.getString("phone"));lblAddress.setText(rs.getString("address"));
            lblEdu.setText(rs.getString("education"));lblSubject.setText(rs.getString("subject"));lblExp.setText(rs.getString("experience")+" years");
            lblJoining.setText(""+rs.getDate("joining_date"));lblSalary.setText("Rs."+rs.getDouble("salary"));}
        } catch(Exception e){e.printStackTrace();}
    }
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==btnPDF) TeacherPDFGenerator.generateTeacherPDF(teacherId,this); else setVisible(false);
    }
}
