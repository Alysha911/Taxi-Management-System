package taxi_booking;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillPage extends JFrame {

    private String username;
    private double intracityTotal = 0.0;
    private double intercityTotal = 0.0;
    private DefaultTableModel tableModel;

    class Booking {
        String type;
        String source;
        String destination;
        double price;

        Booking(String type, String source, String destination, double price) {
            this.type = type;
            this.source = source;
            this.destination = destination;
            this.price = price;
        }
    }

    public BillPage(String username) {
        this.username = username;

        setTitle("My Bill");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        List<Booking> bookings = fetchBookings();

        // ===== Main Panel with Strong Yellow → Black Gradient Background =====
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                // Gradient from warm yellow to deep black
                Color startColor = new Color(255, 204, 51); // warm yellow
                Color endColor = new Color(0, 0, 0);        // black
                GradientPaint gp = new GradientPaint(0, 0, startColor, 0, getHeight(), endColor);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel("Bill Summary for " + username, SwingConstants.CENTER);
        heading.setFont(new Font("Tahoma", Font.BOLD, 32));
        heading.setForeground(Color.BLACK);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(heading, BorderLayout.NORTH);

        // Table
        String[] columns = {"TYPE", "SOURCE", "DESTINATION", "PRICE (₹)"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel) {
            @Override
            public JTableHeader getTableHeader() {
                JTableHeader header = super.getTableHeader();
                header.setDefaultRenderer(new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(JTable table, Object value,
                                                                   boolean isSelected, boolean hasFocus,
                                                                   int row, int column) {
                        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                        label.setFont(label.getFont().deriveFont(Font.BOLD, 20f));
                        label.setHorizontalAlignment(SwingConstants.CENTER);
                        // Strong yellow background for header
                        label.setOpaque(true);
                        label.setBackground(new Color(255, 204, 51));
                        label.setForeground(Color.BLACK);
                        return label;
                    }
                });
                return header;
            }
        };

        table.setFont(new Font("Tahoma", Font.PLAIN, 20));
        table.setRowHeight(30);
        table.setForeground(Color.BLACK);
        table.setBackground(new Color(255, 255, 255, 80)); // semi-transparent white to make text readable

        // Center align all cells
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        for (Booking b : bookings) {
            tableModel.addRow(new Object[]{b.type, b.source, b.destination, String.format("%.2f", b.price)});
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Footer panel
        JPanel footerPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        JLabel intraLabel = new JLabel("Intracity Total: ₹" + String.format("%.2f", intracityTotal), SwingConstants.CENTER);
        intraLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
        intraLabel.setForeground(Color.BLACK);

        JLabel interLabel = new JLabel("Intercity Total: ₹" + String.format("%.2f", intercityTotal), SwingConstants.CENTER);
        interLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
        interLabel.setForeground(Color.BLACK);

        double total = intracityTotal + intercityTotal;
        JLabel totalLabel = new JLabel("Grand Total: ₹" + String.format("%.2f", total), SwingConstants.CENTER);
        totalLabel.setFont(new Font("Tahoma", Font.BOLD, 28));
        totalLabel.setForeground(Color.BLACK);

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(new Font("Tahoma", Font.BOLD, 20));
        closeBtn.setBackground(Color.DARK_GRAY);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.addActionListener(e -> dispose());

        footerPanel.add(intraLabel);
        footerPanel.add(interLabel);
        footerPanel.add(totalLabel);
        footerPanel.add(closeBtn);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        setVisible(true);
    }

    private List<Booking> fetchBookings() {
        List<Booking> bookings = new ArrayList<>();
        try {
            ConnectionClass obj = new ConnectionClass();
            String sql = "SELECT * FROM user_bookings WHERE username=?";
            PreparedStatement pst = obj.con.prepareStatement(sql);
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String type = rs.getString("booking_type");
                String source = rs.getString("source");
                String dest = rs.getString("destination");
                double price = rs.getDouble("price");
                bookings.add(new Booking(type, source, dest, price));

                if ("Intracity".equalsIgnoreCase(type)) intracityTotal += price;
                else if ("Intercity".equalsIgnoreCase(type)) intercityTotal += price;
            }

            rs.close();
            pst.close();
            obj.con.close();

            if (bookings.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No bookings found for user: " + username);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching bookings: " + ex.getMessage());
        }

        return bookings;
    }

    public static void main(String[] args) {
        new BillPage("Suhail_296");
    }
}
