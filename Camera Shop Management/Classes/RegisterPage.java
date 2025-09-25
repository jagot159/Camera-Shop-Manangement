package Classes;

import Accounts.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterPage extends JFrame implements ActionListener, MouseListener{

    JPanel panel;
    JLabel label , label2, label3, label4;
    JTextField txt , txt2;
    JPasswordField pass;
    JButton submitButton;


    public RegisterPage(){

        super("Register Page");
        this.setSize(900,700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        Color color = new Color(44, 44, 44);
        Color color1 = new Color(108, 75, 255);
        Color color2 = new Color(255,255,255);
        Color color3 = new Color(45, 38, 64);
        //ImageIcon img = new ImageIcon();
        //ImageIcon im2 = new ImageIcon();


        panel =new JPanel();
        panel.setLayout(null);;
        panel.setBounds(0, 0, 900, 800);
        panel.setBackground(color);

        label = new JLabel("Create an account");
        label.setBounds(470, 80, 200, 60);
        label.setFont(new Font("Calibri", Font.PLAIN, 20));
        label.setForeground(color2);
        panel.add(label);

        label2 = new JLabel("Name");
        label2.setBounds(470, 180, 75, 40);
        label2.setForeground(color2);
        panel.add(label2);

        txt = new JTextField();
        txt.setBounds(540, 180, 150, 40);
        txt.setBackground(color3);
        txt.setForeground(color2);
        panel.add(txt);

        label3 = new JLabel("Email");
        label3.setBounds(470, 240, 75, 40);
        label3.setForeground(color2);
        panel.add(label3);

        txt2 = new JTextField();
        txt2.setBounds( 540, 240, 150, 40);
        txt2.setBackground(color3);
        txt2.setForeground(color2);
        panel.add(txt2);

        label4 = new JLabel("Password");
        label4.setBounds(470, 300, 75, 40);
        label4.setForeground(color2);

        panel.add(label4);


        pass= new JPasswordField();
        pass.setBounds(540, 300, 150, 40);
        pass.setBackground(color3);
        pass.setForeground(color2);
        panel.add(pass);

        submitButton = new JButton("Submit");
        submitButton.setBounds(540, 360, 100, 50);
        submitButton.addActionListener(this);
        submitButton.setBackground(color1);
        submitButton.setForeground(color2);
        submitButton.setFocusPainted(false);
        submitButton.setOpaque(true);
        submitButton.setBorder(BorderFactory.createEmptyBorder(3,3,3,3));
        panel.add(submitButton);


        this.add(panel);


    }
    // Mouse Listeners
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}
    public void mouseEntered(MouseEvent me){}
    public void mouseExited(MouseEvent me){}


    //Action Listeners
    public void actionPerformed(ActionEvent ae){
        String command = ae.getActionCommand();




        if (submitButton.getText().equals(command)){
            String s1 = txt.getText();
            String s2 = txt2.getText();
            String s3 = new String(pass.getPassword());

            Account a1 = new Account(s1, s2, s3);
            a1.addAccount();


            if(s1.isEmpty() || s2.isEmpty()|| s3.isEmpty()){
                JOptionPane.showMessageDialog(null, "Fill up all");
            }
            else{
                SignPage sign = new SignPage();
                sign.setVisible(true);
                this.setVisible(false);

            }


        }

    }


}

