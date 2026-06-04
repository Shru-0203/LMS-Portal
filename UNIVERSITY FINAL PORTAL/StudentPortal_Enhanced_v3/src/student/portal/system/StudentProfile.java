package student.portal.system;
import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.sql.*;
public class StudentProfile extends JFrame implements ActionListener {
    String rollno;
    JButton btnUpdate, btnBack, btnPDF;
    JLabel lblName,lblRollNo,lblFather,lblMother,lblDOB,lblEmail,lblPhone,lblCourse,lblBranch,lblSemester,lblYear;
    StudentProfile(String rollno) {
        this.rollno=rollno;
        setSize(1000,700); setLocation(250,50); setLayout(null); getContentPane().setBackground(new Color(248,249,250));
        JPanel hp=new JPanel(); hp.setBackground(new Color(41,128,185)); hp.setBounds(0,0,1000,80); hp.setLayout(null); add(hp);
        JLabel hd=new JLabel("Student Profile"); hd.setBounds(30,15,300,50); hd.setFont(new Font("Segoe UI",Font.BOLD,32)); hd.setForeground(Color.WHITE); hp.add(hd);
        JPanel cp=new JPanel(); cp.setBackground(Color.WHITE); cp.setBounds(50,120,900,480); cp.setLayout(null); cp.setBorder(BorderFactory.createLineBorder(new Color(220,220,220),1)); add(cp);
        JPanel photo=new JPanel(); photo.setBackground(new Color(52,152,219)); photo.setBounds(50,30,150,150); photo.setBorder(BorderFactory.createLineBorder(new Color(41,128,185),3)); cp.add(photo);
        photo.add(new JLabel("PHOTO",JLabel.CENTER){{setFont(new Font("Segoe UI",Font.BOLD,16));setForeground(Color.WHITE);}});
        cp.add(new JLabel("Personal Information"){{setBounds(250,30,250,30);setFont(new Font("Segoe UI",Font.BOLD,20));setForeground(new Color(41,128,185));}});
        lblRollNo=addInfo(cp,"Roll Number:",250,80); lblName=addInfo(cp,"Name:",250,115); lblFather=addInfo(cp,"Father's Name:",250,150);
        lblMother=addInfo(cp,"Mother's Name:",50,200); lblDOB=addInfo(cp,"Date of Birth:",50,235);
        lblEmail=addInfo(cp,"Email:",50,270); lblPhone=addInfo(cp,"Phone:",50,305);
        cp.add(new JLabel("Academic Information"){{setBounds(50,350,250,30);setFont(new Font("Segoe UI",Font.BOLD,20));setForeground(new Color(41,128,185));}});
        lblCourse=addInfo(cp,"Course:",50,395); lblBranch=addInfo(cp,"Branch:",450,395);
        lblSemester=addInfo(cp,"Current Semester:",50,430); lblYear=addInfo(cp,"Admission Year:",450,430);
        loadData();
        btnPDF=new JButton("Download Profile PDF"); btnPDF.setBounds(50,625,220,40); btnPDF.setBackground(new Color(231,76,60)); btnPDF.setForeground(Color.WHITE); btnPDF.setFont(new Font("Segoe UI",Font.BOLD,13)); btnPDF.setFocusPainted(false); btnPDF.setBorderPainted(false); btnPDF.addActionListener(this); add(btnPDF);
        btnUpdate=new JButton("Update Profile"); btnUpdate.setBounds(300,625,180,40); btnUpdate.setBackground(new Color(46,204,113)); btnUpdate.setForeground(Color.WHITE); btnUpdate.setFont(new Font("Segoe UI",Font.BOLD,13)); btnUpdate.setFocusPainted(false); btnUpdate.setBorderPainted(false); btnUpdate.addActionListener(this); add(btnUpdate);
        btnBack=new JButton("Back to Dashboard"); btnBack.setBounds(510,625,180,40); btnBack.setBackground(new Color(52,73,94)); btnBack.setForeground(Color.WHITE); btnBack.setFont(new Font("Segoe UI",Font.BOLD,13)); btnBack.setFocusPainted(false); btnBack.setBorderPainted(false); btnBack.addActionListener(this); add(btnBack);
        setVisible(true);
    }
    private JLabel addInfo(JPanel p, String label, int x, int y) {
        final int fx=x,fy=y; p.add(new JLabel(label){{setBounds(fx,fy,160,25);setFont(new Font("Segoe UI",Font.PLAIN,14));}});
        JLabel val=new JLabel(); val.setBounds(x+170,y,300,25); val.setFont(new Font("Segoe UI",Font.BOLD,14)); p.add(val); return val;
    }
    private void loadData() {
        try { Conn c=new Conn(); ResultSet rs=c.s.executeQuery("SELECT * FROM student WHERE rollno='"+rollno+"'");
            if(rs.next()){lblName.setText(rs.getString("name"));lblFather.setText(rs.getString("fname"));lblMother.setText(rs.getString("mname"));
            lblDOB.setText(""+rs.getDate("dob"));lblEmail.setText(rs.getString("email"));lblPhone.setText(rs.getString("phone"));
            lblCourse.setText(rs.getString("course"));lblBranch.setText(rs.getString("branch"));lblSemester.setText(rs.getString("semester"));lblYear.setText(rs.getString("admission_year"));}
        } catch(Exception e){e.printStackTrace();}
    }
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==btnPDF) StudentPDFGenerator.generateStudentPDF(rollno,this);
        else if(ae.getSource()==btnUpdate){new UpdateProfile(rollno);setVisible(false);}
        else setVisible(false);
    }
}
