package TDHashProject;

import javax.swing.*;
import java.awt.*;

public class Delete extends JFrame {

    private JTextField nameField;
    private JButton btnDelete, btnBack;

    public Delete() {
        super("Deletion of an entry from Telephone Book");
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                int w = getWidth(), h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 205, 210), w, h, new Color(197, 225, 165));
                g2.setPaint(gp);
                g2.fillRect(0, 0, w, h);
            }
        };
        panel.setLayout(null);

        JLabel title = new JLabel("Enter required Name");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(195, 74, 60));
        title.setBounds(60, 40, 390, 40);
        panel.add(title);

        JLabel nameLabel = new JLabel("Enter the Name:");
        nameLabel.setFont(new Font("Verdana", Font.BOLD, 20));
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setBounds(65, 130, 210, 34);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font("Verdana", Font.PLAIN, 19));
        nameField.setForeground(Color.BLACK);
        nameField.setBounds(260, 130, 330, 34);
        nameField.setBorder(BorderFactory.createLineBorder(new Color(195, 74, 60), 2, true));
        panel.add(nameField);

        btnDelete = new JButton("Delete Record");
        btnDelete.setBackground(Color.WHITE);
        btnDelete.setForeground(Color.BLACK);
        btnDelete.setFont(new Font("Verdana", Font.BOLD, 18));
        btnDelete.setOpaque(true);
        btnDelete.setBorder(BorderFactory.createLineBorder(new Color(195, 74, 60), 2, true));
        btnDelete.setFocusPainted(false);
        btnDelete.setEnabled(true);
        btnDelete.setBounds(130, 220, 210, 42);
        panel.add(btnDelete);

        btnBack = new JButton("Go Back to Home");
        btnBack.setBackground(Color.WHITE);
        btnBack.setForeground(Color.BLACK);
        btnBack.setFont(new Font("Verdana", Font.BOLD, 18));
        btnBack.setOpaque(true);
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(76, 175, 80), 2, true));
        btnBack.setFocusPainted(false);
        btnBack.setEnabled(true);
        btnBack.setBounds(380, 220, 210, 42);
        panel.add(btnBack);

        btnDelete.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "<html><b>Record deleted (if existed):</b> " + nameField.getText().trim() + "</html>");
            nameField.setText("");
        });

        btnBack.addActionListener(e -> {
            this.dispose();
            new homepage().setVisible(true);
        });

        JLabel tip = new JLabel("Tip: Enter the name exactly to delete the record.");
        tip.setFont(new Font("Tahoma", Font.ITALIC, 14));
        tip.setForeground(new Color(110, 110, 110));
        tip.setBounds(180, 290, 350, 22);
        panel.add(tip);

        setContentPane(panel);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}
