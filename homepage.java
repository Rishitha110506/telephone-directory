package TDHashProject;

import javax.swing.*;
import java.awt.*;

public class homepage extends JFrame {

    private JButton b0, b1, b2, b3, b4, b5;

    private static class GradientPanel extends JPanel {
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            int w = getWidth(), h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, new Color(255, 225, 200), w, h, new Color(180, 210, 255));
            g2.setPaint(gp);
            g2.fillRect(0, 0, w, h);
        }
    }

    public homepage() {
        super("Telephone Directory System");
        GradientPanel basePanel = new GradientPanel();
        basePanel.setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("TELEPHONE DIRECTORY SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setForeground(new Color(52, 39, 140));
        header.add(Box.createRigidArea(new Dimension(0, 20)));
        header.add(title);

        JLabel intro = new JLabel("<html>Manage personal and professional contacts—all in one place.</html>",
                SwingConstants.CENTER);
        intro.setFont(new Font("Segoe UI", Font.ITALIC, 19));
        intro.setAlignmentX(Component.CENTER_ALIGNMENT);
        intro.setForeground(new Color(60, 60, 80));
        header.add(Box.createRigidArea(new Dimension(0, 10)));
        header.add(intro);
        header.add(Box.createRigidArea(new Dimension(0, 10)));
        basePanel.add(header, BorderLayout.NORTH);

        // Center main icon and buttons
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        JLabel icon = new JLabel("\u260E", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 54));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(icon);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 32, 20));
        buttonPanel.setOpaque(false);

        Font btnFont = new Font("Verdana", Font.BOLD, 14);
        Dimension compactSize = new Dimension(130, 40);

        String[] labels = {
                "\u2795 Insert", // ➕ Insert
                "\uD83D\uDD0D Retrieve", // 🔍 Retrieve
                "\u274C Delete", // ❌ Delete
                "\uD83D\uDCCB Display", // 📋 Display
                "\u23F9 Exit", // ⏹ Exit
                "\u2139 About" // ℹ About
        };

        JButton[] btns = new JButton[6];
        Color[] borderColors = {
                new Color(92, 184, 92),
                new Color(33, 150, 243),
                new Color(234, 67, 53),
                new Color(255, 193, 7),
                Color.DARK_GRAY,
                new Color(131, 92, 242)
        };

        for (int i = 0; i < btns.length; ++i) {
            btns[i] = new JButton(labels[i]);
            btns[i].setFont(btnFont);
            btns[i].setPreferredSize(compactSize);
            btns[i].setForeground(Color.BLACK);
            btns[i].setBackground(Color.WHITE);
            btns[i].setOpaque(true);
            btns[i].setFocusPainted(false);
            btns[i].setBorder(BorderFactory.createLineBorder(borderColors[i], 3, true));
            btns[i].setContentAreaFilled(true);

            Color hoverColor = new Color(230, 230, 250);
            btns[i].addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    ((JButton) evt.getSource()).setBackground(hoverColor);
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    ((JButton) evt.getSource()).setBackground(Color.WHITE);
                }
            });

            buttonPanel.add(btns[i]);
        }

        b0 = btns[0];
        b1 = btns[1];
        b2 = btns[2];
        b3 = btns[3];
        b4 = btns[4];
        b5 = btns[5];

        centerPanel.add(buttonPanel);
        basePanel.add(centerPanel, BorderLayout.CENTER);

        // Feature area
        JPanel features = new JPanel();
        features.setOpaque(false);
        features.setLayout(new FlowLayout(FlowLayout.CENTER, 24, 10));
        features.add(makeFeature("Insert", "Quickly add a contact to your database", new Color(83, 200, 113)));
        features.add(makeFeature("Retrieve", "Search for a contact by name", new Color(68, 138, 255)));
        features.add(makeFeature("Delete", "Remove unwanted records", new Color(234, 67, 53)));
        features.add(makeFeature("Display", "View all contacts in a table", new Color(240, 180, 50)));
        basePanel.add(features, BorderLayout.SOUTH);

        // Footer
        JPanel footer = new JPanel();
        footer.setOpaque(false);
        JLabel credits = new JLabel("Developed & Designed by Rishitha, BTech CSE-AI | v2.0 | © 2025");
        credits.setFont(new Font("Tahoma", Font.ITALIC, 14));
        credits.setForeground(new Color(110, 110, 110));
        footer.add(credits);
        basePanel.add(footer, BorderLayout.PAGE_END);

        // Button actions
        b0.addActionListener(e -> {
            this.dispose();
            new Insert().setVisible(true);
        });
        b1.addActionListener(e -> {
            this.dispose();
            new retrieve().setVisible(true);
        });
        b2.addActionListener(e -> {
            this.dispose();
            new Delete().setVisible(true);
        });
        b3.addActionListener(e -> {
            this.dispose();
            new Display().setVisible(true);
        });
        b4.addActionListener(e -> System.exit(0));
        b5.addActionListener(e -> showAboutDialog());

        setContentPane(basePanel);
        setSize(1400, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private JPanel makeFeature(String title, String desc, Color primary) {
        JPanel feat = new JPanel();
        feat.setOpaque(false);
        feat.setLayout(new BoxLayout(feat, BoxLayout.Y_AXIS));
        JLabel icon = new JLabel("\u260E");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        icon.setForeground(primary);
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Verdana", Font.BOLD, 18));
        lbl.setForeground(primary);
        JLabel descLab = new JLabel("<html><center>" + desc + "</center></html>");
        descLab.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLab.setAlignmentX(Component.CENTER_ALIGNMENT);
        feat.add(icon);
        feat.add(lbl);
        feat.add(descLab);
        feat.setBorder(BorderFactory.createEmptyBorder(2, 22, 2, 22));
        return feat;
    }

    private void showAboutDialog() {
        String html = "<html><h2>Telephone Directory System</h2>" +
                "<b>Version:</b> 2.0<br>" +
                "<b>Developer:</b> Rishitha (BTech CSE-AI)<br>" +
                "<b>Description:</b> An interactive system for adding, retrieving, deleting and displaying phonebook entries.<br>"
                +
                "<b>Features:</b>" +
                "<ul>" +
                "<li>Modern gradient GUI</li>" +
                "<li>Reliable CSV file-based storage</li>" +
                "<li>Field validation and error handling</li>" +
                "<li>Keyboard and mouse friendly</li>" +
                "<li>All Java, no internet connection needed</li>" +
                "</ul>" +
                "<b>Technologies:</b> Java, Swing, File I/O<br>" +
                "<b>Academic use: Amrita Vishwa Vidyapeetham, CSE-AI<br>2025. All Rights Reserved.</b>" +
                "</html>";
        JOptionPane.showMessageDialog(this, html, "About", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace(); // Optional: helps with debugging
        }
        new homepage();
    }
}
