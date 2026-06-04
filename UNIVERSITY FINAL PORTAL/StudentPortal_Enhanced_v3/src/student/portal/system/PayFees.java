package student.portal.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.UUID;

public class PayFees extends JFrame implements ActionListener {

    String rollno;
    JButton btnPay, btnBack;
    JLabel lblPending, lblStatus;
    double pendingAmount = 0;

    PayFees(String rollno) {
        this.rollno = rollno;
        setTitle("Pay Fees");
        setSize(620, 520);
        setLocation(350, 120);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel bg = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(230, 248, 238), getWidth(), getHeight(), new Color(210, 240, 225));
                g2.setPaint(gp); g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bg.setBounds(0, 0, 620, 520);
        setContentPane(bg);

        // Header
        JPanel header = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(30, 160, 90), getWidth(), 0, new Color(46, 204, 113));
                g2.setPaint(gp); g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setBounds(0, 0, 620, 70); bg.add(header);
        JLabel hLbl = new JLabel("  Proceed to Pay");
        hLbl.setBounds(20, 15, 400, 40);
        hLbl.setFont(new Font("Segoe UI", Font.BOLD, 26));
        hLbl.setForeground(Color.WHITE); header.add(hLbl);

        // Fee summary card
        JPanel card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0,0,0,12)); g2.fillRoundRect(4,4,getWidth()-2,getHeight()-2,16,16);
                g2.setColor(Color.WHITE); g2.fillRoundRect(0,0,getWidth()-6,getHeight()-6,16,16);
                g2.setColor(new Color(46,204,113)); g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0,0,getWidth()-7,getHeight()-7,16,16);
            }
        };
        card.setBounds(60, 100, 500, 230); card.setOpaque(false); bg.add(card);

        JLabel lbl1 = new JLabel("Payment Summary", JLabel.CENTER);
        lbl1.setBounds(0, 18, 494, 26);
        lbl1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl1.setForeground(new Color(46, 204, 113)); card.add(lbl1);

        JSeparator sep = new JSeparator();
        sep.setBounds(30, 50, 434, 2); card.add(sep);

        JLabel lPending = new JLabel("Amount Due:");
        lPending.setBounds(50, 68, 200, 28);
        lPending.setFont(new Font("Segoe UI", Font.PLAIN, 15)); card.add(lPending);

        lblPending = new JLabel("Loading...");
        lblPending.setBounds(260, 68, 200, 28);
        lblPending.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblPending.setForeground(new Color(231, 76, 60)); card.add(lblPending);

        JLabel lMode = new JLabel("Payment Mode:");
        lMode.setBounds(50, 110, 200, 28);
        lMode.setFont(new Font("Segoe UI", Font.PLAIN, 15)); card.add(lMode);
        JLabel modeVal = new JLabel("UPI / Net Banking / Card");
        modeVal.setBounds(260, 110, 220, 28);
        modeVal.setFont(new Font("Segoe UI", Font.BOLD, 15));
        modeVal.setForeground(new Color(41, 128, 185)); card.add(modeVal);

        JLabel lNote = new JLabel("<html><i>Click 'Pay Now' to complete your payment securely.</i></html>");
        lNote.setBounds(50, 155, 400, 30);
        lNote.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lNote.setForeground(new Color(120,130,140)); card.add(lNote);

        // Status
        lblStatus = new JLabel("", JLabel.CENTER);
        lblStatus.setBounds(60, 342, 500, 24);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 13)); bg.add(lblStatus);

        // Buttons
        btnPay = makeBtn("Pay Now", new Color(30, 160, 90), new Color(46, 204, 113));
        btnPay.setBounds(100, 375, 180, 46); btnPay.addActionListener(this); bg.add(btnPay);

        btnBack = makeBtn("Cancel", new Color(80, 95, 110), new Color(110, 125, 140));
        btnBack.setBounds(330, 375, 180, 46); btnBack.addActionListener(this); bg.add(btnBack);

        loadPendingAmount();
        setVisible(true);
    }

    private void loadPendingAmount() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                "SELECT SUM(amount) AS pending FROM fees WHERE rollno='" + rollno + "' AND status='Pending'");
            if (rs.next()) {
                pendingAmount = rs.getDouble("pending");
                lblPending.setText(pendingAmount > 0 ? "₹" + (int) pendingAmount : "₹0 (All Paid!)");
                if (pendingAmount == 0) btnPay.setEnabled(false);
            }
        } catch (Exception e) {
            pendingAmount = 50000;
            lblPending.setText("₹50,000");
        }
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
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false); btn.setBorderPainted(false); btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnBack) { setVisible(false); return; }
        if (ae.getSource() == btnPay) {
            btnPay.setEnabled(false);
            lblStatus.setForeground(new Color(41, 128, 185));
            lblStatus.setText("Processing payment...");

            Timer processing = new Timer(1800, e -> {
                String txnId = "TXN" + System.currentTimeMillis();
                // Try to update DB
                try {
                    Conn c = new Conn();
                    c.s.executeUpdate(
                        "UPDATE fees SET status='Paid', payment_date=CURDATE(), transaction_id='" + txnId +
                        "' WHERE rollno='" + rollno + "' AND status='Pending'");
                } catch (Exception ex) { ex.printStackTrace(); }

                // Show success dialog
                JDialog dlg = new JDialog(this, "Payment Successful", true);
                dlg.setSize(420, 280);
                dlg.setLocationRelativeTo(this);
                dlg.setLayout(null);
                JPanel dp = new JPanel(null) {
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g;
                        GradientPaint gp = new GradientPaint(0,0,new Color(230,248,238),getWidth(),getHeight(),new Color(200,240,220));
                        g2.setPaint(gp); g2.fillRect(0,0,getWidth(),getHeight());
                    }
                };
                dp.setBounds(0,0,420,280); dlg.setContentPane(dp);

                JLabel tick = new JLabel("✅", JLabel.CENTER);
                tick.setBounds(0, 20, 420, 50);
                tick.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42)); dp.add(tick);

                JLabel ok = new JLabel("Payment Successful!", JLabel.CENTER);
                ok.setBounds(0, 75, 420, 35);
                ok.setFont(new Font("Segoe UI", Font.BOLD, 22));
                ok.setForeground(new Color(39, 174, 96)); dp.add(ok);

                JLabel amtLbl = new JLabel("Amount Paid: ₹" + (int) pendingAmount, JLabel.CENTER);
                amtLbl.setBounds(0, 115, 420, 24);
                amtLbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
                amtLbl.setForeground(new Color(60, 80, 100)); dp.add(amtLbl);

                JLabel txnLbl = new JLabel("Transaction ID: " + txnId, JLabel.CENTER);
                txnLbl.setBounds(0, 142, 420, 22);
                txnLbl.setFont(new Font("Segoe UI", Font.ITALIC, 12));
                txnLbl.setForeground(new Color(100, 120, 140)); dp.add(txnLbl);

                JButton close = new JButton("Done") {
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g;
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(new Color(46, 204, 113)); g2.fillRoundRect(0,0,getWidth(),getHeight(),10,10);
                        g2.setColor(Color.WHITE); g2.setFont(getFont());
                        FontMetrics fm = g2.getFontMetrics();
                        g2.drawString(getText(),(getWidth()-fm.stringWidth(getText()))/2,(getHeight()+fm.getAscent()-fm.getDescent())/2);
                    }
                };
                close.setBounds(145, 185, 130, 42);
                close.setFont(new Font("Segoe UI", Font.BOLD, 14));
                close.setFocusPainted(false); close.setBorderPainted(false); close.setContentAreaFilled(false);
                close.setCursor(new Cursor(Cursor.HAND_CURSOR));
                close.addActionListener(ev2 -> { dlg.dispose(); setVisible(false); });
                dp.add(close);

                dlg.setVisible(true);
            });
            processing.setRepeats(false);
            processing.start();
        }
    }
}
