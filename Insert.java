package TDHashProject;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Insert extends JFrame {

    private JTextField nameField, addressField, phoneField;
    private JButton btnBack, btnAdd;

    public Insert() {
        super("Add Entry in Telephone Directory");
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                int w = getWidth(), h = getHeight();
                GradientPaint gp = new GradientPaint(w, 0, new Color(255, 203, 164), 0, h, new Color(164, 210, 255));
                g2.setPaint(gp);
                g2.fillRect(0, 0, w, h);
            }
        };
        panel.setLayout(null);

        JLabel title = new JLabel("Add Telephone Entry");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(63, 81, 181));
        title.setBounds(390, 35, 340, 40);
        panel.add(title);

        JLabel instructions = new JLabel("Fill all fields and click Add Details.");
        instructions.setFont(new Font("Verdana", Font.PLAIN, 16));
        instructions.setForeground(new Color(40, 40, 40));
        instructions.setBounds(400, 70, 380, 22);
        panel.add(instructions);

        Font labelFont = new Font("Verdana", Font.BOLD, 18);

        JLabel nameLabel = new JLabel("Enter the Name:");
        nameLabel.setFont(labelFont);
        nameLabel.setBounds(250, 130, 200, 35);
        nameLabel.setForeground(Color.BLACK);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(labelFont);
        nameField.setForeground(Color.BLACK);
        nameField.setBounds(480, 130, 320, 35);
        nameField.setBorder(BorderFactory.createLineBorder(new Color(63, 81, 181), 2, true));
        panel.add(nameField);

        JLabel addressLabel = new JLabel("Enter Address:");
        addressLabel.setFont(labelFont);
        addressLabel.setForeground(Color.BLACK);
        addressLabel.setBounds(250, 195, 200, 35);
        panel.add(addressLabel);

        addressField = new JTextField();
        addressField.setFont(labelFont);
        addressField.setForeground(Color.BLACK);
        addressField.setBounds(480, 195, 320, 35);
        addressField.setBorder(BorderFactory.createLineBorder(new Color(45, 170, 219), 2, true));
        panel.add(addressField);

        JLabel phoneLabel = new JLabel("Enter Phone Number:");
        phoneLabel.setFont(labelFont);
        phoneLabel.setForeground(Color.BLACK);
        phoneLabel.setBounds(250, 260, 230, 35);
        panel.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setFont(labelFont);
        phoneField.setForeground(Color.BLACK);
        phoneField.setBounds(480, 260, 320, 35);
        phoneField.setBorder(BorderFactory.createLineBorder(new Color(90, 184, 90), 2, true));
        panel.add(phoneField);

        btnBack = new JButton("Go Back to Home");
        btnBack.setBackground(Color.WHITE);
        btnBack.setForeground(Color.BLACK);
        btnBack.setFont(new Font("Verdana", Font.BOLD, 18));
        btnBack.setOpaque(true);
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(46, 125, 50), 2, true));
        btnBack.setFocusPainted(false);
        btnBack.setEnabled(true);
        btnBack.setBounds(280, 350, 210, 45);
        panel.add(btnBack);

        btnAdd = new JButton("Add Details");
        btnAdd.setBackground(Color.WHITE);
        btnAdd.setForeground(Color.BLACK);
        btnAdd.setFont(new Font("Verdana", Font.BOLD, 18));
        btnAdd.setOpaque(true);
        btnAdd.setBorder(BorderFactory.createLineBorder(new Color(33, 53, 174), 2, true));
        btnAdd.setFocusPainted(false);
        btnAdd.setEnabled(true);
        btnAdd.setBounds(540, 350, 210, 45);
        panel.add(btnAdd);

        btnBack.addActionListener(e -> {
            this.dispose();
            new homepage().setVisible(true);
        });

        btnAdd.addActionListener(e -> {
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String phone = phoneField.getText().trim();
            if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("input_data.csv", true))) {
                bw.write(name + "," + address + "," + phone);
                bw.newLine();
                JOptionPane.showMessageDialog(this, "Details Added Successfully!");
                nameField.setText("");
                addressField.setText("");
                phoneField.setText("");
                nameField.requestFocus();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage());
            }
        });

        JLabel tip = new JLabel("Tip: All fields are required. Phone number should be digits only.");
        tip.setFont(new Font("Tahoma", Font.ITALIC, 14));
        tip.setForeground(new Color(110, 110, 110));
        tip.setBounds(360, 410, 420, 24);
        panel.add(tip);

        setContentPane(panel);
        setSize(1050, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}
