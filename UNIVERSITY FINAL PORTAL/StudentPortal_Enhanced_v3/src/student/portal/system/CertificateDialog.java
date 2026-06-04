package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.io.*;
import javax.swing.filechooser.*;

public class CertificateDialog extends JDialog implements ActionListener {

    // Can be called from either Achievements (student) or TeacherAchievements
    JFrame parentFrame;
    Achievements studentParent = null;
    TeacherAchievements teacherParent = null;
    String ownerId, ownerType, editId;
    JTextField tfTitle, tfOrg, tfDate;
    JTextArea taDesc;
    JLabel lblDocPath;
    JButton btnSave, btnCancel, btnUpload;
    String selectedDocPath = "";

    // Student constructor
    CertificateDialog(Achievements parent, String ownerId, String ownerType, String editId) {
        super(parent, editId == null ? "Add Certificate" : "Edit Certificate", true);
        this.studentParent = parent;
        this.parentFrame = parent;
        this.ownerId = ownerId; this.ownerType = ownerType; this.editId = editId;
        buildUI();
    }

    // Teacher constructor
    CertificateDialog(TeacherAchievements parent, String ownerId, String ownerType, String editId) {
        super(parent, editId == null ? "Add Certificate" : "Edit Certificate", true);
        this.teacherParent = parent;
        this.parentFrame = parent;
        this.ownerId = ownerId; this.ownerType = ownerType; this.editId = editId;
        buildUI();
    }

    private void buildUI() {
        setSize(580, 480);
        setLocationRelativeTo(parentFrame);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setResizable(false);

        JPanel topPanel = new JPanel(null);
        topPanel.setBackground(new Color(155, 89, 182));
        topPanel.setBounds(0, 0, 580, 55);
        add(topPanel);
        JLabel lbl = new JLabel(editId == null ? "  Add New Certificate" : "  Edit Certificate");
        lbl.setBounds(15, 10, 400, 35);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl.setForeground(Color.WHITE);
        topPanel.add(lbl);

        int y = 75;
        addLabel("Title:", 40, y);
        tfTitle = new JTextField(); tfTitle.setBounds(200, y, 340, 32); tfTitle.setFont(font(14)); add(tfTitle); y += 50;

        addLabel("Issuing Org:", 40, y);
        tfOrg = new JTextField(); tfOrg.setBounds(200, y, 340, 32); tfOrg.setFont(font(14)); add(tfOrg); y += 50;

        addLabel("Description:", 40, y);
        taDesc = new JTextArea(); taDesc.setFont(font(13)); taDesc.setLineWrap(true); taDesc.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(taDesc); sp.setBounds(200, y, 340, 80); add(sp); y += 95;

        addLabel("Issue Date:", 40, y);
        tfDate = new JTextField(); tfDate.setBounds(200, y, 200, 32); tfDate.setFont(font(14));
        tfDate.setToolTipText("Format: YYYY-MM-DD"); add(tfDate);
        JLabel hint = new JLabel("YYYY-MM-DD"); hint.setBounds(410, y, 130, 32);
        hint.setForeground(Color.GRAY); hint.setFont(new Font("Segoe UI", Font.ITALIC, 11)); add(hint); y += 50;

        addLabel("Document:", 40, y);
        lblDocPath = new JLabel("No file selected"); lblDocPath.setBounds(200, y, 215, 32);
        lblDocPath.setFont(new Font("Segoe UI", Font.ITALIC, 11)); lblDocPath.setForeground(Color.GRAY); add(lblDocPath);
        btnUpload = styledBtn("Upload PDF/Image", new Color(52, 152, 219), 425, y, 130, 32);
        btnUpload.addActionListener(this); add(btnUpload); y += 55;

        btnSave = styledBtn(editId == null ? "Save Certificate" : "Update Certificate", new Color(155, 89, 182), 150, y, 180, 40);
        btnCancel = styledBtn("Cancel", new Color(149, 165, 166), 345, y, 120, 40);
        btnSave.addActionListener(this); btnCancel.addActionListener(this);
        add(btnSave); add(btnCancel);

        if (editId != null) loadExisting();
    }

    private void addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text); l.setBounds(x, y, 150, 30);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(l);
    }
    private Font font(int size) { return new Font("Segoe UI", Font.PLAIN, size); }
    private JButton styledBtn(String text, Color bg, int x, int y, int w, int h) {
        JButton b = new JButton(text); b.setBounds(x, y, w, h);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR)); return b;
    }

    private void loadExisting() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM certificates WHERE id=" + editId);
            if (rs.next()) {
                tfTitle.setText(rs.getString("title"));
                tfOrg.setText(rs.getString("issuing_org"));
                taDesc.setText(rs.getString("description"));
                tfDate.setText(rs.getString("issue_date"));
                String doc = rs.getString("document_path");
                if (doc != null && !doc.isEmpty()) {
                    selectedDocPath = doc;
                    lblDocPath.setText(new File(doc).getName());
                    lblDocPath.setForeground(new Color(39, 174, 96));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnCancel) { dispose(); return; }
        if (ae.getSource() == btnUpload) { chooseFile(); return; }
        if (ae.getSource() == btnSave) { saveData(); }
    }

    private void chooseFile() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("PDF/Images (*.pdf, *.jpg, *.png)", "pdf","jpg","jpeg","png"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();
            selectedDocPath = f.getAbsolutePath();
            lblDocPath.setText(f.getName());
            lblDocPath.setForeground(new Color(39, 174, 96));
        }
    }

    private void saveData() {
        String title = tfTitle.getText().trim();
        String org   = tfOrg.getText().trim();
        String desc  = taDesc.getText().trim();
        String date  = tfDate.getText().trim();
        if (title.isEmpty() || org.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill Title, Organization, and Date!", "Error", JOptionPane.ERROR_MESSAGE); return;
        }
        try {
            Conn c = new Conn();
            if (editId == null) {
                PreparedStatement ps = c.c.prepareStatement(
                    "INSERT INTO certificates (owner_id, owner_type, title, issuing_org, description, issue_date, document_path) VALUES (?,?,?,?,?,?,?)");
                ps.setString(1, ownerId); ps.setString(2, ownerType); ps.setString(3, title);
                ps.setString(4, org); ps.setString(5, desc); ps.setString(6, date);
                ps.setString(7, selectedDocPath); ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Certificate added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                PreparedStatement ps = c.c.prepareStatement(
                    "UPDATE certificates SET title=?, issuing_org=?, description=?, issue_date=?, document_path=? WHERE id=?");
                ps.setString(1, title); ps.setString(2, org); ps.setString(3, desc);
                ps.setString(4, date); ps.setString(5, selectedDocPath); ps.setInt(6, Integer.parseInt(editId));
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Certificate updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            if (studentParent != null) studentParent.loadCertificates();
            if (teacherParent != null) teacherParent.loadCertificates();
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
