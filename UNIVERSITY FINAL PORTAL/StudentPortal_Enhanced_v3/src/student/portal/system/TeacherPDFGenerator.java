package student.portal.system;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class TeacherPDFGenerator {

    public static void generateTeacherPDF(String teacherId, java.awt.Component parent) {
        try {
            Conn conn = new Conn();
            if (conn.s == null) return;

            ResultSet rs = conn.s.executeQuery(
                "SELECT * FROM teacher WHERE teacher_id='" + teacherId + "'");
            if (!rs.next()) {
                JOptionPane.showMessageDialog(parent,
                    "Teacher not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String name = rs.getString("name").replaceAll("\\s+", "_");
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Save Teacher Profile Report");
            fc.setSelectedFile(new File(name + "_Profile.html"));
            fc.setFileFilter(new FileNameExtensionFilter("HTML File (*.html)", "html"));
            fc.setAcceptAllFileFilterUsed(false);
            if (fc.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return;

            String filePath = fc.getSelectedFile().getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".html")) filePath += ".html";

            StringBuilder sb = new StringBuilder();
            sb.append(StudentPDFGenerator.htmlHead("Teacher Profile — " + rs.getString("name")));

            sb.append("<div class='banner green'>")
              .append("<div class='banner-title'>&#127979; UNIVERSITY PORTAL</div>")
              .append("<div class='banner-sub'>TEACHER PROFILE REPORT</div>")
              .append("<div class='banner-info'>")
              .append(StudentPDFGenerator.x(rs.getString("name")))
              .append(" &nbsp;&#124;&nbsp; ID: ").append(teacherId)
              .append(" &nbsp;&#124;&nbsp; ").append(StudentPDFGenerator.x(rs.getString("subject")))
              .append("</div></div>");

            sb.append(StudentPDFGenerator.secHeader("Personal Information", "green"));
            sb.append("<table class='it'>");
            sb.append(StudentPDFGenerator.tr("Teacher ID",   teacherId));
            sb.append(StudentPDFGenerator.tr("Full Name",    rs.getString("name")));
            sb.append(StudentPDFGenerator.tr("Date of Birth",StudentPDFGenerator.str(rs.getDate("dob"))));
            sb.append(StudentPDFGenerator.tr("Gender",       rs.getString("gender")));
            sb.append(StudentPDFGenerator.tr("Email",        rs.getString("email")));
            sb.append(StudentPDFGenerator.tr("Phone",        rs.getString("phone")));
            sb.append(StudentPDFGenerator.tr("Address",      rs.getString("address")));
            sb.append("</table>");

            sb.append(StudentPDFGenerator.secHeader("Professional Information", "green"));
            sb.append("<table class='it'>");
            sb.append(StudentPDFGenerator.tr("Education",    rs.getString("education")));
            sb.append(StudentPDFGenerator.tr("Subject",      rs.getString("subject")));
            sb.append(StudentPDFGenerator.tr("Experience",   rs.getString("experience") + " years"));
            sb.append(StudentPDFGenerator.tr("Joining Date", StudentPDFGenerator.str(rs.getDate("joining_date"))));
            sb.append(StudentPDFGenerator.tr("Salary",       "Rs. " + rs.getDouble("salary")));
            sb.append("</table>");

            // Teacher Achievements
            try {
                ResultSet ar = conn.s.executeQuery(
                    "SELECT * FROM teacher_achievements WHERE teacher_id='" + teacherId +
                    "' ORDER BY achievement_date DESC");
                boolean hasAr = false;
                StringBuilder aRows = new StringBuilder();
                while (ar.next()) {
                    hasAr = true;
                    aRows.append("<tr>")
                         .append("<td>").append(StudentPDFGenerator.x(ar.getString("achievement_type"))).append("</td>")
                         .append("<td>").append(StudentPDFGenerator.x(ar.getString("title"))).append("</td>")
                         .append("<td>").append(StudentPDFGenerator.x(ar.getString("description"))).append("</td>")
                         .append("<td class='c'>").append(StudentPDFGenerator.str(ar.getDate("achievement_date"))).append("</td>")
                         .append("</tr>");
                }
                if (hasAr) {
                    sb.append(StudentPDFGenerator.secHeader("Achievements", "green"));
                    sb.append("<table class='dt'><thead><tr>")
                      .append("<th>Type</th><th>Title</th><th>Description</th><th>Date</th>")
                      .append("</tr></thead><tbody>").append(aRows).append("</tbody></table>");
                }
            } catch (Exception ignored) {}

            // Teacher Certificates
            try {
                ResultSet cr = conn.s.executeQuery(
                    "SELECT * FROM certificates WHERE owner_id='" + teacherId +
                    "' AND owner_type='teacher' ORDER BY issue_date DESC");
                boolean hasCr = false;
                StringBuilder cRows = new StringBuilder();
                while (cr.next()) {
                    hasCr = true;
                    cRows.append("<tr>")
                         .append("<td>").append(StudentPDFGenerator.x(cr.getString("title"))).append("</td>")
                         .append("<td>").append(StudentPDFGenerator.x(cr.getString("issuing_org"))).append("</td>")
                         .append("<td>").append(StudentPDFGenerator.x(cr.getString("description"))).append("</td>")
                         .append("<td class='c'>").append(StudentPDFGenerator.str(cr.getDate("issue_date"))).append("</td>")
                         .append("</tr>");
                }
                if (hasCr) {
                    sb.append(StudentPDFGenerator.secHeader("Certifications", "green"));
                    sb.append("<table class='dt'><thead><tr>")
                      .append("<th>Title</th><th>Issuing Organization</th><th>Description</th><th>Date</th>")
                      .append("</tr></thead><tbody>").append(cRows).append("</tbody></table>");
                }
            } catch (Exception ignored) {}

            sb.append("<div class='foot'>Generated by University Portal &nbsp;&#124;&nbsp; ")
              .append(new SimpleDateFormat("dd MMMM yyyy, HH:mm").format(new Date()))
              .append("</div>");
            sb.append("</div></body></html>");

            try (PrintWriter pw = new PrintWriter(
                    new OutputStreamWriter(new FileOutputStream(filePath), "UTF-8"))) {
                pw.print(sb.toString());
            }

            int open = JOptionPane.showConfirmDialog(parent,
                "Profile saved successfully!\n\nLocation: " + filePath +
                "\n\nOpen in browser now?\n(Then press Ctrl+P → Save as PDF for a PDF copy)",
                "Report Saved", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
            if (open == JOptionPane.YES_OPTION)
                java.awt.Desktop.getDesktop().open(new File(filePath));

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(parent,
                "Could not generate report:\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
