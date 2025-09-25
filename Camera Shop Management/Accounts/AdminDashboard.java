package Accounts;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener{

    JPanel panel;
    JLabel label1, label2, label3;
    JButton b1, b2 , b3, b4;
    JRadioButton R1,R2;



    public AdminDashboard(){
        super("Admin Dashboard");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        ImageIcon img = new ImageIcon("NewLogo.jpg");

        Color color = new Color(44, 44, 44);
        //Color color1 = new Color(108, 75, 255);
        Color color2 = new Color(255,255,255);
        Color color3 = new Color(45, 38, 64);
        //ImageIcon img = new ImageIcon();
        //ImageIcon im2 = new ImageIcon();

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0,0,900,700);
        panel.setBackground(color);
        panel.setBackground(color3);


// for logo and add image
        label1 = new JLabel();
        label1.setIcon(img);
        Dimension size = label1.getPreferredSize();
        label1.setBounds(10, 10, size.width, size.height);
        panel.add(label1);

        // Sign out button
        b1 = new JButton("Sign out");
        b1.setBounds(790, 10, 90, 30);
        b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b1.addActionListener(this);
        panel.add(b1);

        label2 = new JLabel("Crafted for the Perfect Shot.");
        label2.setBounds(330, 20, 300, 30);
        label2.setFont(new Font("Calibri", Font.BOLD, 18));
        label2.setForeground(color2);
        panel.add(label2);

        label3 = new JLabel("Authentic reseller");
        label3.setBounds(370, 60, 250, 30);
        label3.setFont(new Font("Calibri", Font.PLAIN, 15));
        label3.setForeground(color2);
        panel.add(label3);


        b2 = new JButton("Add Admin");
        b2.setBounds(80, 240, 240, 150);
        b2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b2.addActionListener(this);

        panel.add(b2);

        b3 = new JButton("Delete Admin");
        b3.setBounds(340, 240, 240, 150);
        b3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b3.addActionListener(this);
        panel.add(b3);

        b4 = new JButton("Update Admin");
        b4.setBounds(600, 240, 240, 150);
        b4.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b4.addActionListener(this);
        panel.add(b4);






        this.add(panel);
    }
    public void actionPerformed(ActionEvent ae){

        if (ae.getSource() == b1){
            System.exit(0);
        }

        if (ae.getSource() == b2){
            Addadmin a1 = new Addadmin();
            a1.setVisible(true);
            this.setVisible(false);

        }

        if(ae.getSource() == b3){
            Deleteadmin a2 = new Deleteadmin();
            a2.setVisible(true);
            this.setVisible(false);

        }

        if (ae.getSource() == b4){

            UpdateAdmin a3 = new UpdateAdmin();
            a3.setVisible(true);
            this.setVisible(false);

        }




    }
}

