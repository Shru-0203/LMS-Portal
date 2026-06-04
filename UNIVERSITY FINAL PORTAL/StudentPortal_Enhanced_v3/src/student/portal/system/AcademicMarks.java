package student.portal.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * AcademicMarks v3
 * Req 4: Shows semester-wise marks entered by teachers.
 * Reads from marks table: student_id, teacher_id, subject, semester, marks
 * Organized by semester, shows only teacher-entered data.
 */
public class AcademicMarks extends JFrame implements ActionListener {

    String rollno;
    JComboBox<String> semesterChoice;
    JTable table;
    DefaultTableModel model;
    JButton btnView, btnBack;
    JLabel lblMsg, lblAvgMarks;

    AcademicMarks(String rollno) {
        this.rollno = rollno;
        setTitle("Academic Marks");
        setSize(950, 680);
        setLocation(200, 60);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 247, 250));

        // Header
        JPanel header = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(39, 109, 195), getWidth(), 0, new Color(52, 152, 219));
                g2.setPaint(gp); g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setBounds(0, 0, 950, 72); add(header);
        JLabel hLbl = new JLabel("  Academic Marks");
        hLbl.setBounds(20, 15, 400, 42);
        hLbl.setFont(new Font("Segoe UI", Font.BOLD, 28));
        hLbl.setForeground(Color.WHITE); header.add(hLbl);
        JLabel subHdr = new JLabel("Roll No: " + rollno);
        subHdr.setBounds(700, 24, 220, 24);
        subHdr.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subHdr.setForeground(new Color(200, 230, 255)); header.add(subHdr);

        // Average card
        JPanel avgCard = new JPanel(null);
        avgCard.setBackground(Color.WHITE);
        avgCard.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 2));
        avgCard.setBounds(620, 90, 290, 80); add(avgCard);
        JLabel avgTitle = new JLabel("  Semester Average Marks");
        avgTitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        avgTitle.setForeground(new Color(90,100,120));
        avgTitle.setBounds(10, 12, 270, 18); avgCard.add(avgTitle);
        lblAvgMarks = new JLabel("—");
        lblAvgMarks.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblAvgMarks.setForeground(new Color(41, 128, 185));
        lblAvgMarks.setBounds(10, 34, 270, 36); avgCard.add(lblAvgMarks);

        // Semester selector
        JLabel semLbl = new JLabel("Select Semester:");
        semLbl.setBounds(30, 108, 150, 30);
        semLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14)); add(semLbl);

        String[] sems = {"Sem 1","Sem 2","Sem 3","Sem 4","Sem 5","Sem 6","Sem 7","Sem 8"};
        semesterChoice = new JComboBox<>(sems);
        semesterChoice.setBounds(188, 108, 160, 34);
        semesterChoice.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        semesterChoice.setBackground(Color.WHITE); add(semesterChoice);

        btnView = makeBtn("View Marks", new Color(41, 128, 185), new Color(52, 152, 219));
        btnView.setBounds(362, 107, 160, 36); btnView.addActionListener(this); add(btnView);

        // Info label
        lblMsg = new JLabel("", JLabel.CENTER);
        lblMsg.setBounds(30, 148, 890, 24);
        lblMsg.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblMsg.setForeground(new Color(130, 140, 160)); add(lblMsg);

        // Table — Req 4: Semester | Subject | Marks | Teacher
        String[] cols = {"Semester","Subject","Marks","Grade","Entered By"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model) {
            public Component prepareRenderer(TableCellRenderer r, int row, int col) {
                Component comp = super.prepareRenderer(r, row, col);
                if (!isRowSelected(row))
                    comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 247, 255));
                if (col == 3 && comp instanceof JLabel) {
                    String grade = (String) getValueAt(row, col);
                    if (grade != null) {
                        if (grade.equals("O") || grade.equals("A+")) comp.setForeground(new Color(39, 174, 96));
                        else if (grade.equals("A") || grade.equals("B+")) comp.setForeground(new Color(41, 128, 185));
                        else if (grade.equals("B") || grade.equals("C"))  comp.setForeground(new Color(230, 126, 34));
                        else comp.setForeground(new Color(231, 76, 60));
                        ((JLabel)comp).setFont(new Font("Segoe UI", Font.BOLD, 14));
                    }
                } else {
                    comp.setForeground(new Color(50, 60, 80));
                }
                return comp;
            }
        };
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(36);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(200, 225, 255));

        JTableHeader th = table.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 14));
        th.setBackground(new Color(52, 73, 94));
        th.setForeground(Color.WHITE);
        th.setPreferredSize(new Dimension(0, 40));

        table.getColumnModel().getColumn(0).setPreferredWidth(90);
        table.getColumnModel().getColumn(1).setPreferredWidth(280);
        table.getColumnModel().getColumn(2).setPreferredWidth(80);
        table.getColumnModel().getColumn(3).setPreferredWidth(70);
        table.getColumnModel().getColumn(4).setPreferredWidth(200);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(30, 180, 890, 420);
        sp.setBorder(BorderFactory.createLineBorder(new Color(210, 220, 235), 1));
        add(sp);

        btnBack = makeBtn("Back to Dashboard", new Color(52, 73, 94), new Color(80, 100, 120));
        btnBack.setBounds(375, 615, 200, 38); btnBack.addActionListener(this); add(btnBack);

        // Auto-load Sem 6 or first available
        loadMarks("Sem 6");
        semesterChoice.setSelectedItem("Sem 6");

        setVisible(true);
    }

    /**
     * Req 4: Load marks from teacher-entered data only.
     * Shows semester, subject, marks, grade, teacher name.
     */
    private void loadMarks(String semester) {
        model.setRowCount(0);
        lblMsg.setText("Loading...");
        lblAvgMarks.setText("—");

        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            boolean hasData = false;
            double totalMarks = 0;
            int count = 0;

            protected Void doInBackground() throws Exception {
                Thread.sleep(250);
                try {
                    Conn c = new Conn();
                    // Req 4: Join marks with teacher to show teacher name
                    PreparedStatement ps = c.prepare(
                        "SELECT m.semester, m.subject, m.marks, t.name AS teacher_name " +
                        "FROM marks m " +
                        "LEFT JOIN teacher t ON m.teacher_id = t.teacher_id " +
                        "WHERE m.student_id=? AND m.semester=? " +
                        "ORDER BY m.subject");
                    ps.setString(1, rollno);
                    ps.setString(2, semester);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        hasData = true;
                        int marks = rs.getInt("marks");
                        String grade = calcGrade(marks);
                        totalMarks += marks;
                        count++;
                        model.addRow(new Object[]{
                            rs.getString("semester"),
                            rs.getString("subject"),
                            marks,
                            grade,
                            rs.getString("teacher_name") != null ? rs.getString("teacher_name") : "Unknown"
                        });
                    }
                } catch (Exception e) { e.printStackTrace(); }
                return null;
            }

            protected void done() {
                if (!hasData) {
                    lblMsg.setForeground(new Color(170, 130, 50));
                    lblMsg.setText("⚠  No marks entered by teachers for " + semester + " yet. Please check back later.");
                } else {
                    lblMsg.setText("");
                    double avg = count > 0 ? totalMarks / count : 0;
                    lblAvgMarks.setText(String.format("%.1f / 100", avg));
                }
            }
        };
        worker.execute();
    }

    private String calcGrade(int m) {
        if (m >= 90) return "O";
        if (m >= 80) return "A+";
        if (m >= 70) return "A";
        if (m >= 60) return "B+";
        if (m >= 50) return "B";
        if (m >= 40) return "C";
        return "F";
    }

    private JButton makeBtn(String text, Color c1, Color c2) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), 0, c2);
                g2.setPaint(gp); g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Color.WHITE); g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), (getWidth()-fm.stringWidth(getText()))/2, (getHeight()+fm.getAscent()-fm.getDescent())/2);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false); btn.setBorderPainted(false); btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnView) loadMarks((String) semesterChoice.getSelectedItem());
        else if (ae.getSource() == btnBack) setVisible(false);
    }
}
