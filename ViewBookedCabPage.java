package taxi_booking;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewBookedCabPage extends JFrame {

    private String username; // Logged-in user
    private JTable bookingTable;

    // Custom yellowish-black gradient panel
    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            Color color1 = new Color(255, 255, 102, 180); // Yellowish semi-transparent
            Color color2 = new Color(0, 0, 0, 180);       // Black semi-transparent
            int w = getWidth();
            int h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
        }
    }

    public ViewBookedCabPage(String username) {
        this.username = username;

        setTitle("My Booked Cabs");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GradientPanel bgPanel = new GradientPanel();
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        JLabel lblTitle = new JLabel("Booked Cabs", JLabel.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitle.setForeground(Color.BLACK);
        lblTitle.setBounds(20, 10, 700, 40);
        bgPanel.add(lblTitle);

        bookingTable = new JTable();
        bookingTable.setFont(new Font("Tahoma", Font.PLAIN, 18));
        bookingTable.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(bookingTable);
        scrollPane.setBounds(20, 60, 700, 330);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        bgPanel.add(scrollPane);

        fetchBookings(); // Load bookings for logged-in user

        setVisible(true);
    }

    private void fetchBookings() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("BOOKING TYPE");
        model.addColumn("SOURCE");
        model.addColumn("DESTINATION");
        model.addColumn("DRIVER");
        model.addColumn("CAR TYPE");
        model.addColumn("PRICE");

        try {
            ConnectionClass obj = new ConnectionClass();
            String sql = "SELECT booking_type, source, destination, driver_name, car_type, price FROM user_bookings WHERE username=?";
            PreparedStatement pst = obj.con.prepareStatement(sql);
            pst.setString(1, username);

            ResultSet rs = pst.executeQuery();
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                model.addRow(new Object[]{
                        rs.getString("booking_type"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("driver_name"),
                        rs.getString("car_type"),
                        "₹" + rs.getDouble("price")
                });
            }

            if (!hasData) {
                JOptionPane.showMessageDialog(this, "No bookings found for user: " + username);
            }

            bookingTable.setModel(model);

            rs.close();
            pst.close();
            obj.con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching bookings: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new ViewBookedCabPage("xyz"); // Example username
    }
}
