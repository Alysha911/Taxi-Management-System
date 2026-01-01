package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminHomePage extends JFrame implements ActionListener {

    JMenuBar menuBar;
    JMenu menuBookings, menuLogout;
    JMenuItem addIntracity, addIntercity, logout;
    JPanel mainPanel;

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
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public AdminHomePage() {
        setTitle("Admin Dashboard - Cab Bookings");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Menu Bar ---
        menuBar = new JMenuBar();

        menuBookings = new JMenu("Manage Bookings");
        addIntracity = new JMenuItem("Add Intracity Booking");
        addIntracity.addActionListener(this);
        addIntercity = new JMenuItem("Add Intercity Booking");
        addIntercity.addActionListener(this);

        menuBookings.add(addIntracity);
        menuBookings.add(addIntercity);

        menuLogout = new JMenu("Account");
        logout = new JMenuItem("Logout");
        logout.addActionListener(this);
        menuLogout.add(logout);

        menuBar.add(menuBookings);
        menuBar.add(menuLogout);
        setJMenuBar(menuBar);

        // --- Main Panel with Background ---
        BackgroundPanel bgPanel = new BackgroundPanel("taxi_booking/Icons/adminAdd.jpg"); // your bg image
        bgPanel.setLayout(new BorderLayout());
        setContentPane(bgPanel);

        mainPanel = new JPanel();
        mainPanel.setOpaque(false); // make panel transparent to show background
        mainPanel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Welcome, Admin! Manage Cab Bookings Here.", JLabel.CENTER);
        label.setFont(new Font("Tahoma", Font.BOLD, 20));
        label.setForeground(Color.darkGray); // text visible on background
        label.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0)); // optional padding from top

        // Add label to top of bgPanel
        bgPanel.add(label, BorderLayout.NORTH);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addIntracity) {
            new AddIntracityBooking();  // Existing intracity booking page
        } else if (e.getSource() == addIntercity) {
            new AddIntercityCab(); // Intercity booking page
        } else if (e.getSource() == logout) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                this.dispose();
                new Login();
            }
        }
    }

    public static void main(String[] args) {
        new AdminHomePage();
    }
}
