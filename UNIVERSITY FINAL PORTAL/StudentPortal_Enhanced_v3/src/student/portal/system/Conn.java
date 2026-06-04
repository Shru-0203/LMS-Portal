package student.portal.system;

import java.sql.*;
import java.io.*;
import java.util.Properties;
import javax.swing.*;
import java.awt.*;

/**
 * Conn v4 - Fixed
 * - con is guaranteed non-null after successful connect (was sometimes null before)
 * - prepareStatement() helper throws clear SQLException if not connected
 * - Single static connection reuse to avoid repeated password dialogs
 */
public class Conn {
    Connection c;
    Connection con;   // alias — always same object as c after successful connect
    Statement  s;

    private static String savedHost     = "localhost";
    private static String savedPort     = "3306";
    private static String savedUser     = "root";
    private static String savedPassword = null;

    // Reuse a single live connection for the whole session
    private static Connection sharedConn = null;

    Conn() {
        // Try to reuse existing live connection first
        try {
            if (sharedConn != null && !sharedConn.isClosed()) {
                c = con = sharedConn;
                s = c.createStatement();
                return;
            }
        } catch (SQLException ignored) {}

        loadConfig();
        if (savedPassword == null) {
            if (!showSetupDialog()) return;
        }
        if (!tryConnect()) {
            savedPassword = null;
            if (!showSetupDialog()) return;
            tryConnect();
        }
    }

    private boolean tryConnect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://" + savedHost + ":" + savedPort +
                "/studentportal?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
            c = DriverManager.getConnection(url, savedUser, savedPassword);
            con = c;                    // guarantee con == c always
            sharedConn = c;             // cache for reuse
            s = c.createStatement();
            saveConfig();
            return true;
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                "MySQL Driver not found!\nAdd mysql-connector-java-8.0.28.jar to lib/ folder.",
                "Driver Error", JOptionPane.ERROR_MESSAGE);
            return false;
        } catch (SQLException e) {
            String msg;
            int code = e.getErrorCode();
            if      (code == 1045) msg = "Wrong MySQL username or password!\nCheck your credentials.";
            else if (code == 1049) msg = "Database 'studentportal' not found!\nRun database_setup.sql first.";
            else if (e.getMessage() != null &&
                    (e.getMessage().contains("refused") || e.getMessage().contains("link failure")))
                msg = "Cannot connect to MySQL!\nMake sure MySQL Server is running.";
            else msg = "Database Error:\n" + e.getMessage();
            JOptionPane.showMessageDialog(null, msg, "Connection Error", JOptionPane.ERROR_MESSAGE);
            savedPassword = null;
            return false;
        }
    }

    /**
     * Safe PreparedStatement factory — throws immediately if not connected.
     * Use instead of conn.prepare() to get clear errors.
     */
    public PreparedStatement prepare(String sql) throws SQLException {
        if (con == null) throw new SQLException("Not connected to database. Check MySQL credentials.");
        return con.prepareStatement(sql);
    }

    private boolean showSetupDialog() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 8, 6, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;

        JLabel header = new JLabel("MySQL Database Connection", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setForeground(new Color(41, 128, 185));
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2; panel.add(header, gc);

        JLabel sub = new JLabel("Enter your MySQL credentials to connect.", JLabel.CENTER);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(Color.GRAY);
        gc.gridy = 1; panel.add(sub, gc);
        gc.gridwidth = 1;

        gc.gridy = 2; gc.gridx = 0; gc.weightx = 0; panel.add(new JLabel("Host:"), gc);
        JTextField tfHost = new JTextField(savedHost, 15);
        gc.gridx = 1; gc.weightx = 1; panel.add(tfHost, gc);

        gc.gridy = 3; gc.gridx = 0; gc.weightx = 0; panel.add(new JLabel("Port:"), gc);
        JTextField tfPort = new JTextField(savedPort, 15);
        gc.gridx = 1; gc.weightx = 1; panel.add(tfPort, gc);

        gc.gridy = 4; gc.gridx = 0; gc.weightx = 0; panel.add(new JLabel("Username:"), gc);
        JTextField tfUser = new JTextField(savedUser, 15);
        gc.gridx = 1; gc.weightx = 1; panel.add(tfUser, gc);

        gc.gridy = 5; gc.gridx = 0; gc.weightx = 0; panel.add(new JLabel("Password:"), gc);
        JPasswordField tfPass = new JPasswordField(15);
        if (savedPassword != null) tfPass.setText(savedPassword);
        gc.gridx = 1; gc.weightx = 1; panel.add(tfPass, gc);

        JLabel hint = new JLabel("Tip: Leave password blank if MySQL has no password set.", JLabel.CENTER);
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        hint.setForeground(Color.GRAY);
        gc.gridy = 6; gc.gridx = 0; gc.gridwidth = 2; panel.add(hint, gc);

        int result = JOptionPane.showConfirmDialog(null, panel,
            "University Portal — Database Setup",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) return false;
        savedHost     = tfHost.getText().trim().isEmpty() ? "localhost" : tfHost.getText().trim();
        savedPort     = tfPort.getText().trim().isEmpty() ? "3306"      : tfPort.getText().trim();
        savedUser     = tfUser.getText().trim().isEmpty() ? "root"      : tfUser.getText().trim();
        savedPassword = new String(tfPass.getPassword());
        return true;
    }

    private static final String CONFIG_FILE = "db_config.properties";

    private static void loadConfig() {
        File f = new File(CONFIG_FILE);
        if (!f.exists()) return;
        try (InputStream in = new FileInputStream(f)) {
            Properties p = new Properties();
            p.load(in);
            savedHost     = p.getProperty("host",     "localhost");
            savedPort     = p.getProperty("port",     "3306");
            savedUser     = p.getProperty("user",     "root");
            savedPassword = p.getProperty("password", null);
        } catch (Exception ignored) {}
    }

    private static void saveConfig() {
        try (OutputStream out = new FileOutputStream(CONFIG_FILE)) {
            Properties p = new Properties();
            p.setProperty("host",     savedHost);
            p.setProperty("port",     savedPort);
            p.setProperty("user",     savedUser);
            p.setProperty("password", savedPassword != null ? savedPassword : "");
            p.store(out, "University Portal DB Config");
        } catch (Exception ignored) {}
    }
}
