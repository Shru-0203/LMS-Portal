package student.portal.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable {
    
    Thread t;
    
    Splash() {
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create gradient panel
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(41, 128, 185);
                Color color2 = new Color(109, 213, 250);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        panel.setLayout(null);
        setContentPane(panel);
        
        // Title
        JLabel heading = new JLabel("UNIVERSITY PORTAL", JLabel.CENTER);
        heading.setBounds(0, 150, 800, 60);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 50));
        heading.setForeground(Color.WHITE);
        panel.add(heading);
        
        // Subtitle
        JLabel subheading = new JLabel("Your Academic Journey Starts Here", JLabel.CENTER);
        subheading.setBounds(0, 220, 800, 30);
        subheading.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        subheading.setForeground(Color.WHITE);
        panel.add(subheading);
        
        // Loading label
        JLabel loading = new JLabel("Loading...", JLabel.CENTER);
        loading.setBounds(0, 400, 800, 30);
        loading.setFont(new Font("Segoe UI", Font.ITALIC, 18));
        loading.setForeground(Color.WHITE);
        panel.add(loading);
        
        setSize(800, 600);
        setLocation(300, 100);
        setUndecorated(true);
        setVisible(true);
        
        t = new Thread(this);
        t.start();
    }
    
    public void run() {
        try {
            Thread.sleep(3000);
            setVisible(false);
            new LoginSelector();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        new Splash();
    }
}
