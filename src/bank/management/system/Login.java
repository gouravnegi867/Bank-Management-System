package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JLabel label1, label2, label3;                  //globaly declaerd variable//

    JTextField textField;

    JPasswordField pinTextField;

    JButton login, clear, signup;

    //constructor
    Login(){
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);
        setSize(800,480); //window size
        setLocation(300,100);  //screen location
        setUndecorated(true);

        ImageIcon i1 = new ImageIcon (ClassLoader.getSystemResource("icon/bank.png"));  //1st img//
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 10, 100, 100);
        add(image);

        ImageIcon ii1 = new ImageIcon (ClassLoader.getSystemResource("icon/card.png")); //2nd img//
        Image ii2 = ii1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage = new JLabel(ii3);
        iimage.setBounds(630, 350, 100, 100);
        add(iimage);

        label1 = new JLabel("WELCOME TO ATM"); //welcome//
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 38));
        label1.setBounds(230,125,450,40);
        add(label1);

        label2 = new JLabel("Card No:"); //Card number//
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Ralway", Font.BOLD, 28));
        label2.setBounds(150,190,375,30);
        add(label2);

        textField = new JTextField(15);
        textField.setFont(new Font("Arial", Font.BOLD, 14));
        textField.setBounds(325,190,230,30);
        add(textField);

        label3 = new JLabel("PIN: ");  //Pin number//
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("Ralway", Font.BOLD, 28));
        label3.setBounds(150,250,375,30);
        add(label3);

        pinTextField = new JPasswordField(15);
        pinTextField.setFont(new Font("Arial", Font.BOLD, 14));
        pinTextField.setBounds(325,250,230,30);
        add(pinTextField);

        login = new JButton("LOGIN");
        login.setFont(new Font("Arial",Font.BOLD,14));
        login.setForeground(Color.white);
        login.setBackground(Color.black);
        login.setBounds(300,300,100,30);
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setFont(new Font("Arial",Font.BOLD,14));
        clear.setForeground(Color.white);
        clear.setBackground(Color.black);
        clear.setBounds(430,300,100,30);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("SIGN UP");
        signup.setFont(new Font("Arial",Font.BOLD,14));
        signup.setForeground(Color.white);
        signup.setBackground(Color.black);
        signup.setBounds(300,350,230,30);
        signup.addActionListener(this);
        add(signup);

        ImageIcon iii1 = new ImageIcon (ClassLoader.getSystemResource("icon/backbg.png")); //3rd img//
        Image iii2 = iii1.getImage().getScaledInstance(850,480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(0, 0, 850, 480);
        add(iiimage);

        setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent ae){
        try{

            if (ae.getSource() == login){
                Conn c = new Conn();
                String cardno = textField.getText();
                String pin = pinTextField.getText();
                String q = "select * from login where card_no = '"+cardno+"' and pin =  '"+pin+"'";
                ResultSet resultSet = c.s.executeQuery(q);

                if (resultSet.next()) {
                    setVisible(false);
                    new Main_Class(pin);
                }else {
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }

            } else if (ae.getSource() == clear) {
                textField.setText("");
                pinTextField.setText("");

            } else if (ae.getSource() == signup) {

                new SignupOne();              //new signup window open
                setVisible(false);
            }
        }
        catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {

        new Login();                         //create object login class

    }
}