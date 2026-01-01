package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AddCustomerPage extends JFrame implements ActionListener {

    JTextField tfUsername, tfName, tfAge, tfDOB, tfAddress, tfPhone, tfEmail, tfCountry, tfGender, tfAadhaar;
    JButton btnSubmit, btnCancel;

    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            int w = getWidth(), h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, new Color(144, 238, 144), w, h, Color.BLACK);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
            g2d.dispose();
        }
    }

    class RoundedButton extends JButton {
        Color baseColor, hoverColor;
        public RoundedButton(String text, Color baseColor, Color hoverColor) {
            super(text);
            this.baseColor = baseColor;
            this.hoverColor = hoverColor;
            setForeground(Color.GREEN); // Text green
            setFocusPainted(false);
            setFont(new Font("Tahoma", Font.BOLD, 16));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(MouseEvent evt) { setBackground(hoverColor); repaint(); }
                public void mouseExited(MouseEvent evt) { setBackground(baseColor); repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(getBackground() != null ? getBackground() : baseColor);
            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            super.paintComponent(g);
            g2d.dispose();
        }
    }

    public AddCustomerPage() {
        setTitle("New Customer Details");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GradientPanel bgPanel = new GradientPanel();
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        Font labelFont = new Font("Tahoma", Font.BOLD, 16);
        Font fieldFont = new Font("Tahoma", Font.PLAIN, 16);

        // Labels and TextFields
        JLabel lblUsername = new JLabel("Username:"); lblUsername.setForeground(Color.WHITE); lblUsername.setFont(labelFont); lblUsername.setBounds(50, 50, 100, 25);
        tfUsername = new JTextField(); tfUsername.setForeground(Color.GREEN); tfUsername.setFont(fieldFont); tfUsername.setBounds(160, 50, 150, 25);

        JLabel lblName = new JLabel("Name:"); lblName.setForeground(Color.WHITE); lblName.setFont(labelFont); lblName.setBounds(380, 50, 100, 25);
        tfName = new JTextField(); tfName.setForeground(Color.GREEN); tfName.setFont(fieldFont); tfName.setBounds(480, 50, 150, 25);

        JLabel lblAge = new JLabel("Age:"); lblAge.setForeground(Color.WHITE); lblAge.setFont(labelFont); lblAge.setBounds(50, 100, 100, 25);
        tfAge = new JTextField(); tfAge.setForeground(Color.GREEN); tfAge.setFont(fieldFont); tfAge.setBounds(160, 100, 150, 25);

        JLabel lblDOB = new JLabel("DOB:"); lblDOB.setForeground(Color.WHITE); lblDOB.setFont(labelFont); lblDOB.setBounds(380, 100, 150, 25);
        tfDOB = new JTextField(); tfDOB.setForeground(Color.GREEN); tfDOB.setFont(fieldFont); tfDOB.setBounds(480, 100, 150, 25);

        JLabel lblAddress = new JLabel("Address:"); lblAddress.setForeground(Color.WHITE); lblAddress.setFont(labelFont); lblAddress.setBounds(50, 150, 100, 25);
        tfAddress = new JTextField(); tfAddress.setForeground(Color.GREEN); tfAddress.setFont(fieldFont); tfAddress.setBounds(160, 150, 150, 25);

        JLabel lblPhone = new JLabel("Phone:"); lblPhone.setForeground(Color.WHITE); lblPhone.setFont(labelFont); lblPhone.setBounds(380, 150, 100, 25);
        tfPhone = new JTextField(); tfPhone.setForeground(Color.GREEN); tfPhone.setFont(fieldFont); tfPhone.setBounds(480, 150, 150, 25);

        JLabel lblEmail = new JLabel("Email:"); lblEmail.setForeground(Color.WHITE); lblEmail.setFont(labelFont); lblEmail.setBounds(50, 200, 100, 25);
        tfEmail = new JTextField(); tfEmail.setForeground(Color.GREEN); tfEmail.setFont(fieldFont); tfEmail.setBounds(160, 200, 150, 25);

        JLabel lblCountry = new JLabel("Country:"); lblCountry.setForeground(Color.WHITE); lblCountry.setFont(labelFont); lblCountry.setBounds(380, 200, 100, 25);
        tfCountry = new JTextField(); tfCountry.setForeground(Color.GREEN); tfCountry.setFont(fieldFont); tfCountry.setBounds(480, 200, 150, 25);

        JLabel lblGender = new JLabel("Gender:"); lblGender.setForeground(Color.WHITE); lblGender.setFont(labelFont); lblGender.setBounds(50, 250, 100, 25);
        tfGender = new JTextField(); tfGender.setForeground(Color.GREEN); tfGender.setFont(fieldFont); tfGender.setBounds(160, 250, 150, 25);

        JLabel lblAadhaar = new JLabel("Aadhaar No:"); lblAadhaar.setForeground(Color.WHITE); lblAadhaar.setFont(labelFont); lblAadhaar.setBounds(380, 250, 100, 25);
        tfAadhaar = new JTextField(); tfAadhaar.setForeground(Color.GREEN); tfAadhaar.setFont(fieldFont); tfAadhaar.setBounds(480, 250, 150, 25);

        // Buttons
        btnSubmit = new RoundedButton("Submit", Color.BLACK, new Color(50,50,50)); btnSubmit.setBounds(160, 350, 120, 35); btnSubmit.addActionListener(this);
        btnCancel = new RoundedButton("Cancel", Color.BLACK, new Color(50,50,50)); btnCancel.setBounds(480, 350, 120, 35); btnCancel.addActionListener(this);

        // Add to panel
        bgPanel.add(lblUsername); bgPanel.add(tfUsername);
        bgPanel.add(lblName); bgPanel.add(tfName);
        bgPanel.add(lblAge); bgPanel.add(tfAge);
        bgPanel.add(lblDOB); bgPanel.add(tfDOB);
        bgPanel.add(lblAddress); bgPanel.add(tfAddress);
        bgPanel.add(lblPhone); bgPanel.add(tfPhone);
        bgPanel.add(lblEmail); bgPanel.add(tfEmail);
        bgPanel.add(lblCountry); bgPanel.add(tfCountry);
        bgPanel.add(lblGender); bgPanel.add(tfGender);
        bgPanel.add(lblAadhaar); bgPanel.add(tfAadhaar);
        bgPanel.add(btnSubmit); bgPanel.add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            try {
                ConnectionClass cc = new ConnectionClass();

                // Check for duplicate Aadhaar only (or username if you want)
                String checkSql = "SELECT * FROM customers WHERE aadhaar=?";
                PreparedStatement checkStmt = cc.con.prepareStatement(checkSql);
                checkStmt.setString(1, tfAadhaar.getText());
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Aadhaar already exists!");
                    cc.con.close();
                    return;
                }

                String sql = "INSERT INTO customers (username, name, age, dob, address, phone, email, country, gender, aadhaar) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = cc.con.prepareStatement(sql);
                pst.setString(1, tfUsername.getText());
                pst.setString(2, tfName.getText());
                pst.setInt(3, Integer.parseInt(tfAge.getText()));
                pst.setString(4, tfDOB.getText());
                pst.setString(5, tfAddress.getText());
                pst.setString(6, tfPhone.getText());
                pst.setString(7, tfEmail.getText());
                pst.setString(8, tfCountry.getText());
                pst.setString(9, tfGender.getText());
                pst.setString(10, tfAadhaar.getText());

                pst.executeUpdate();
                cc.con.close();

                JOptionPane.showMessageDialog(this, "Customer added successfully!");
                this.dispose();
                new ViewCustomerPage();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        } else if (e.getSource() == btnCancel) {
            this.dispose();
        }
    }

    public static void main(String[] args) {
        new AddCustomerPage();
    }
}
