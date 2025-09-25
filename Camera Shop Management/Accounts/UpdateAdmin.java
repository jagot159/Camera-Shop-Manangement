package Accounts;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UpdateAdmin extends JFrame implements ActionListener {

    JPanel panel;
    JLabel titleLabel, nameLabel, emailLabel, passLabel;
    JTextField nameField, emailField;
    JPasswordField passField;
    JButton updateButton, backButton;

    public UpdateAdmin() {
        super("Update Admin Account");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        Color color = new Color(44, 44, 44);
        Color color1 = new Color(108, 75, 255);
        Color color2 = new Color(255,255,255);
        Color color3 = new Color(45, 38, 64);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(color);

        titleLabel = new JLabel("Update Admin Account");
        titleLabel.setBounds(300, 50, 400, 40);
        titleLabel.setForeground(color2);
        titleLabel.setFont(new Font("Calibri", Font.BOLD, 22));
        panel.add(titleLabel);

        nameLabel = new JLabel("Admin Name:");
        nameLabel.setBounds(250, 150, 150, 30);
        nameLabel.setForeground(color2);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(400, 150, 200, 30);
        nameField.setBackground(color3);
        nameField.setForeground(color2);
        panel.add(nameField);

        emailLabel = new JLabel("New Email:");
        emailLabel.setBounds(250, 200, 150, 30);
        emailLabel.setForeground(color2);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(400, 200, 200, 30);
        emailField.setBackground(color3);
        emailField.setForeground(color2);
        panel.add(emailField);

        passLabel = new JLabel("New Password:");
        passLabel.setBounds(250, 250, 150, 30);
        passLabel.setForeground(color2);
        panel.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(400, 250, 200, 30);
        passField.setBackground(color3);
        passField.setForeground(color2);
        panel.add(passField);

        updateButton = new JButton("Update");
        updateButton.setBounds(400, 300, 100, 40);
        updateButton.setBackground(color1);
        updateButton.setForeground(color2);
        updateButton.setFocusPainted(false);
        updateButton.setOpaque(true);
        updateButton.addActionListener(this);
        updateButton.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(updateButton);


        backButton = new JButton("Back");
        backButton.setBounds(790, 10, 90, 30);
        backButton.setBackground(color1);
        backButton.setForeground(color2);
        backButton.setFocusPainted(false);
        backButton.setOpaque(true);
        backButton.addActionListener(this);
        backButton.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(backButton);





        this.add(panel);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateButton) {
            String name = nameField.getText().trim();
            String newEmail = emailField.getText().trim();
            String newPass = new String(passField.getPassword());

            if (name.isEmpty() || newEmail.isEmpty() || newPass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill up all fields!");
                return;
            }


            AdminAccount a1 = new AdminAccount();

            boolean updated = a1.updateAdminAccount(name, newEmail, newPass);

            if (updated) {
                JOptionPane.showMessageDialog(this, "Admin account updated successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Admin not found!");
            }
        }

        if (e.getSource() == backButton) {
            AdminDashboard ad = new AdminDashboard();
            ad.setVisible(true);
            this.dispose();
        }
    }
}