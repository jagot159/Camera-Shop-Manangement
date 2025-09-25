package Accounts;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Deleteadmin extends JFrame implements ActionListener {

    JPanel panel;
    JLabel label, label2;
    JTextField nameField;
    JButton deleteButton, backButton;

    public Deleteadmin() {
        super("Delete Admin Account");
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

        label = new JLabel("Delete Admin Account");
        label.setBounds(350, 50, 300, 40);
        label.setForeground(color2);
        label.setBackground(color1);
        label.setFont(new Font("Calibri", Font.BOLD, 22));
        panel.add(label);

        label2 = new JLabel("Enter Admin Name:");
        label2.setBounds(250, 150, 150, 30);
        label2.setForeground(color2);
        label2.setBackground(color1);
        panel.add(label2);

        nameField = new JTextField();
        nameField.setBounds(400, 150, 200, 30);
        nameField.setBackground(color3);
        nameField.setForeground(color2);
        panel.add(nameField);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(400, 200, 100, 40);
        deleteButton.setBackground(color1);
        deleteButton.setForeground(color2);
        deleteButton.setFocusPainted(false);
        deleteButton.setOpaque(true);
        deleteButton.addActionListener(this);
        deleteButton.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(deleteButton);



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
        if (e.getSource() == deleteButton) {
            String adminName = nameField.getText().trim();
            if (adminName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill up all");
                return;
            }

            AdminAccount a1 = new AdminAccount();
            if (a1.deleteAdminAccount(adminName)) {
                JOptionPane.showMessageDialog(this, "Admin account deleted successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Admin not found");
            }
        }

        if (e.getSource() == backButton) {
            AdminDashboard ad = new AdminDashboard();
            ad.setVisible(true);
            this.dispose();
        }
    }


}
