package Classes;

import Accounts.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignPage extends JFrame implements MouseListener, ActionListener {

    JPanel panel;
    JLabel label, label2;
    JTextField txt;
    JPasswordField pass;
    JButton SignButton, RgsButton, BackButton;
    JRadioButton r1, r2;
    ButtonGroup group;

    public SignPage() {

        super("Sign in Page");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        Color color = new Color(44, 44, 44);
        Color color1 = new Color(108, 75, 255);
        Color color2 = new Color(255, 255, 255);
        Color color3 = new Color(45, 38, 64);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 900, 800);
        panel.setBackground(color);

        r1 = new JRadioButton("Admin");
        r1.setBounds(500, 210, 80, 30);
        r1.setForeground(color2);
        panel.add(r1);

        r2 = new JRadioButton("User");
        r2.setBounds(590, 210, 80, 30);
        r2.setForeground(color2);
        panel.add(r2);

        group = new ButtonGroup();
        group.add(r1);
        group.add(r2);

        label = new JLabel("Name");
        label.setBounds(500, 250, 80, 30);
        label.setForeground(color2);
        panel.add(label);

        txt = new JTextField();
        txt.setBounds(600, 250, 150, 30);
        txt.setBackground(color3);
        txt.setForeground(color2);
        panel.add(txt);

        label2 = new JLabel("Password");
        label2.setBounds(500, 300, 80, 30);
        label2.setForeground(color2);
        panel.add(label2);

        pass = new JPasswordField();
        pass.setBounds(600, 300, 150, 30);
        pass.setBackground(color3);
        pass.setForeground(color2);
        panel.add(pass);

        SignButton = new JButton("Sign in");
        SignButton.setBounds(550, 360, 70, 40);
        SignButton.addActionListener(this);
        SignButton.setBackground(color1);
        SignButton.setForeground(color2);
        SignButton.setFocusPainted(false);
        SignButton.setOpaque(true);
        SignButton.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(SignButton);

        RgsButton = new JButton("Register");
        RgsButton.setBounds(640, 360, 70, 40);
        RgsButton.addActionListener(this);
        RgsButton.setBackground(color1);
        RgsButton.setForeground(color2);
        RgsButton.setFocusPainted(false);
        RgsButton.setOpaque(true);
        RgsButton.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(RgsButton);

        BackButton = new JButton("Go Back");
        BackButton.setBounds(730, 360, 70, 40);
        BackButton.addActionListener(this);
        BackButton.setBackground(color1);
        BackButton.setForeground(color2);
        BackButton.setFocusPainted(false);
        BackButton.setOpaque(true);
        BackButton.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(BackButton);

        this.add(panel);
    }

    public void mouseClicked(MouseEvent me) {}
    public void mousePressed(MouseEvent me) {}
    public void mouseReleased(MouseEvent me) {}
    public void mouseEntered(MouseEvent me) {}
    public void mouseExited(MouseEvent me) {}

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        if (r2.isSelected()) { // User
            if (ae.getSource() == BackButton) {
                StartingPage m = new StartingPage();
                m.setVisible(true);
                this.setVisible(false);
            } else if (ae.getSource() == RgsButton) {
                RegisterPage r1 = new RegisterPage();
                r1.setVisible(true);
                this.setVisible(false);
            } else if (SignButton.getText().equals(command)) {
                String s1 = txt.getText();
                String s2 = new String(pass.getPassword());

                if (s1.isEmpty() || s2.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Fill up all");
                } else {
                    Account a1 = new Account();
                    if (a1.getAccount(s1, s2)) {
                        JOptionPane.showMessageDialog(null, "OK");
                        this.setVisible(false);
                        Dashboard d1 = new Dashboard();
                        d1.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid");
                    }
                }
            }
        }
        else if (r1.isSelected()) { // Admin
            if (SignButton.getText().equals(command)) {
                String s1 = txt.getText();
                String s2 = new String(pass.getPassword());
                //Admin account added before adding
                String adminName = "Admin";
                String adminPass = "abcd1234";

                if (s1.isEmpty() || s2.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Fill up all");
                } else if (s1.equals(adminName) && s2.equals(adminPass)) {
                    JOptionPane.showMessageDialog(null, "OK");
                    this.setVisible(false);
                    AdminDashboard ad1 = new AdminDashboard();
                    ad1.setVisible(true);
                } else {
                    AdminAccount a1 = new AdminAccount();
                    if (a1.getAdminAccount(s1, s2)) {
                        JOptionPane.showMessageDialog(null, "OK");
                        this.setVisible(false);
                        AdminDashboard ad1 = new AdminDashboard();
                        ad1.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid admin");
                    }
                }
            }
        }


    }
}

