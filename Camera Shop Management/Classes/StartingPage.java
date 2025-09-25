package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StartingPage extends JFrame implements ActionListener {

    JPanel panel;
    JLabel label;
    JButton button;

    public StartingPage() {

        super("Main Page for Project");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        Color color = new Color(44, 44, 44);
        Color color1 = new Color(135, 85, 225);
        Color color2 = new Color(255, 255, 255);
        //Color color3 = new Color(45, 38, 64);
        ImageIcon img = new ImageIcon("Logo.jpg");
        //ImageIcon im2 = new ImageIcon();






        panel = new JPanel();
        panel.setBounds(0, 0, 800, 800);
        panel.setBackground(color);
        panel.setLayout(null);

        label = new JLabel();
        label.setIcon(img);
        label.setBounds(350, 100, 250, 250);
        panel.add(label);


        button = new JButton("Get Started");
        button.setBounds(275, 450, 350, 60);
        button.addActionListener(this);
        button.setBackground(color1);
        button.setForeground(color2);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        panel.add(button);


        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == button) {
            SignPage s1 = new SignPage();
            s1.setVisible(true);
            this.setVisible(false);
        } else {

        }
    }
}
