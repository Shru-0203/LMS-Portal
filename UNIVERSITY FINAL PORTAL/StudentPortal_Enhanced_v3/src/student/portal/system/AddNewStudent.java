package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

// NO JDateChooser - uses plain JTextField for DOB (no external library needed)
public class AddNewStudent extends JFrame implements ActionListener {

    AdminDashboard parent;
    JTextField tfRollNo, tfName, tfFatherName, tfMotherName, tfDOB,
               tfEmail, tfPhone, tfAddress, tfPassword;
    JComboBox<String> cbCourse, cbBranch, cbSemester;
    JButton btnAdd, btnCancel;

    AddNewStudent(AdminDashboard parent) {
        this.parent = parent;
        setSize(900, 750);
        setLocation(250, 20);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Add New Student");
        heading.setBounds(320, 20, 300, 40);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(231, 76, 60));
        add(heading);

        JLabel sub = new JLabel("Fill in the student details");
        sub.setBounds(345, 65, 210, 20);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sub.setForeground(new Color(100, 100, 100));
        add(sub);

        int lx = 50, rx = 470, y = 120, sp = 70;

        // LEFT COLUMN
        tfRollNo      = addField("Roll Number *",   lx, y);       y += sp;
        tfName        = addField("Full Name *",     lx, y);       y += sp;
        tfFatherName  = addField("Father's Name",   lx, y);       y += sp;
        tfMotherName  = addField("Mother's Name",   lx, y);       y += sp;
        tfDOB         = addField("Date of Birth (YYYY-MM-DD)", lx, y);
        tfDOB.setText("2000-01-01");

        // RIGHT COLUMN
        y = 120;
        tfEmail   = addField("Email *",   rx, y); y += sp;
        tfPhone   = addField("Phone",     rx, y); y += sp;
        tfAddress = addField("Address",   rx, y); y += sp;

        JLabel lblCourse = new JLabel("Course:");
        lblCourse.setBounds(rx, y, 150, 25); lblCourse.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(lblCourse);
        cbCourse = new JComboBox<>(new String[]{"B.Tech","M.Tech","BCA","MCA","B.Sc","M.Sc"});
        cbCourse.setBounds(rx, y+30, 350, 35); cbCourse.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(cbCourse);
        y += sp;

        JLabel lblBranch = new JLabel("Branch:");
        lblBranch.setBounds(rx, y, 150, 25); lblBranch.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(lblBranch);
        cbBranch = new JComboBox<>(new String[]{"Computer Science","Information Technology","Electronics","Mechanical","Civil","Electrical"});
        cbBranch.setBounds(rx, y+30, 350, 35); cbBranch.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(cbBranch);

        // BOTTOM
        y = 540;
        JLabel lblSem = new JLabel("Semester:");
        lblSem.setBounds(lx, y, 150, 25); lblSem.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(lblSem);
        cbSemester = new JComboBox<>(new String[]{"Semester 1","Semester 2","Semester 3","Semester 4","Semester 5","Semester 6","Semester 7","Semester 8"});
        cbSemester.setBounds(lx, y+30, 200, 35); cbSemester.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(cbSemester);

        JLabel lblPwd = new JLabel("Password *:");
        lblPwd.setBounds(lx+250, y, 150, 25); lblPwd.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(lblPwd);
        tfPassword = new JTextField();
        tfPassword.setBounds(lx+250, y+30, 200, 35); tfPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(tfPassword);
        JLabel ph = new JLabel("Default: stud@123");
        ph.setBounds(lx+250, y+68, 200, 15); ph.setFont(new Font("Segoe UI", Font.ITALIC, 11)); ph.setForeground(Color.GRAY); add(ph);

        btnAdd = new JButton("Add Student");
        btnAdd.setBounds(280, 650, 160, 45); btnAdd.setBackground(new Color(46,204,113)); btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14)); btnAdd.setFocusPainted(false); btnAdd.setBorderPainted(false);
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR)); btnAdd.addActionListener(this); add(btnAdd);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(460, 650, 160, 45); btnCancel.setBackground(new Color(52,73,94)); btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14)); btnCancel.setFocusPainted(false); btnCancel.setBorderPainted(false);
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR)); btnCancel.addActionListener(this); add(btnCancel);

        setVisible(true);
    }

    private JTextField addField(String label, int x, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(x, y, 250, 25); lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(lbl);
        JTextField tf = new JTextField();
        tf.setBounds(x, y+30, 350, 35); tf.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(tf);
        return tf;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnAdd) {
            String rollno   = tfRollNo.getText().trim();
            String name     = tfName.getText().trim();
            String fname    = tfFatherName.getText().trim();
            String mname    = tfMotherName.getText().trim();
            String dob      = tfDOB.getText().trim();
            String email    = tfEmail.getText().trim();
            String phone    = tfPhone.getText().trim();
            String address  = tfAddress.getText().trim();
            String course   = (String) cbCourse.getSelectedItem();
            String branch   = (String) cbBranch.getSelectedItem();
            String semester = (String) cbSemester.getSelectedItem();
            String password = tfPassword.getText().trim();

            if (rollno.isEmpty() || name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Roll No, Name, Email and Password are required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (dob.isEmpty()) dob = "2000-01-01";

            try {
                Conn c = new Conn();
                String year = String.valueOf(java.time.Year.now().getValue());
                c.s.executeUpdate("INSERT INTO student (rollno,name,fname,mname,dob,email,phone,address,course,branch,semester,admission_year,password,cgpa) VALUES ('"
                    +rollno+"','"+name+"','"+fname+"','"+mname+"','"+dob+"','"+email+"','"+phone+"','"+address+"','"+course+"','"+branch+"','"+semester+"','"+year+"','"+password+"',0.00)");
                JOptionPane.showMessageDialog(this, "Student added!\nRoll No: "+rollno+"\nPassword: "+password, "Success", JOptionPane.INFORMATION_MESSAGE);
                parent.refreshTable();
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error! Roll No may already exist.\n"+e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            setVisible(false);
        }
    }
}
