package student.portal.system;
import javax.swing.*; import java.awt.*; import java.awt.event.*; import java.sql.*;
public class UpdateStudentAdmin extends JFrame implements ActionListener {
    JTextField tfName,tfFname,tfMname,tfDob,tfEmail,tfPhone,tfAddress,tfCourse,tfBranch,tfSemester,tfYear,tfCgpa,tfPass;
    JButton btnSave,btnCancel; AdminDashboard parent; String rollno;
    UpdateStudentAdmin(AdminDashboard p, String rollno){
        this.parent=p; this.rollno=rollno;
        setTitle("Update Student - "+rollno); setSize(700,640); setLocation(300,80); setLayout(null); getContentPane().setBackground(new Color(248,249,250));
        JPanel hp=new JPanel(); hp.setBackground(new Color(231,76,60)); hp.setBounds(0,0,700,60); hp.setLayout(null); add(hp);
        hp.add(new JLabel("Update Student: "+rollno){{setBounds(20,12,400,35);setFont(new Font("Segoe UI",Font.BOLD,22));setForeground(Color.WHITE);}});
        JPanel form=new JPanel(); form.setBackground(Color.WHITE); form.setBounds(30,80,640,500); form.setLayout(null); form.setBorder(BorderFactory.createLineBorder(new Color(220,220,220),1)); add(form);
        int y=20;
        tfName=f(form,"Full Name *",y);y+=46; tfFname=f(form,"Father's Name",y);y+=46; tfMname=f(form,"Mother's Name",y);y+=46;
        tfDob=f(form,"Date of Birth",y);y+=46; tfEmail=f(form,"Email",y);y+=46; tfPhone=f(form,"Phone",y);y+=46; tfAddress=f(form,"Address",y);y+=46;
        tfCourse=f(form,"Course",y);y+=46;
        final int yBranch=y;
        form.add(new JLabel("Branch"){{setBounds(20,yBranch,130,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); tfBranch=new JTextField(); tfBranch.setBounds(155,yBranch,140,26); form.add(tfBranch);
        form.add(new JLabel("Semester"){{setBounds(310,yBranch,90,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); tfSemester=new JTextField(); tfSemester.setBounds(405,yBranch,205,26); form.add(tfSemester); y+=46;
        final int yCgpa=y;
        form.add(new JLabel("CGPA"){{setBounds(20,yCgpa,130,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); tfCgpa=new JTextField(); tfCgpa.setBounds(155,yCgpa,140,26); form.add(tfCgpa);
        form.add(new JLabel("Adm.Year"){{setBounds(310,yCgpa,90,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); tfYear=new JTextField(); tfYear.setBounds(405,yCgpa,205,26); form.add(tfYear); y+=46;
        final int yPass=y;
        form.add(new JLabel("Password *"){{setBounds(20,yPass,130,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); tfPass=new JTextField(); tfPass.setBounds(155,yPass,455,26); form.add(tfPass);
        loadData();
        btnSave=new JButton("Update Student"); btnSave.setBounds(150,605,200,40); btnSave.setBackground(new Color(39,174,96)); btnSave.setForeground(Color.WHITE); btnSave.setFont(new Font("Segoe UI",Font.BOLD,14)); btnSave.setFocusPainted(false); btnSave.setBorderPainted(false); btnSave.addActionListener(this); add(btnSave);
        btnCancel=new JButton("Cancel"); btnCancel.setBounds(380,605,150,40); btnCancel.setBackground(new Color(52,73,94)); btnCancel.setForeground(Color.WHITE); btnCancel.setFont(new Font("Segoe UI",Font.BOLD,14)); btnCancel.setFocusPainted(false); btnCancel.setBorderPainted(false); btnCancel.addActionListener(this); add(btnCancel);
        setVisible(true);
    }
    private JTextField f(JPanel p,String label,int y){final int fy=y; p.add(new JLabel(label){{setBounds(20,fy,180,25);setFont(new Font("Segoe UI",Font.PLAIN,13));}}); JTextField tf=new JTextField(); tf.setBounds(210,fy,400,26); tf.setFont(new Font("Segoe UI",Font.PLAIN,13)); p.add(tf); return tf;}
    private void loadData(){try{Conn c=new Conn();ResultSet rs=c.s.executeQuery("SELECT * FROM student WHERE rollno='"+rollno+"'");if(rs.next()){tfName.setText(rs.getString("name"));tfFname.setText(rs.getString("fname"));tfMname.setText(rs.getString("mname"));tfDob.setText(""+rs.getDate("dob"));tfEmail.setText(rs.getString("email"));tfPhone.setText(rs.getString("phone"));tfAddress.setText(rs.getString("address"));tfCourse.setText(rs.getString("course"));tfBranch.setText(rs.getString("branch"));tfSemester.setText(rs.getString("semester"));tfYear.setText(rs.getString("admission_year"));tfCgpa.setText(""+rs.getDouble("cgpa"));tfPass.setText(rs.getString("password"));}}catch(Exception e){e.printStackTrace();}}
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==btnSave){
            try{Conn c=new Conn();String dob=tfDob.getText().trim().isEmpty()?"2000-01-01":tfDob.getText().trim();double cgpa=tfCgpa.getText().trim().isEmpty()?0:Double.parseDouble(tfCgpa.getText().trim());
                c.s.executeUpdate("UPDATE student SET name='"+tfName.getText()+"',fname='"+tfFname.getText()+"',mname='"+tfMname.getText()+"',dob='"+dob+"',email='"+tfEmail.getText()+"',phone='"+tfPhone.getText()+"',address='"+tfAddress.getText()+"',course='"+tfCourse.getText()+"',branch='"+tfBranch.getText()+"',semester='"+tfSemester.getText()+"',admission_year='"+tfYear.getText()+"',cgpa="+cgpa+",password='"+tfPass.getText()+"' WHERE rollno='"+rollno+"'");
                JOptionPane.showMessageDialog(this,"Student updated!","Success",JOptionPane.INFORMATION_MESSAGE);parent.loadStudents();setVisible(false);
            }catch(Exception e){e.printStackTrace();JOptionPane.showMessageDialog(this,"Error: "+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);}
        }else setVisible(false);
    }
}
