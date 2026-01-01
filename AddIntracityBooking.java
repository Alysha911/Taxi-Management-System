package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddIntracityBooking extends JFrame implements ActionListener {

    JTextField tfSource, tfDestination, tfDriver, tfCarType, tfPrice;
    JButton btnSave, btnCancel;

    // Custom panel with yellowish to black gradient
    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            Color color1 = new Color(255, 255, 102, 220); // Bright yellow
            Color color2 = new Color(0, 0, 0, 220);       // Black

            GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
        }
    }

    public AddIntracityBooking() {
        setTitle("Add Intracity Cab Details");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GradientPanel bgPanel = new GradientPanel();
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        Font labelFont = new Font("Tahoma", Font.BOLD, 16);
        Font fieldFont = new Font("Tahoma", Font.PLAIN, 16);
        Font buttonFont = new Font("Tahoma", Font.BOLD, 16);

        JLabel lblTitle = new JLabel("Add Intracity Cab Details", JLabel.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 20)); // Bigger title
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(50, 20, 400, 30);
        bgPanel.add(lblTitle);

        JLabel lblSource = new JLabel("Source:");
        lblSource.setForeground(Color.WHITE);
        lblSource.setFont(labelFont);
        lblSource.setBounds(50, 80, 120, 25);
        bgPanel.add(lblSource);
        tfSource = new JTextField();
        tfSource.setFont(fieldFont);
        tfSource.setBounds(200, 80, 200, 30);
        bgPanel.add(tfSource);

        JLabel lblDest = new JLabel("Destination:");
        lblDest.setForeground(Color.WHITE);
        lblDest.setFont(labelFont);
        lblDest.setBounds(50, 120, 120, 25);
        bgPanel.add(lblDest);
        tfDestination = new JTextField();
        tfDestination.setFont(fieldFont);
        tfDestination.setBounds(200, 120, 200, 30);
        bgPanel.add(tfDestination);

        JLabel lblDriver = new JLabel("Driver Name:");
        lblDriver.setForeground(Color.WHITE);
        lblDriver.setFont(labelFont);
        lblDriver.setBounds(50, 160, 120, 25);
        bgPanel.add(lblDriver);
        tfDriver = new JTextField();
        tfDriver.setFont(fieldFont);
        tfDriver.setBounds(200, 160, 200, 30);
        bgPanel.add(tfDriver);

        JLabel lblCar = new JLabel("Car Type:");
        lblCar.setForeground(Color.WHITE);
        lblCar.setFont(labelFont);
        lblCar.setBounds(50, 200, 120, 25);
        bgPanel.add(lblCar);
        tfCarType = new JTextField();
        tfCarType.setFont(fieldFont);
        tfCarType.setBounds(200, 200, 200, 30);
        bgPanel.add(tfCarType);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setForeground(Color.WHITE);
        lblPrice.setFont(labelFont);
        lblPrice.setBounds(50, 240, 120, 25);
        bgPanel.add(lblPrice);
        tfPrice = new JTextField();
        tfPrice.setFont(fieldFont);
        tfPrice.setBounds(200, 240, 200, 30);
        bgPanel.add(tfPrice);

        btnSave = new JButton("Save");
        btnSave.setFont(buttonFont);
        btnSave.setBounds(120, 300, 130, 35);
        btnSave.setBackground(Color.YELLOW.darker());
        btnSave.setForeground(Color.BLACK);
        btnSave.addActionListener(this);
        bgPanel.add(btnSave);

        btnCancel = new JButton("Cancel");
        btnCancel.setFont(buttonFont);
        btnCancel.setBounds(260, 300, 130, 35);
        btnCancel.setBackground(Color.YELLOW.darker());
        btnCancel.setForeground(Color.BLACK);
        btnCancel.addActionListener(this);
        bgPanel.add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSave) {
            String source = tfSource.getText().trim();
            String destination = tfDestination.getText().trim();
            String driver = tfDriver.getText().trim();
            String carType = tfCarType.getText().trim();
            String priceStr = tfPrice.getText().trim();

            if (source.isEmpty() || destination.isEmpty() || driver.isEmpty() || carType.isEmpty() || priceStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);
                ConnectionClass obj = new ConnectionClass();
                String sql = "INSERT INTO intracity_cabs (source, destination, driver_name, car_type, price) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = obj.con.prepareStatement(sql);
                pst.setString(1, source);
                pst.setString(2, destination);
                pst.setString(3, driver);
                pst.setString(4, carType);
                pst.setDouble(5, price);

                int inserted = pst.executeUpdate();
                if (inserted > 0) {
                    JOptionPane.showMessageDialog(this, "Intracity cab details added successfully!");
                    tfSource.setText("");
                    tfDestination.setText("");
                    tfDriver.setText("");
                    tfCarType.setText("");
                    tfPrice.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add details!");
                }

                pst.close();
                obj.con.close();

            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for price.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }

        } else if (e.getSource() == btnCancel) {
            this.dispose();
        }
    }

    public static void main(String[] args) {
        new AddIntracityBooking();
    }
}
