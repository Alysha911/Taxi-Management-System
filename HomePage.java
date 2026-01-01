package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame implements ActionListener {

    private String username; // Logged-in user
    JMenuBar menuBar;
    JMenu customerMenu, manageMenu;
    JMenuItem addCustomer, viewCustomer, updateCustomer, bookIntracity, bookIntercity, viewBooking, bill, logout;

    // Custom panel for background with aspect ratio preserved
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

                int imgWidth = bgImage.getWidth(this);
                int imgHeight = bgImage.getHeight(this);

                // Calculate scale while preserving aspect ratio
                double widthRatio = (double) panelWidth / imgWidth;
                double heightRatio = (double) panelHeight / imgHeight;
                double scale = Math.max(widthRatio, heightRatio);

                int newImgWidth = (int) (imgWidth * scale);
                int newImgHeight = (int) (imgHeight * scale);

                // Center the image
                int x = (panelWidth - newImgWidth) / 2;
                int y = (panelHeight - newImgHeight) / 2;

                g.drawImage(bgImage, x, y, newImgWidth, newImgHeight, this);
            }
        }
    }

    public HomePage(String username) {
        this.username = username; // Save logged-in user

        setTitle("Cab Booking Home Page");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ----- Background Panel -----
        BackgroundPanel bgPanel = new BackgroundPanel("taxi_booking/Icons/taxi.jpg");
        bgPanel.setLayout(null); // For menus and buttons
        setContentPane(bgPanel);

        // ----- Menu Bar -----
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        customerMenu = new JMenu("Customer Profile");
        menuBar.add(customerMenu);

        addCustomer = new JMenuItem("Add Customer Profile");
        viewCustomer = new JMenuItem("View Customer Profile");
        updateCustomer = new JMenuItem("Update Customer Profile");

        customerMenu.add(addCustomer);
        customerMenu.add(viewCustomer);
        customerMenu.add(updateCustomer);

        manageMenu = new JMenu("Book Cabs");
        menuBar.add(manageMenu);

        bookIntracity = new JMenuItem("Book Intracity Cab");
        bookIntercity = new JMenuItem("Book Intercity Cab");
        viewBooking = new JMenuItem("View Booked Cab");
        bill = new JMenuItem("Bill");

        logout = new JMenuItem("Logout");

        manageMenu.add(bookIntracity);
        manageMenu.add(bookIntercity);
        manageMenu.add(viewBooking);
        manageMenu.add(bill);

        menuBar.add(logout);

        JMenuItem[] items = {addCustomer, viewCustomer, updateCustomer, bookIntracity, bookIntercity, viewBooking, bill, logout};
        for (JMenuItem item : items) {
            item.addActionListener(this);
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addCustomer) new AddCustomerPage();
        else if (e.getSource() == viewCustomer) new ViewCustomerPage();
        else if (e.getSource() == updateCustomer) new UpdateCustomerPage();
        else if (e.getSource() == bookIntracity) {
            // Pass logged-in username automatically
            new UserBookCab(username);
        }
        else if (e.getSource() == bookIntercity) {
            // Pass logged-in username automatically
            new UserIntercityBooking(username);
        }
        else if (e.getSource() == viewBooking) {
            new ViewBookedCabPage(username); // Optionally pass username if needed
        }
        else if (e.getSource() == bill) 
        new BillPage(username);
        else if (e.getSource() == logout) {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) this.dispose();
        }
    }

    public static void main(String[] args) {
        new HomePage("Ali"); // Example username for testing
    }
}
