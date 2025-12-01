package TDHashProject;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.io.*;

public class Display extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JButton btnDisplay, btnBack;
    private static final long serialVersionUID = 1L;

    // Always loads the current contents of input_data.csv
    public List<UserNode> getCurrentData() {
        List<UserNode> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("input_data.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] arr = line.trim().split(",");
                if (arr.length == 3)
                    list.add(new UserNode(arr[0].trim(), arr[1].trim(), arr[2].trim()));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
        return list;
    }

    private static class GradientPanel extends JPanel {
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            int w = getWidth(), h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, new Color(236, 187, 237), w, h, new Color(197, 225, 165));
            g2.setPaint(gp);
            g2.fillRect(0, 0, w, h);
        }
    }

    public Display() {
        super("Display Telephone Database Records");
        GradientPanel panel = new GradientPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("The Database Records");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setBounds(470, 25, 400, 44);
        title.setForeground(new Color(77, 56, 174));
        panel.add(title);

        String[] columns = { "Name", "Address", "Number" };
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Verdana", Font.BOLD, 18));
        header.setForeground(new Color(37, 30, 120));
        header.setBackground(Color.WHITE);
        table.setFont(new Font("Verdana", Font.PLAIN, 17));
        table.setRowHeight(32);
        table.setGridColor(new Color(140, 140, 210));
        table.setSelectionBackground(new Color(196, 234, 255));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(110, 80, 1200, 380);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 46, 148), 3, true));
        panel.add(scrollPane);

        btnDisplay = new JButton("Refresh/Display");
        btnDisplay.setBackground(Color.WHITE);
        btnDisplay.setForeground(Color.BLACK);
        btnDisplay.setFont(new Font("Verdana", Font.BOLD, 18));
        btnDisplay.setOpaque(true);
        btnDisplay.setBorder(BorderFactory.createLineBorder(new Color(76, 175, 80), 2, true));
        btnDisplay.setFocusPainted(false);
        btnDisplay.setEnabled(true);
        btnDisplay.setBounds(500, 480, 200, 48);
        btnDisplay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(btnDisplay);

        btnBack = new JButton("Go Back");
        btnBack.setBackground(Color.WHITE);
        btnBack.setForeground(Color.BLACK);
        btnBack.setFont(new Font("Verdana", Font.BOLD, 18));
        btnBack.setOpaque(true);
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(63, 81, 181), 2, true));
        btnBack.setFocusPainted(false);
        btnBack.setEnabled(true);
        btnBack.setBounds(770, 480, 200, 48);
        btnBack.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(btnBack);

        btnDisplay.addActionListener(e -> loadTable());
        btnBack.addActionListener(e -> {
            this.dispose();
            new homepage().setVisible(true);
        });

        setContentPane(panel);
        setSize(1450, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);

        // Initial table load
        loadTable();
    }

    public void loadTable() {
        model.setRowCount(0); // Clear table
        List<UserNode> dataList = getCurrentData();
        for (UserNode node : dataList)
            model.addRow(new Object[] { node.getName(), node.getAddress(), node.getNumber() });
    }
}
