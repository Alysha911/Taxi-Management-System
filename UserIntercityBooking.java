package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserIntercityBooking extends JFrame implements ActionListener {

    private JTextField tfSource, tfDestination;
    private JLabel lblDriver, lblCarType, lblPrice;
    private JButton btnSearch, btnBook;

    private String driverName, carType;
    private double price;

    private String loggedInUser; // Store logged-in username

    public UserIntercityBooking(String username) {
        this.loggedInUser = username;
        initComponents();
    }

    private void initComponents() {
        setTitle("Book Intercity Cab");
        setSize(520, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(144, 238, 144);
                Color color2 = new Color(169, 169, 169);
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        JLabel lblTitle = new JLabel("Book Intercity Cab", JLabel.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblTitle.setForeground(new Color(0, 51, 51));
        lblTitle.setBounds(100, 20, 300, 40);
        bgPanel.add(lblTitle);

        // Source
        JLabel lblSource = new JLabel("Source:");
        lblSource.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblSource.setBounds(50, 80, 120, 30);
        bgPanel.add(lblSource);

        tfSource = new JTextField();
        tfSource.setFont(new Font("Tahoma", Font.PLAIN, 16));
        tfSource.setBounds(180, 80, 250, 30);
        bgPanel.add(tfSource);

        // Destination
        JLabel lblDest = new JLabel("Destination:");
        lblDest.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblDest.setBounds(50, 130, 120, 30);
        bgPanel.add(lblDest);

        tfDestination = new JTextField();
        tfDestination.setFont(new Font("Tahoma", Font.PLAIN, 16));
        tfDestination.setBounds(180, 130, 250, 30);
        bgPanel.add(tfDestination);

        // Search button
        btnSearch = new JButton("Search Cab");
        btnSearch.setBounds(180, 180, 150, 35);
        btnSearch.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnSearch.setBackground(Color.BLACK);
        btnSearch.setForeground(Color.WHITE);
        btnSearch.addActionListener(this);
        bgPanel.add(btnSearch);

        // Labels to display results
        lblDriver = new JLabel("Driver: ");
        lblDriver.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblDriver.setBounds(50, 230, 400, 30);
        bgPanel.add(lblDriver);

        lblCarType = new JLabel("Car Type: ");
        lblCarType.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblCarType.setBounds(50, 270, 400, 30);
        bgPanel.add(lblCarType);

        lblPrice = new JLabel("Price: ");
        lblPrice.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblPrice.setBounds(50, 310, 400, 30);
        bgPanel.add(lblPrice);

        // Book button
        btnBook = new JButton("Book Now");
        btnBook.setBounds(180, 360, 150, 35);
        btnBook.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnBook.setBackground(Color.BLACK);
        btnBook.setForeground(Color.WHITE);
        btnBook.setEnabled(false);
        btnBook.addActionListener(this);
        bgPanel.add(btnBook);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            searchCab();
        } else if (e.getSource() == btnBook) {
            bookCab();
        }
    }

    private void searchCab() {
        String source = tfSource.getText().trim();
        String dest = tfDestination.getText().trim();

        if (source.isEmpty() || dest.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both source and destination.");
            return;
        }

        try {
            ConnectionClass obj = new ConnectionClass();
            String sql = "SELECT * FROM intercity_cabs WHERE source=? AND destination=? LIMIT 1";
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
                JOptionPane.showMessageDialog(this, "No intercity cab found for this route.");
                lblDriver.setText("Driver: ");
                lblCarType.setText("Car Type: ");
                lblPrice.setText("Price: ");
                btnBook.setEnabled(false);
            }

            rs.close();
            pst.close();
            obj.con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void bookCab() {
        if (driverName == null) {
            JOptionPane.showMessageDialog(this, "Please search and select a cab first.");
            return;
        }

        try {
            ConnectionClass obj = new ConnectionClass();
            String sql = "INSERT INTO user_bookings (username, booking_type, source, destination, driver_name, car_type, price) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = obj.con.prepareStatement(sql);
            pst.setString(1, loggedInUser); // Use logged-in username
            pst.setString(2, "Intercity");
            pst.setString(3, tfSource.getText().trim());
            pst.setString(4, tfDestination.getText().trim());
            pst.setString(5, driverName);
            pst.setString(6, carType);
            pst.setDouble(7, price);

            int inserted = pst.executeUpdate();
            if (inserted > 0) {
                JOptionPane.showMessageDialog(this,
                        "Intercity cab booked successfully!\nDriver: " + driverName +
                                "\nCar: " + carType + "\nPrice: ₹" + price);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to book cab! Please try again.");
            }

            pst.close();
            obj.con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error while booking: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new UserIntercityBooking("Ali"); // For testing
    }
}
