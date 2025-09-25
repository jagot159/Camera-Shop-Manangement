package Classes;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.Cursor;

public class Payment extends JFrame implements ActionListener {
    JPanel panel;
    JLabel label, label1, label2, label3, label4;
    JTextField txt, txt1, txt2;
    JPasswordField cvv;
    JButton payButton, backButton;

    public Payment() {
        super("Payment");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        Color color = new Color(44, 44, 44);
        Color color1 = new Color(108, 75, 255);
        Color color2 = new Color(255, 255, 255);
        Color color3 = new Color(45, 38, 64);

        Font titleFont = new Font("Calibri", Font.BOLD, 28);
        Font labelFont = new Font("Calibri", Font.PLAIN, 16);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 900, 700);
        panel.setBackground(color);

        label = new JLabel("Complete Your Payment");
        label.setBounds(250, 80, 400, 40);
        label.setFont(titleFont);
        label.setForeground(color2);
        panel.add(label);

        label1 = new JLabel("Name:");
        label1.setBounds(250, 170, 150, 30);
        label1.setFont(labelFont);
        label1.setForeground(color2);
        panel.add(label1);

        txt = new JTextField();
        txt.setBounds(400, 170, 250, 30);
        txt.setBackground(color3);
        txt.setForeground(color2);
        panel.add(txt);

        label2 = new JLabel("Card Number:");
        label2.setBounds(250, 220, 150, 30);
        label2.setFont(labelFont);
        label2.setForeground(color2);
        panel.add(label2);

        txt1 = new JTextField();
        txt1.setBounds(400, 220, 250, 30);
        txt1.setBackground(color3);
        txt1.setForeground(color2);
        panel.add(txt1);

        label3 = new JLabel("Valid Till (MM/YY):");
        label3.setBounds(250, 270, 180, 30);
        label3.setFont(labelFont);
        label3.setForeground(color2);
        panel.add(label3);

        txt2 = new JTextField();
        txt2.setBounds(400, 270, 120, 30);
        txt2.setBackground(color3);
        txt2.setForeground(color2);
        panel.add(txt2);

        label4 = new JLabel("CVV:");
        label4.setBounds(540, 270, 60, 30);
        label4.setFont(labelFont);
        label4.setForeground(color2);
        panel.add(label4);

        cvv = new JPasswordField();
        cvv.setBounds(590, 270, 60, 30);
        cvv.setBackground(color3);
        cvv.setForeground(color2);
        panel.add(cvv);

        payButton = new JButton("Pay Now");
        payButton.setBounds(250, 420, 180, 50);
        payButton.setFont(new Font("Calibri", Font.PLAIN, 22));
        payButton.setForeground(color2);
        payButton.setBackground(color1);
        payButton.setFocusPainted(false);
        payButton.setOpaque(true);
        payButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        payButton.setBorder(BorderFactory.createEmptyBorder(3,3,3,3));
        payButton.addActionListener(this);
        panel.add(payButton);



        backButton = new JButton("Exit");
        backButton.setBounds(470, 420, 180, 50);
        backButton.setFont(new Font("Calibri", Font.PLAIN, 22));
        backButton.setForeground(color2);
        backButton.setBackground(color1);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setOpaque(true);
        backButton.setBorder(BorderFactory.createEmptyBorder(3,3,3,3));
        backButton.addActionListener(this);
        panel.add(backButton);

        this.add(panel);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == payButton) {
            String name = txt.getText();
            String card = txt1.getText();
            String date = txt2.getText();
            String cvvValue = new String(this.cvv.getPassword());

            if (name.isEmpty() || card.isEmpty() || date.isEmpty() || cvvValue.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill up all fields.",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Payment Done!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } else if (ae.getSource() == backButton) {
            System.exit(0);
        }
    }

}