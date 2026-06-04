package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Achievements extends JFrame implements ActionListener {

    String rollno;
    JTable achievementsTable, certificatesTable;
    DefaultTableModel achievementsModel, certificatesModel;
    JButton btnAddAchievement, btnEditAchievement, btnDeleteAchievement;
    JButton btnAddCertificate, btnEditCertificate, btnDeleteCertificate;
    JButton btnBack;
    JTabbedPane tabbedPane;

    Achievements(String rollno) {
        this.rollno = rollno;
        setSize(1150, 720);
        setLocation(150, 40);
        setLayout(null);
        setTitle("Achievements & Certificates");
        getContentPane().setBackground(new Color(245, 247, 250));

        // Header with gradient
        JPanel headerPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(231, 76, 60), getWidth(), 0, new Color(192, 57, 43));
                g2.setPaint(gp); g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setLayout(null);
        headerPanel.setBounds(0, 0, 1150, 75);
        add(headerPanel);

        JLabel heading = new JLabel("  Achievements & Certificates");
        heading.setBounds(30, 12, 500, 38);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        headerPanel.add(heading);

        JLabel subLbl = new JLabel("Manage your academic accomplishments and credentials");
        subLbl.setBounds(30, 52, 500, 18);
        subLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subLbl.setForeground(new Color(255, 200, 200));
        headerPanel.add(subLbl);

        // Tabbed Pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(20, 90, 1110, 510);
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(tabbedPane);

        // === Achievements Tab ===
        String[] achCols = {"ID","Type","Title","Description","Date","Document"};
        achievementsModel = new DefaultTableModel(achCols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        achievementsTable = buildStyledTable(achievementsModel);
        achievementsTable.getColumnModel().getColumn(0).setMaxWidth(0);
        achievementsTable.getColumnModel().getColumn(0).setMinWidth(0);
        achievementsTable.getColumnModel().getColumn(1).setPreferredWidth(110);
        achievementsTable.getColumnModel().getColumn(2).setPreferredWidth(220);
        achievementsTable.getColumnModel().getColumn(3).setPreferredWidth(320);
        achievementsTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        achievementsTable.getColumnModel().getColumn(5).setPreferredWidth(130);

        JPanel achTab = new JPanel(null);
        achTab.setBackground(new Color(250, 251, 253));
        JScrollPane achScroll = new JScrollPane(achievementsTable);
        achScroll.setBounds(15, 15, 1075, 395);
        achScroll.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 232), 1));
        achTab.add(achScroll);

        btnAddAchievement = makeBtn("+ Add Achievement", new Color(46, 204, 113), 15, 425);
        btnEditAchievement = makeBtn("Edit Selected", new Color(52, 152, 219), 215, 425);
        btnDeleteAchievement = makeBtn("Delete Selected", new Color(231, 76, 60), 415, 425);
        achTab.add(btnAddAchievement); btnAddAchievement.addActionListener(this);
        achTab.add(btnEditAchievement); btnEditAchievement.addActionListener(this);
        achTab.add(btnDeleteAchievement); btnDeleteAchievement.addActionListener(this);
        tabbedPane.addTab("  Achievements  ", achTab);

        // === Certificates Tab ===
        String[] certCols = {"ID","Title","Issuing Organization","Description","Date Issued","Document"};
        certificatesModel = new DefaultTableModel(certCols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        certificatesTable = buildStyledTable(certificatesModel);
        certificatesTable.getColumnModel().getColumn(0).setMaxWidth(0);
        certificatesTable.getColumnModel().getColumn(0).setMinWidth(0);
        certificatesTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        certificatesTable.getColumnModel().getColumn(2).setPreferredWidth(200);
        certificatesTable.getColumnModel().getColumn(3).setPreferredWidth(280);
        certificatesTable.getColumnModel().getColumn(4).setPreferredWidth(110);
        certificatesTable.getColumnModel().getColumn(5).setPreferredWidth(130);

        JPanel certTab = new JPanel(null);
        certTab.setBackground(new Color(250, 251, 253));
        JScrollPane certScroll = new JScrollPane(certificatesTable);
        certScroll.setBounds(15, 15, 1075, 395);
        certScroll.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 232), 1));
        certTab.add(certScroll);

        btnAddCertificate = makeBtn("+ Add Certificate", new Color(155, 89, 182), 15, 425);
        btnEditCertificate = makeBtn("Edit Selected", new Color(52, 152, 219), 215, 425);
        btnDeleteCertificate = makeBtn("Delete Selected", new Color(231, 76, 60), 415, 425);
        certTab.add(btnAddCertificate); btnAddCertificate.addActionListener(this);
        certTab.add(btnEditCertificate); btnEditCertificate.addActionListener(this);
        certTab.add(btnDeleteCertificate); btnDeleteCertificate.addActionListener(this);
        tabbedPane.addTab("  Certificates  ", certTab);

        // Back button
        btnBack = new JButton("Back to Dashboard");
        btnBack.setBounds(20, 618, 200, 38);
        btnBack.setBackground(new Color(52, 73, 94));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBack.setFocusPainted(false); btnBack.setBorderPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(this);
        add(btnBack);

        loadAchievements();
        loadCertificates();
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private JTable buildStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(36);
        table.setSelectionBackground(new Color(232, 244, 253));
        table.setSelectionForeground(new Color(30, 30, 30));
        table.setGridColor(new Color(235, 238, 242));
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(52, 73, 94));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                if (!sel) {
                    setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                    setForeground(new Color(44, 62, 80));
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });
        return table;
    }

    private JButton makeBtn(String text, Color bg, int x, int y) {
        JButton b = new JButton(text);
        b.setBounds(x, y, 185, 40);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        Color hover = bg.darker();
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(hover); }
            public void mouseExited(MouseEvent e)  { b.setBackground(bg); }
        });
        return b;
    }

    void loadAchievements() {
        achievementsModel.setRowCount(0);
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                "SELECT id, achievement_type, title, description, achievement_date, document_path " +
                "FROM achievements WHERE rollno='" + rollno + "' ORDER BY achievement_date DESC");
            while (rs.next()) {
                String doc = rs.getString("document_path");
                achievementsModel.addRow(new Object[]{
                    rs.getString("id"),
                    rs.getString("achievement_type"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("achievement_date"),
                    (doc != null && !doc.isEmpty()) ? "[Attached]" : "None"
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    void loadCertificates() {
        certificatesModel.setRowCount(0);
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                "SELECT id, title, issuing_org, description, issue_date, document_path " +
                "FROM certificates WHERE owner_id='" + rollno + "' AND owner_type='student' " +
                "ORDER BY issue_date DESC");
            while (rs.next()) {
                String doc = rs.getString("document_path");
                certificatesModel.addRow(new Object[]{
                    rs.getString("id"),
                    rs.getString("title"),
                    rs.getString("issuing_org"),
                    rs.getString("description"),
                    rs.getString("issue_date"),
                    (doc != null && !doc.isEmpty()) ? "[Attached]" : "None"
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void actionPerformed(ActionEvent ae) {
        Object src = ae.getSource();
        if (src == btnAddAchievement) {
            new AchievementDialog(this, rollno, null).setVisible(true);
        } else if (src == btnEditAchievement) {
            int row = achievementsTable.getSelectedRow();
            if (row < 0) { showErr("Please select an achievement to edit."); return; }
            new AchievementDialog(this, rollno, (String) achievementsModel.getValueAt(row, 0)).setVisible(true);
        } else if (src == btnDeleteAchievement) {
            int row = achievementsTable.getSelectedRow();
            if (row < 0) { showErr("Please select an achievement to delete."); return; }
            if (confirm("Delete this achievement?")) {
                try {
                    Conn c = new Conn();
                    c.s.executeUpdate("DELETE FROM achievements WHERE id=" + achievementsModel.getValueAt(row, 0));
                    JOptionPane.showMessageDialog(this, "Achievement deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadAchievements();
                } catch (Exception ex) { showErr("Error deleting."); }
            }
        } else if (src == btnAddCertificate) {
            new CertificateDialog(this, rollno, "student", null).setVisible(true);
        } else if (src == btnEditCertificate) {
            int row = certificatesTable.getSelectedRow();
            if (row < 0) { showErr("Please select a certificate to edit."); return; }
            new CertificateDialog(this, rollno, "student", (String) certificatesModel.getValueAt(row, 0)).setVisible(true);
        } else if (src == btnDeleteCertificate) {
            int row = certificatesTable.getSelectedRow();
            if (row < 0) { showErr("Please select a certificate to delete."); return; }
            if (confirm("Delete this certificate?")) {
                try {
                    Conn c = new Conn();
                    c.s.executeUpdate("DELETE FROM certificates WHERE id=" + certificatesModel.getValueAt(row, 0));
                    JOptionPane.showMessageDialog(this, "Certificate deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadCertificates();
                } catch (Exception ex) { showErr("Error deleting."); }
            }
        } else if (src == btnBack) {
            setVisible(false);
        }
    }

    private void showErr(String msg) { JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
    private boolean confirm(String msg) { return JOptionPane.showConfirmDialog(this, msg, "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION; }
    public void refreshAll() { loadAchievements(); loadCertificates(); }
}
