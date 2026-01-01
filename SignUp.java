package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignUp extends JFrame implements ActionListener {

    // Components
    JLabel l1, l2, l3, l4, titleLabel;
    JTextField t1, t2, t4;
    JPasswordField p1;
    JButton b1, b2;

    public SignUp() {
        setTitle("Create New Account");
        setSize(550, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ----- Gradient background panel (Yellow to Black) -----
        JPanel bgPanel = new JPanel() {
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
        };
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        // ----- Title -----
        titleLabel = new JLabel("Create New Account", JLabel.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(120, 10, 300, 30);
        bgPanel.add(titleLabel);

        // ----- Labels -----
        l1 = new JLabel("Username:");
        l1.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l1.setForeground(Color.BLACK);
        l1.setBounds(40, 50, 100, 30);
        bgPanel.add(l1);

        l2 = new JLabel("Name:");
        l2.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l2.setForeground(Color.BLACK);
        l2.setBounds(40, 90, 100, 30);
        bgPanel.add(l2);

        l3 = new JLabel("Password:");
        l3.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l3.setForeground(Color.BLACK);
        l3.setBounds(40, 130, 100, 30);
        bgPanel.add(l3);

        l4 = new JLabel("Phone Number:");
        l4.setFont(new Font("Tahoma", Font.PLAIN, 16));
        l4.setForeground(Color.BLACK);
        l4.setBounds(40, 170, 120, 30);
        bgPanel.add(l4);

        // ----- Text Fields -----
        t1 = new JTextField();
        t1.setFont(new Font("Tahoma", Font.PLAIN, 16));
        t1.setBounds(170, 50, 150, 30);
        bgPanel.add(t1);

        t2 = new JTextField();
        t2.setFont(new Font("Tahoma", Font.PLAIN, 16));
        t2.setBounds(170, 90, 150, 30);
        bgPanel.add(t2);

        p1 = new JPasswordField();
        p1.setFont(new Font("Tahoma", Font.PLAIN, 16));
        p1.setBounds(170, 130, 150, 30);
        bgPanel.add(p1);

        t4 = new JTextField();
        t4.setFont(new Font("Tahoma", Font.PLAIN, 16));
        t4.setBounds(170, 170, 150, 30);
        bgPanel.add(t4);

        // ----- Buttons -----
        b1 = new JButton("Sign Up");
        b1.setFont(new Font("Tahoma", Font.BOLD, 16));
        b1.setBounds(40, 240, 130, 35);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.YELLOW);
        b1.addActionListener(this);
        bgPanel.add(b1);

        b2 = new JButton("Back");
        b2.setFont(new Font("Tahoma", Font.BOLD, 16));
        b2.setBounds(180, 240, 130, 35);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.YELLOW);
        b2.addActionListener(this);
        bgPanel.add(b2);

        // ----- Profile Image on Right Side -----
        try {
            ImageIcon originalIcon = new ImageIcon(ClassLoader.getSystemResource("taxi_booking/Icons/ProfileImg.png"));
            if (originalIcon != null) {
                Image scaledImage = originalIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                ImageIcon profileIcon = new ImageIcon(scaledImage);
                JLabel profileLabel = new JLabel(profileIcon);
                profileLabel.setBounds(350, 70, 150, 150);
                bgPanel.add(profileLabel);
            } else {
                System.out.println("Profile image not found!");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            String username = t1.getText().trim();
            String name = t2.getText().trim();
            String password = new String(p1.getPassword()).trim();
            String phone = t4.getText().trim();

            if (username.isEmpty() || name.isEmpty() || password.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all details!");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();
                String sql = "INSERT INTO signup(username, name, password, phone) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = obj.con.prepareStatement(sql);
                pst.setString(1, username);
                pst.setString(2, name);
                pst.setString(3, password);
                pst.setString(4, phone);

                int result = pst.executeUpdate();
                if (result == 1) {
                    JOptionPane.showMessageDialog(this, "Account Created Successfully!");
                    this.setVisible(false);
                    new Login();
                } else {
                    JOptionPane.showMessageDialog(this, "Error creating account.");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }

        } else if (e.getSource() == b2) {
            this.setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new SignUp();
    }
}
