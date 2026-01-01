package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserBookCab extends JFrame implements ActionListener {

    JTextField tfSource, tfDestination;
    JLabel lblDriver, lblCarType, lblPrice;
    JButton btnSearch, btnBook;
    String username; // Logged-in username

    String driverName, carType;
    double price;

    // Custom gradient panel
    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            Color color1 = new Color(144, 238, 144); // Light green
            Color color2 = new Color(169, 169, 169); // Gray
            int w = getWidth();
            int h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
        }
    }

    public UserBookCab(String username) {
        this.username = username;

        setTitle("Book Intracity Cab");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GradientPanel bgPanel = new GradientPanel();
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        // Title
        JLabel lblTitle = new JLabel("Book Intracity Cab", JLabel.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTitle.setForeground(new Color(0, 51, 51));
        lblTitle.setBounds(50, 20, 400, 35);
        bgPanel.add(lblTitle);

        // Source
        JLabel lblSource = new JLabel("Source:", JLabel.RIGHT);
        lblSource.setBounds(50, 80, 100, 25);
        lblSource.setFont(new Font("Tahoma", Font.BOLD, 14));
        bgPanel.add(lblSource);
        tfSource = new JTextField();
        tfSource.setBounds(160, 80, 250, 25);
        tfSource.setFont(new Font("Tahoma", Font.PLAIN, 14));
        bgPanel.add(tfSource);

        // Destination
        JLabel lblDest = new JLabel("Destination:", JLabel.RIGHT);
        lblDest.setBounds(50, 120, 100, 25);
        lblDest.setFont(new Font("Tahoma", Font.BOLD, 14));
        bgPanel.add(lblDest);
        tfDestination = new JTextField();
        tfDestination.setBounds(160, 120, 250, 25);
        tfDestination.setFont(new Font("Tahoma", Font.PLAIN, 14));
        bgPanel.add(tfDestination);

        // Search Button
        btnSearch = new JButton("Search Cab");
        btnSearch.setBounds(170, 160, 150, 35);
        btnSearch.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnSearch.setBackground(new Color(0, 102, 51));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(this);
        bgPanel.add(btnSearch);

        // Labels for driver, car, price
        lblDriver = new JLabel("Driver: ");
        lblDriver.setBounds(50, 210, 400, 25);
        lblDriver.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblDriver.setForeground(new Color(0, 51, 51));
        bgPanel.add(lblDriver);

        lblCarType = new JLabel("Car Type: ");
        lblCarType.setBounds(50, 240, 400, 25);
        lblCarType.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblCarType.setForeground(new Color(0, 51, 51));
        bgPanel.add(lblCarType);

        lblPrice = new JLabel("Price: ");
        lblPrice.setBounds(50, 270, 400, 25);
        lblPrice.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblPrice.setForeground(new Color(0, 51, 51));
        bgPanel.add(lblPrice);

        // Book Button
        btnBook = new JButton("Book Now");
        btnBook.setBounds(170, 310, 150, 35);
        btnBook.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnBook.setBackground(new Color(0, 102, 51));
        btnBook.setForeground(Color.WHITE);
        btnBook.setFocusPainted(false);
        btnBook.setEnabled(false);
        btnBook.addActionListener(this);
        bgPanel.add(btnBook);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            String source = tfSource.getText().trim();
            String dest = tfDestination.getText().trim();

            if (source.isEmpty() || dest.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both source and destination!");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();
                String sql = "SELECT * FROM intracity_cabs WHERE source=? AND destination=?";
                PreparedStatement pst = obj.con.prepareStatement(sql);
                pst.setString(1, source);
                pst.setString(2, dest);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    driverName = rs.getString("driver_name");
                    carType = rs.getString("car_type");
                    price = rs.getDouble("price");

                    lblDriver.setText("Driver: " + driverName);
                    lblCarType.setText("Car Type: " + carType);
                    lblPrice.setText("Price: ₹" + price);
                    btnBook.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(this, "No cab found for this route.");
                    btnBook.setEnabled(false);
                }

                obj.con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        } else if (e.getSource() == btnBook) {
            try {
                ConnectionClass obj = new ConnectionClass();
                String sql = "INSERT INTO user_bookings (username, booking_type, source, destination, driver_name, car_type, price) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = obj.con.prepareStatement(sql);
                pst.setString(1, username);
                pst.setString(2, "Intracity");
                pst.setString(3, tfSource.getText().trim());
                pst.setString(4, tfDestination.getText().trim());
                pst.setString(5, driverName);
                pst.setString(6, carType);
                pst.setDouble(7, price);

                int inserted = pst.executeUpdate();
                if (inserted > 0) {
                    JOptionPane.showMessageDialog(this, "Cab booked successfully!\nDriver: " + driverName + "\nCar: " + carType + "\nPrice: ₹" + price);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to book cab.");
                }

                pst.close();
                obj.con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new UserBookCab("ali");
    }
}
