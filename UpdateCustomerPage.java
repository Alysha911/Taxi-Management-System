package taxi_booking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateCustomerPage extends JFrame implements ActionListener {

    JTextField tfSearch, tfUsername, tfName, tfAge, tfDOB, tfAddress, tfPhone, tfEmail, tfCountry, tfGender, tfAadhaar;
    JButton btnSearch, btnUpdate, btnCancel;
    ConnectionClass cc;

    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, new Color(144, 238, 144), w, h, Color.BLACK);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);
        }
    }

    class RoundedButton extends JButton {
        Color baseColor, hoverColor;

        public RoundedButton(String text, Color baseColor, Color hoverColor) {
            super(text);
            this.baseColor = baseColor;
            this.hoverColor = hoverColor;
            setForeground(Color.GREEN); // Text color green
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

    public UpdateCustomerPage() {
        setTitle("Update Customer Details");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try { cc = new ConnectionClass(); } 
        catch (Exception e) { JOptionPane.showMessageDialog(this, "DB connection failed!"); e.printStackTrace(); dispose(); return; }

        GradientPanel bgPanel = new GradientPanel();
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        Font labelFont = new Font("Tahoma", Font.BOLD, 16);
        Font fieldFont = new Font("Tahoma", Font.PLAIN, 16);

        // Search field
        JLabel lblSearch = new JLabel("Enter Aadhaar:");
        lblSearch.setFont(labelFont); lblSearch.setForeground(Color.WHITE); lblSearch.setBounds(50, 20, 150, 25);
        tfSearch = new JTextField(); tfSearch.setFont(fieldFont); tfSearch.setForeground(Color.GREEN); tfSearch.setBounds(200, 20, 200, 25);
        btnSearch = new RoundedButton("Search", Color.BLACK, new Color(50, 50, 50)); btnSearch.setBounds(420, 20, 100, 25); btnSearch.addActionListener(this);

        bgPanel.add(lblSearch); bgPanel.add(tfSearch); bgPanel.add(btnSearch);

        // Text fields
        tfUsername = new JTextField(); tfName = new JTextField(); tfAge = new JTextField();
        tfDOB = new JTextField(); tfAddress = new JTextField(); tfPhone = new JTextField();
        tfEmail = new JTextField(); tfCountry = new JTextField(); tfGender = new JTextField();
        tfAadhaar = new JTextField();

        JTextField[] allFields = {tfUsername, tfName, tfAge, tfDOB, tfAddress, tfPhone, tfEmail, tfCountry, tfGender, tfAadhaar};
        for(JTextField f : allFields){ f.setFont(fieldFont); f.setForeground(Color.GREEN); }

        // Labels & fields layout
        JLabel lblUsername = new JLabel("Username:"); lblUsername.setForeground(Color.WHITE); lblUsername.setFont(labelFont); lblUsername.setBounds(50, 70, 120, 25); tfUsername.setBounds(180, 70, 150, 25);
        JLabel lblName = new JLabel("Name:"); lblName.setForeground(Color.WHITE); lblName.setFont(labelFont); lblName.setBounds(360, 70, 100, 25); tfName.setBounds(430, 70, 150, 25);
        JLabel lblAge = new JLabel("Age:"); lblAge.setForeground(Color.WHITE); lblAge.setFont(labelFont); lblAge.setBounds(50, 120, 120, 25); tfAge.setBounds(180, 120, 150, 25);
        JLabel lblDOB = new JLabel("DOB:"); lblDOB.setForeground(Color.WHITE); lblDOB.setFont(labelFont); lblDOB.setBounds(360, 120, 100, 25); tfDOB.setBounds(430, 120, 150, 25);
        JLabel lblAddress = new JLabel("Address:"); lblAddress.setForeground(Color.WHITE); lblAddress.setFont(labelFont); lblAddress.setBounds(50, 170, 120, 25); tfAddress.setBounds(180, 170, 150, 25);
        JLabel lblPhone = new JLabel("Phone:"); lblPhone.setForeground(Color.WHITE); lblPhone.setFont(labelFont); lblPhone.setBounds(360, 170, 100, 25); tfPhone.setBounds(430, 170, 150, 25);
        JLabel lblEmail = new JLabel("Email:"); lblEmail.setForeground(Color.WHITE); lblEmail.setFont(labelFont); lblEmail.setBounds(50, 220, 120, 25); tfEmail.setBounds(180, 220, 150, 25);
        JLabel lblCountry = new JLabel("Country:"); lblCountry.setForeground(Color.WHITE); lblCountry.setFont(labelFont); lblCountry.setBounds(360, 220, 100, 25); tfCountry.setBounds(430, 220, 150, 25);
        JLabel lblGender = new JLabel("Gender:"); lblGender.setForeground(Color.WHITE); lblGender.setFont(labelFont); lblGender.setBounds(50, 270, 120, 25); tfGender.setBounds(180, 270, 150, 25);
        JLabel lblAadhaar = new JLabel("Aadhaar No:"); lblAadhaar.setForeground(Color.WHITE); lblAadhaar.setFont(labelFont); lblAadhaar.setBounds(360, 270, 120, 25); tfAadhaar.setBounds(430, 270, 150, 25);

        btnUpdate = new RoundedButton("Update", Color.BLACK, new Color(50, 50, 50)); btnUpdate.setBounds(180, 330, 120, 35); btnUpdate.addActionListener(this);
        btnCancel = new RoundedButton("Cancel", Color.BLACK, new Color(50, 50, 50)); btnCancel.setBounds(430, 330, 120, 35); btnCancel.addActionListener(this);

        // Add all to panel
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
        bgPanel.add(btnUpdate); bgPanel.add(btnCancel);

        setVisible(true);

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                try { if (cc.con != null && !cc.con.isClosed()) cc.con.close(); } catch (Exception ex) { ex.printStackTrace(); }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnSearch) {
                String searchVal = tfSearch.getText().trim();
                if(searchVal.isEmpty()){ JOptionPane.showMessageDialog(this, "Enter Aadhaar to search!"); return; }
                String sql = "SELECT * FROM customers WHERE aadhaar=?";
                PreparedStatement pst = cc.con.prepareStatement(sql);
                pst.setString(1, searchVal);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    tfUsername.setText(rs.getString("username")); tfName.setText(rs.getString("name"));
                    tfAge.setText(String.valueOf(rs.getInt("age"))); tfDOB.setText(rs.getString("dob"));
                    tfAddress.setText(rs.getString("address")); tfPhone.setText(rs.getString("phone"));
                    tfEmail.setText(rs.getString("email")); tfCountry.setText(rs.getString("country"));
                    tfGender.setText(rs.getString("gender")); tfAadhaar.setText(rs.getString("aadhaar"));
                } else { JOptionPane.showMessageDialog(this, "Customer not found!"); }
            } else if (e.getSource() == btnUpdate) {
                String sql = "UPDATE customers SET username=?, name=?, age=?, dob=?, address=?, phone=?, email=?, country=?, gender=?, aadhaar=? WHERE aadhaar=?";
                PreparedStatement pst = cc.con.prepareStatement(sql);
                pst.setString(1, tfUsername.getText()); pst.setString(2, tfName.getText()); pst.setInt(3, Integer.parseInt(tfAge.getText()));
                pst.setString(4, tfDOB.getText()); pst.setString(5, tfAddress.getText()); pst.setString(6, tfPhone.getText());
                pst.setString(7, tfEmail.getText()); pst.setString(8, tfCountry.getText()); pst.setString(9, tfGender.getText());
                pst.setString(10, tfAadhaar.getText()); pst.setString(11, tfSearch.getText());
                int updated = pst.executeUpdate();
                if(updated>0){ JOptionPane.showMessageDialog(this,"Customer details updated successfully!"); this.dispose(); new ViewCustomerPage(); }
                else JOptionPane.showMessageDialog(this,"Update failed!");
            } else if(e.getSource() == btnCancel){ this.dispose(); }
        } catch(Exception ex){ ex.printStackTrace(); JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); }
    }

    public static void main(String[] args) { new UpdateCustomerPage(); }
}
