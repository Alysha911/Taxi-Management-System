package taxi_booking;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;

public class ViewCustomerPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    // Custom panel for background
    class BackgroundPanel extends JPanel {
        Image bgImage;

        public BackgroundPanel(String path) {
            try {
                bgImage = new ImageIcon(ClassLoader.getSystemResource(path)).getImage();
            } catch (Exception e) {
                System.out.println("Background image not found!");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (bgImage != null) {
                int panelWidth = getWidth();
                int panelHeight = getHeight();
                g.drawImage(bgImage, 0, 0, panelWidth, panelHeight, this);
            }
        }
    }

    public ViewCustomerPage() {
        setTitle("View Customer Details");
        setSize(980, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ----- Step 1: Background Panel -----
        BackgroundPanel bgPanel = new BackgroundPanel("taxi_booking/Icons/details.jpg"); // your background image
        bgPanel.setLayout(new BorderLayout()); // Use BorderLayout for proper table placement
        setContentPane(bgPanel);

        // ----- Step 2: Table -----
        model = new DefaultTableModel();
        table = new JTable(model);

        // Set table styles
        table.setRowHeight(30);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));
        table.setForeground(Color.BLACK);
        table.setBackground(new Color(255, 255, 255, 200)); // semi-transparent white
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Tahoma", Font.BOLD, 16));
        header.setBackground(new Color(0, 128, 128, 200)); // semi-transparent teal
        header.setForeground(Color.WHITE);

        // Columns
        String[] columns = {"Username", "Name", "Age", "DOB", "Address", "Phone", "Email", "Country", "Gender", "Aadhaar"};
        for (String col : columns) {
            model.addColumn(col);
        }

        loadCustomerData(); // Load data from DB

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setOpaque(false); // make scroll pane transparent
        scrollPane.setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        bgPanel.add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    public void loadCustomerData() {
        try {
            ConnectionClass cc = new ConnectionClass(); // Connect to DB

            // Clear existing rows before loading
            model.setRowCount(0);

            String sql = "SELECT * FROM customers";
            ResultSet rs = cc.stmt.executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("username"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("dob"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("country"),
                        rs.getString("gender"),
                        rs.getString("aadhaar")
                });
            }

            cc.con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading customer data: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ViewCustomerPage();
    }
}
