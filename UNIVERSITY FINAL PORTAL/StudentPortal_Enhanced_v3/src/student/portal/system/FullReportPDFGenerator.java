package student.portal.system;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class FullReportPDFGenerator {

    public static void generateFullReport(java.awt.Component parent) {
        try {
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Save Full Institution Report");
            fc.setSelectedFile(new File("FullReport_" +
                new SimpleDateFormat("yyyyMMdd_HHmm").format(new Date()) + ".html"));
            fc.setFileFilter(new FileNameExtensionFilter("HTML File (*.html)", "html"));
            fc.setAcceptAllFileFilterUsed(false);
            if (fc.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return;

            String filePath = fc.getSelectedFile().getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".html")) filePath += ".html";

            Conn conn = new Conn();
            if (conn.s == null) return;

            StringBuilder sb = new StringBuilder();

            // Custom wider header for full report
            sb.append("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>")
              .append("<title>Full Institution Report</title><style>")
              .append("*{box-sizing:border-box;margin:0;padding:0;}")
              .append("body{font-family:'Segoe UI',Arial,sans-serif;background:#ecf0f1;color:#2c3e50;}")
              .append(".wrap{max-width:1200px;margin:30px auto;background:#fff;")
              .append("  box-shadow:0 4px 20px rgba(0,0,0,.12);border-radius:6px;overflow:hidden;}")
              .append(".banner{padding:30px 40px;text-align:center;")
              .append("  background:linear-gradient(135deg,#2c3e50,#34495e);}")
              .append(".banner-title{font-size:22px;font-weight:700;color:#fff;letter-spacing:3px;}")
              .append(".banner-sub{font-size:14px;color:rgba(255,255,255,.8);margin:6px 0;}")
              .append(".banner-info{font-size:12px;color:rgba(255,255,255,.6);margin-top:4px;}")
              .append(".sec{padding:10px 24px;font-size:13px;font-weight:700;color:#fff;letter-spacing:.5px;}")
              .append(".sec.blue{background:#2980b9;}")
              .append(".sec.green{background:#27ae60;}")
              .append(".dt{width:100%;border-collapse:collapse;font-size:12px;}")
              .append(".dt th{padding:9px 10px;text-align:left;color:#fff;font-size:11px;}")
              .append(".dt.blue th{background:#2980b9;}")
              .append(".dt.green th{background:#27ae60;}")
              .append(".dt td{padding:7px 10px;border:1px solid #dde3ec;}")
              .append(".dt tr:nth-child(even) td{background:#f7faff;}")
              .append(".c{text-align:center;}")
              .append(".total{padding:8px 20px;font-size:13px;font-weight:600;")
              .append("  background:#f8f9fa;border-top:2px solid #dde3ec;}")
              .append(".foot{text-align:center;padding:18px;font-size:11px;color:#95a5a6;")
              .append("  border-top:1px solid #ecf0f1;margin-top:10px;}")
              .append("@media print{body{background:#fff;}.wrap{box-shadow:none;margin:0;border-radius:0;}}")
              .append("</style></head><body><div class='wrap'>");

            // Banner
            sb.append("<div class='banner'>")
              .append("<div class='banner-title'>&#127979; UNIVERSITY PORTAL</div>")
              .append("<div class='banner-sub'>FULL INSTITUTION REPORT</div>")
              .append("<div class='banner-info'>All Students &amp; Teachers &nbsp;&#124;&nbsp; Generated: ")
              .append(new SimpleDateFormat("dd MMMM yyyy, HH:mm").format(new Date()))
              .append("</div></div>");

            // ── STUDENTS ──────────────────────────────────────────────────
            sb.append("<div class='sec blue'>All Students</div>");
            sb.append("<table class='dt blue'><thead><tr>");
            for (String h : new String[]{"Roll No","Name","Course","Branch","Semester","Adm. Year","Email","Phone","CGPA"})
                sb.append("<th>").append(h).append("</th>");
            sb.append("</tr></thead><tbody>");

            ResultSet srs = conn.s.executeQuery("SELECT * FROM student ORDER BY rollno");
            int sCount = 0;
            while (srs.next()) {
                sCount++;
                sb.append("<tr>");
                String[] sv = {
                    srs.getString("rollno"),      srs.getString("name"),
                    srs.getString("course"),      srs.getString("branch"),
                    srs.getString("semester"),    srs.getString("admission_year"),
                    srs.getString("email"),       srs.getString("phone"),
                    String.format("%.2f", srs.getDouble("cgpa"))
                };
                for (String v : sv)
                    sb.append("<td>").append(StudentPDFGenerator.x(v)).append("</td>");
                sb.append("</tr>");
            }
            sb.append("</tbody></table>");
            sb.append("<div class='total'>Total Students: ").append(sCount).append("</div>");

            // ── TEACHERS ──────────────────────────────────────────────────
            sb.append("<div class='sec green' style='margin-top:20px;'>All Teachers</div>");
            sb.append("<table class='dt green'><thead><tr>");
            for (String h : new String[]{"ID","Name","Gender","Email","Phone","Education","Subject","Experience","Joining Date","Salary"})
                sb.append("<th>").append(h).append("</th>");
            sb.append("</tr></thead><tbody>");

            ResultSet trs = conn.s.executeQuery("SELECT * FROM teacher ORDER BY teacher_id");
            int tCount = 0;
            while (trs.next()) {
                tCount++;
                sb.append("<tr>");
                String[] tv = {
                    trs.getString("teacher_id"),  trs.getString("name"),
                    trs.getString("gender"),      trs.getString("email"),
                    trs.getString("phone"),       trs.getString("education"),
                    trs.getString("subject"),     trs.getString("experience") + " yrs",
                    StudentPDFGenerator.str(trs.getDate("joining_date")),
                    "Rs." + String.format("%.0f", trs.getDouble("salary"))
                };
                for (String v : tv)
                    sb.append("<td>").append(StudentPDFGenerator.x(v)).append("</td>");
                sb.append("</tr>");
            }
            sb.append("</tbody></table>");
            sb.append("<div class='total'>Total Teachers: ").append(tCount).append("</div>");

            sb.append("<div class='foot'>Generated by University Portal System &nbsp;&#124;&nbsp; ")
              .append(new SimpleDateFormat("dd MMMM yyyy, HH:mm").format(new Date()))
              .append("</div>");
            sb.append("</div></body></html>");

            try (PrintWriter pw = new PrintWriter(
                    new OutputStreamWriter(new FileOutputStream(filePath), "UTF-8"))) {
                pw.print(sb.toString());
            }

            int open = JOptionPane.showConfirmDialog(parent,
                "Full report saved!\n\nLocation: " + filePath +
                "\n\nOpen in browser now?\n(Then press Ctrl+P → Save as PDF)",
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
