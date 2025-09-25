package Classes;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Product11 extends JFrame implements ActionListener{
    JPanel panel;
    JLabel label1,label2, label3,label4,label5,label6, label7, label8;
    JButton b1, b2, b3, b4;
    JButton backBtn;
    JComboBox cb1;
    ImageIcon i1;

    public Product11(){
        super("Product 11");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        //ImageIcon img = new ImageIcon("Logo.jpg");

        Color color = new Color(44,44, 44);
        Color color1 = new Color(108, 75, 255);
        Color color2 = new Color(255,255,255);
        Color color3 = new Color(45, 38, 64);
        //ImageIcon img = new ImageIcon();
        //ImageIcon im2 = new ImageIcon();

        Font font = new Font("Calibri", Font.BOLD, 18);
        Font font1 = new Font("Calibri", Font.PLAIN, 13);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0,0,900,700);
        panel.setBackground(color);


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
        panel.add(backBtn);


        b1 = new JButton();
        b1.setIcon(new ImageIcon("./Images/c3.JPG"));
        b1.setBounds(100, 220, 300, 250);
        b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        b1.setContentAreaFilled(false);
        panel.add(b1);

        label2 = new JLabel("Canon 3");
        label2.setBounds(420, 220, 250, 30);
        label2.setFont(font);
        label2.setForeground(Color.WHITE);
        panel.add(label2);

        label3 = new JLabel("Compact and lightweight");
        label3.setBounds(420, 260, 250, 30);
        label3.setFont(font1);
        label3.setForeground(Color.WHITE);
        panel.add(label3);

        label4 = new JLabel("33.0MP full-frame CMOS Sensor");
        label4.setBounds(420, 300, 250, 30);
        label4.setFont(font1);
        label4.setForeground(Color.WHITE);
        panel.add(label4);

        label5 = new JLabel("BIONZ-3 XR Processor and 8K recording");
        label5.setBounds(420, 340, 250, 30);
        label5.setFont(font1);
        label5.setForeground(Color.WHITE);
        panel.add(label5);

        label6 = new JLabel("Quantity");
        label6.setBounds(450, 380, 100, 30);
        label6.setFont(new Font("Calibri", Font.PLAIN, 18));
        label6.setForeground(Color.WHITE);
        panel.add(label6);

        String quantity[] = { "1", "2", "3", "4", "5"};
        cb1 = new JComboBox(quantity);
        cb1.setBounds(560, 380, 60, 30);
        panel.add(cb1);

        label7 = new JLabel("Price: 41000 TK");
        label7.setBounds(420, 420, 250, 40);
        label7.setFont(new Font("Calibri", Font.PLAIN, 24));
        label7.setForeground(Color.WHITE);
        panel.add(label7);

        b2 = new JButton("Buy Now");
        b2.setBounds(450, 480, 200, 60);
        b2.setFont(new Font("Calibri", Font.PLAIN, 25));
        b2.addActionListener(this);
        b2.setForeground(color2);
        b2.setBackground(color1);
        b2.setFocusPainted(false);
        b2.setOpaque(true);
        b2.setBorder(BorderFactory.createEmptyBorder(3,3,3,3));
        panel.add(b2);








        this.add(panel);
        this.setVisible(true);





    }


    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == b2){
            Payment p1 = new Payment();
            p1.setVisible(true);
            this.setVisible(false);
        }
        else if(ae.getSource() == backBtn){
            Brand3 b3 = new Brand3();
            b3.setVisible(true);
            this.setVisible(false);
        }
    }
}


