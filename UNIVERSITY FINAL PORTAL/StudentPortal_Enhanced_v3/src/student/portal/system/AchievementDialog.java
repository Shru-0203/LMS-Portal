package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.io.*;
import javax.swing.filechooser.*;

public class AchievementDialog extends JDialog implements ActionListener {

    Achievements parent;
    String rollno, editId;
    JComboBox<String> cbType;
    JTextField tfTitle, tfDate;
    JTextArea taDesc;
    JLabel lblDocPath;
    JButton btnSave, btnCancel, btnUpload;
    String selectedDocPath = "";

    AchievementDialog(Achievements parent, String rollno, String editId) {
        super(parent, editId == null ? "Add Achievement" : "Edit Achievement", true);
        this.parent = parent;
        this.rollno = rollno;
        this.editId = editId;

        setSize(580, 510);
        setLocationRelativeTo(parent);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setResizable(false);

        // Title bar panel
        JPanel topPanel = new JPanel(null);
        topPanel.setBackground(new Color(231, 76, 60));
        topPanel.setBounds(0, 0, 580, 55);
        add(topPanel);
        JLabel lbl = new JLabel(editId == null ? "  Add New Achievement" : "  Edit Achievement");
        lbl.setBounds(15, 10, 400, 35);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl.setForeground(Color.WHITE);
        topPanel.add(lbl);

        int y = 75;
        addLabel("Type:", 40, y); 
        String[] types = {"Competition","Project","Award","Certification","Publication","Other"};
        cbType = new JComboBox<>(types);
        cbType.setBounds(200, y, 340, 32); cbType.setFont(font(14));
        add(cbType); y += 50;

        addLabel("Title:", 40, y);
        tfTitle = new JTextField(); tfTitle.setBounds(200, y, 340, 32); tfTitle.setFont(font(14)); add(tfTitle); y += 50;

        addLabel("Description:", 40, y);
        taDesc = new JTextArea(); taDesc.setFont(font(13)); taDesc.setLineWrap(true); taDesc.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(taDesc); sp.setBounds(200, y, 340, 90); add(sp); y += 105;

        addLabel("Date:", 40, y);
        tfDate = new JTextField(); tfDate.setBounds(200, y, 200, 32); tfDate.setFont(font(14));
        tfDate.setToolTipText("Format: YYYY-MM-DD"); add(tfDate);
        JLabel hint = new JLabel("YYYY-MM-DD"); hint.setBounds(410, y, 120, 32);
        hint.setForeground(Color.GRAY); hint.setFont(new Font("Segoe UI", Font.ITALIC, 11)); add(hint); y += 50;

        addLabel("Document:", 40, y);
        lblDocPath = new JLabel("No file selected"); lblDocPath.setBounds(200, y, 215, 32);
        lblDocPath.setFont(new Font("Segoe UI", Font.ITALIC, 11)); lblDocPath.setForeground(Color.GRAY); add(lblDocPath);
        btnUpload = styledBtn("Upload PDF/Image", new Color(52, 152, 219), 425, y, 130, 32);
        btnUpload.addActionListener(this); add(btnUpload); y += 55;

        // Save / Cancel
        btnSave = styledBtn(editId == null ? "Save Achievement" : "Update Achievement", new Color(46, 204, 113), 150, y, 180, 40);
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
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void loadExisting() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM achievements WHERE id=" + editId);
            if (rs.next()) {
                cbType.setSelectedItem(rs.getString("achievement_type"));
                tfTitle.setText(rs.getString("title"));
                taDesc.setText(rs.getString("description"));
                tfDate.setText(rs.getString("achievement_date"));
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
        String type  = (String) cbType.getSelectedItem();
        String title = tfTitle.getText().trim();
        String desc  = taDesc.getText().trim();
        String date  = tfDate.getText().trim();
        if (title.isEmpty() || desc.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE); return;
        }
        try {
            Conn c = new Conn();
            if (editId == null) {
                PreparedStatement ps = c.c.prepareStatement(
                    "INSERT INTO achievements (rollno, achievement_type, title, description, achievement_date, has_certificate, document_path) VALUES (?,?,?,?,?,?,?)");
                ps.setString(1, rollno); ps.setString(2, type); ps.setString(3, title);
                ps.setString(4, desc); ps.setString(5, date);
                ps.setString(6, selectedDocPath.isEmpty() ? "No" : "Yes");
                ps.setString(7, selectedDocPath); ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Achievement added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                PreparedStatement ps = c.c.prepareStatement(
                    "UPDATE achievements SET achievement_type=?, title=?, description=?, achievement_date=?, has_certificate=?, document_path=? WHERE id=?");
                ps.setString(1, type); ps.setString(2, title); ps.setString(3, desc);
                ps.setString(4, date); ps.setString(5, selectedDocPath.isEmpty() ? "No" : "Yes");
                ps.setString(6, selectedDocPath); ps.setInt(7, Integer.parseInt(editId)); ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Achievement updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            parent.loadAchievements();
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
