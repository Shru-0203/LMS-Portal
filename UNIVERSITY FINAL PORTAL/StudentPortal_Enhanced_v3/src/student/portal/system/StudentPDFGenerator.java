package student.portal.system;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * StudentPDFGenerator
 * Generates a fully styled HTML report — open in browser, Ctrl+P → Save as PDF.
 * Zero external dependencies.
 */
public class StudentPDFGenerator {

    public static void generateStudentPDF(String rollno, java.awt.Component parent) {
        try {
            Conn conn = new Conn();
            if (conn.s == null) return; // DB connection failed

            ResultSet rs = conn.s.executeQuery(
                "SELECT * FROM student WHERE rollno='" + rollno + "'");
            if (!rs.next()) {
                JOptionPane.showMessageDialog(parent,
                    "Student not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // ── Choose save location ────────────────────────────────────────
            String studentName = rs.getString("name").replaceAll("\\s+", "_");
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Save Student Profile Report");
            fc.setSelectedFile(new File(studentName + "_Profile.html"));
            fc.setFileFilter(new FileNameExtensionFilter("HTML File (*.html)", "html"));
            fc.setAcceptAllFileFilterUsed(false);
            if (fc.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return;

            String filePath = fc.getSelectedFile().getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".html")) filePath += ".html";

            // ── Build HTML ──────────────────────────────────────────────────
            StringBuilder sb = new StringBuilder();

            sb.append(htmlHead("Student Profile — " + rs.getString("name")));

            // Banner
            sb.append("<div class='banner blue'>")
              .append("<div class='banner-title'>&#127979; UNIVERSITY PORTAL</div>")
              .append("<div class='banner-sub'>STUDENT PROFILE REPORT</div>")
              .append("<div class='banner-info'>")
              .append(x(rs.getString("name"))).append(" &nbsp;&#124;&nbsp; Roll No: ").append(rollno)
              .append(" &nbsp;&#124;&nbsp; ").append(x(rs.getString("course")))
              .append(" — ").append(x(rs.getString("branch")))
              .append("</div></div>");

            // Personal Info
            sb.append(secHeader("Personal Information", "blue"));
            sb.append("<table class='it'>");
            sb.append(tr("Roll Number",    rollno));
            sb.append(tr("Full Name",      rs.getString("name")));
            sb.append(tr("Father's Name",  rs.getString("fname")));
            sb.append(tr("Mother's Name",  rs.getString("mname")));
            sb.append(tr("Date of Birth",  str(rs.getDate("dob"))));
            sb.append(tr("Email",          rs.getString("email")));
            sb.append(tr("Phone",          rs.getString("phone")));
            sb.append(tr("Address",        rs.getString("address")));
            sb.append("</table>");

            // Academic Info
            sb.append(secHeader("Academic Information", "blue"));
            sb.append("<table class='it'>");
            sb.append(tr("Course",           rs.getString("course")));
            sb.append(tr("Branch",           rs.getString("branch")));
            sb.append(tr("Current Semester", rs.getString("semester")));
            sb.append(tr("Admission Year",   rs.getString("admission_year")));
            sb.append(tr("CGPA",             str(rs.getDouble("cgpa"))));
            sb.append("</table>");

            // Marks
            try {
                ResultSet mr = conn.s.executeQuery(
                    "SELECT * FROM marks WHERE rollno='" + rollno + "' ORDER BY semester, subject_name");
                boolean hasMr = false;
                StringBuilder mRows = new StringBuilder();
                while (mr.next()) {
                    hasMr = true;
                    int internal = mr.getInt("internal");
                    int external = mr.getInt("external");
                    int total    = internal + external;
                    mRows.append("<tr>")
                         .append("<td>").append(x(mr.getString("semester"))).append("</td>")
                         .append("<td>").append(x(mr.getString("subject_code"))).append("</td>")
                         .append("<td>").append(x(mr.getString("subject_name"))).append("</td>")
                         .append("<td class='c'>").append(internal).append("</td>")
                         .append("<td class='c'>").append(external).append("</td>")
                         .append("<td class='c'><strong>").append(total).append("</strong></td>")
                         .append("<td class='c'>").append(mr.getInt("credits")).append("</td>")
                         .append("</tr>");
                }
                if (hasMr) {
                    sb.append(secHeader("Academic Marks", "blue"));
                    sb.append("<table class='dt'><thead><tr>")
                      .append("<th>Semester</th><th>Code</th><th>Subject</th>")
                      .append("<th>Internal</th><th>External</th><th>Total</th><th>Credits</th>")
                      .append("</tr></thead><tbody>").append(mRows).append("</tbody></table>");
                }
            } catch (Exception ignored) {}

            // Attendance
            try {
                ResultSet at = conn.s.executeQuery(
                    "SELECT * FROM attendance WHERE rollno='" + rollno + "'");
                boolean hasAt = false;
                StringBuilder atRows = new StringBuilder();
                while (at.next()) {
                    hasAt = true;
                    int total    = at.getInt("total_classes");
                    int attended = at.getInt("attended");
                    double pct   = total > 0 ? (attended * 100.0 / total) : 0;
                    String color = pct >= 75 ? "#27ae60" : "#e74c3c";
                    atRows.append("<tr>")
                          .append("<td>").append(x(at.getString("subject_code"))).append("</td>")
                          .append("<td>").append(x(at.getString("subject_name"))).append("</td>")
                          .append("<td class='c'>").append(total).append("</td>")
                          .append("<td class='c'>").append(attended).append("</td>")
                          .append("<td class='c' style='color:").append(color).append(";font-weight:bold;'>")
                          .append(String.format("%.1f", pct)).append("%</td>")
                          .append("</tr>");
                }
                if (hasAt) {
                    sb.append(secHeader("Attendance Record", "blue"));
                    sb.append("<table class='dt'><thead><tr>")
                      .append("<th>Code</th><th>Subject</th><th>Total Classes</th>")
                      .append("<th>Attended</th><th>Percentage</th>")
                      .append("</tr></thead><tbody>").append(atRows).append("</tbody></table>");
                }
            } catch (Exception ignored) {}

            // Achievements
            try {
                ResultSet ar = conn.s.executeQuery(
                    "SELECT * FROM achievements WHERE rollno='" + rollno +
                    "' ORDER BY achievement_date DESC");
                boolean hasAr = false;
                StringBuilder aRows = new StringBuilder();
                while (ar.next()) {
                    hasAr = true;
                    aRows.append("<tr>")
                         .append("<td>").append(x(ar.getString("achievement_type"))).append("</td>")
                         .append("<td>").append(x(ar.getString("title"))).append("</td>")
                         .append("<td>").append(x(ar.getString("description"))).append("</td>")
                         .append("<td class='c'>").append(str(ar.getDate("achievement_date"))).append("</td>")
                         .append("<td class='c'>").append(x(ar.getString("has_certificate"))).append("</td>")
                         .append("</tr>");
                }
                if (hasAr) {
                    sb.append(secHeader("Achievements", "blue"));
                    sb.append("<table class='dt'><thead><tr>")
                      .append("<th>Type</th><th>Title</th><th>Description</th><th>Date</th><th>Certificate</th>")
                      .append("</tr></thead><tbody>").append(aRows).append("</tbody></table>");
                }
            } catch (Exception ignored) {}

            // Footer
            sb.append("<div class='foot'>")
              .append("Generated by University Portal &nbsp;&#124;&nbsp; ")
              .append(new SimpleDateFormat("dd MMMM yyyy, HH:mm").format(new Date()))
              .append("</div>");

            sb.append("</div></body></html>"); // close .wrap + body

            // ── Write file ──────────────────────────────────────────────────
            try (PrintWriter pw = new PrintWriter(
                    new OutputStreamWriter(new FileOutputStream(filePath), "UTF-8"))) {
                pw.print(sb.toString());
            }

            // ── Open in browser ─────────────────────────────────────────────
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

    // ═══════════════════════════════════════════════════════════════════════
    // Shared HTML helpers — used by TeacherPDFGenerator & FullReportPDFGenerator
    // ═══════════════════════════════════════════════════════════════════════

    static String htmlHead(String title) {
        return "<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>" +
            "<meta name='viewport' content='width=device-width,initial-scale=1'>" +
            "<title>" + title + "</title><style>" +
            "*{box-sizing:border-box;margin:0;padding:0;}" +
            "body{font-family:'Segoe UI',Arial,sans-serif;background:#ecf0f1;color:#2c3e50;}" +
            ".wrap{max-width:960px;margin:30px auto;background:#fff;" +
            "  box-shadow:0 4px 20px rgba(0,0,0,.12);border-radius:6px;overflow:hidden;}" +
            ".banner{padding:32px 40px;text-align:center;}" +
            ".banner.blue{background:linear-gradient(135deg,#2980b9,#1a5276);}" +
            ".banner.green{background:linear-gradient(135deg,#27ae60,#1e8449);}" +
            ".banner-title{font-size:22px;font-weight:700;color:#fff;letter-spacing:3px;}" +
            ".banner-sub{font-size:15px;color:rgba(255,255,255,.85);margin:6px 0;}" +
            ".banner-info{font-size:12px;color:rgba(255,255,255,.7);margin-top:6px;}" +
            ".sec{padding:10px 24px 6px;font-size:13px;font-weight:700;" +
            "  color:#fff;margin-top:0;letter-spacing:.5px;}" +
            ".sec.blue{background:#2980b9;}" +
            ".sec.green{background:#27ae60;}" +
            ".sec.dark{background:#34495e;}" +
            ".it{width:100%;border-collapse:collapse;margin-bottom:6px;}" +
            ".it td{padding:9px 20px;border:1px solid #dde3ec;font-size:13px;}" +
            ".it tr:nth-child(odd) td:first-child{background:#eaf2fb;font-weight:600;width:32%;}" +
            ".it tr:nth-child(even) td:first-child{background:#f4f8fd;font-weight:600;width:32%;}" +
            ".dt{width:100%;border-collapse:collapse;font-size:12px;margin-bottom:6px;}" +
            ".dt th{background:#34495e;color:#fff;padding:9px 12px;text-align:left;font-size:12px;}" +
            ".dt td{padding:8px 12px;border:1px solid #dde3ec;}" +
            ".dt tr:nth-child(even) td{background:#f7faff;}" +
            ".c{text-align:center;}" +
            ".foot{text-align:center;padding:18px;font-size:11px;color:#95a5a6;" +
            "  border-top:1px solid #ecf0f1;margin-top:20px;}" +
            "@media print{body{background:#fff;}.wrap{box-shadow:none;margin:0;border-radius:0;}}" +
            "</style></head><body><div class='wrap'>";
    }

    static String secHeader(String title, String colorClass) {
        return "<div class='sec " + colorClass + "'>" + x(title) + "</div>";
    }

    static String tr(String label, String value) {
        return "<tr><td>" + x(label) + "</td><td>" + x(value) + "</td></tr>";
    }

    static String x(String s) {
        if (s == null || s.trim().isEmpty()) return "—";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");
    }

    static String str(Object o) {
        return o == null ? "—" : o.toString();
    }
}
