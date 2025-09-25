package Classes;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Accessories extends JFrame implements ActionListener {
    JPanel panel;
    JLabel label1, label2, label3, label4;
    JButton b1, b2, b3, b4, b5, b6;
    JButton price1, price2, price3, price4;

    JButton backBtn;
    JRadioButton R1, R2;


    public Accessories() {
        super("Accessories");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        ImageIcon im18 = new ImageIcon("./Images/a1.JPG");
        ImageIcon im19 = new ImageIcon("./Images/a2.JPG");
        ImageIcon im20 = new ImageIcon("./Images/a3.jpg");
        ImageIcon im21 = new ImageIcon("./Images/a4.jpg");




        Color color = new Color(44, 44, 44);
        Color color1 = new Color(108, 75, 255);
        Color color2 = new Color(255, 255, 255);
        Color color3 = new Color(45, 38, 64);
        //ImageIcon img = new ImageIcon();
        //ImageIcon im2 = new ImageIcon();

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 900, 700);
        panel.setBackground(color3);


        /*label1 = new JLabel();
        label1.setIcon(img);
        Dimension size = label1.getPreferredSize();
        label1.setBounds(300, 20, size.width, size.height);
        panel.add(label1);*/


        // Sign out button
        backBtn = new JButton("Back");
        backBtn.setBounds(790, 10, 90, 30);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(this);
        backBtn.setBackground(color1);
        backBtn.setForeground(color2);
        backBtn.setFocusPainted(false);
        backBtn.setOpaque(true);
        backBtn.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(backBtn);


        b1 = new JButton();
        b1.setIcon(im18);
        b1.setBounds(100, 150, 300, 220);
        b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b1.addActionListener(this);
        panel.add(b1);
        price1 = new JButton("Bag1 1500 BDT");
        price1.setBounds(100, 375, 300, 30);
        price1.addActionListener(this);
        panel.add(price1);


        b2 = new JButton();
        b2.setIcon(im19);
        b2.setBounds(410, 150, 300, 220);
        b2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b2.addActionListener(this);
        panel.add(b2);
        price2 = new JButton("Bag2 2000 BDT");
        price2.setBounds(410, 375, 300, 30);
        price2.addActionListener(this);

        panel.add(price2);

        b3 = new JButton();
        b3.setIcon(im20);
        b3.setBounds(100, 410, 300, 220);
        b3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b3.addActionListener(this);
        panel.add(b3);
        price3 = new JButton("Lens1 5000 BDT");
        price3.setBounds(100, 635, 300, 30);
        price3.addActionListener(this);
        panel.add(price3);


        b4 = new JButton();
        b4.setIcon(im21);
        b4.setBounds(410, 410, 300, 220);
        b4.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b4.addActionListener(this);
        panel.add(b4);
        price4 = new JButton("Lens2 6000 BDT");
        price4.setBounds(410, 635, 300, 30);
        price4.addActionListener(this);
        panel.add(price4);


        b6 = new JButton("Select Multiple");
        b6.setBounds(350, 120, 100, 20);
        b6.addActionListener(this);
        b6.setBackground(color1);
        b6.setForeground(color2);
        b6.setFocusPainted(false);
        b6.setOpaque(true);
        b6.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(b6);


        this.add(panel);
        this.setVisible(true);


    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == backBtn) {
            Dashboard d1 = new Dashboard();
            d1.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == b1) {
            Product13 p13 = new Product13();
            p13.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == price1) {
            Product13 p13 = new Product13();
            p13.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == b2) {
            Product14 p14 = new Product14();
            p14.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == price2) {
            Product14 p14 = new Product14();
            p14.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == b3) {
            Product15 p15 = new Product15();
            p15.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == price3) {
            Product15 p15 = new Product15();
            p15.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == b4) {
            Product16 p16 = new Product16();
            p16.setVisible(true);
            this.setVisible(false);
        }
        if (ae.getSource() == price4) {
            Product16 p16 = new Product16();
            p16.setVisible(true);
            this.setVisible(false);
        }


    }
}
