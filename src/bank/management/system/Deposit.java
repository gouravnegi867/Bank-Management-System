package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Deposit extends JFrame implements ActionListener {

    String pin;
    JTextField textField;   // 👈 Class-level declaration
    JButton b1, b2;

    Deposit(String pin) {
        this.pin = pin;

        // Background Image Load & Resize
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1350, 720, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(20, 0, 1350, 720);
        add(l3);

        JLabel label1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(385, 150, 400, 35);
        label1.setForeground(Color.WHITE);
        l3.add(label1);

        textField = new JTextField();
        textField.setBackground(new Color(6, 108, 89));
        textField.setForeground(Color.WHITE);
        textField.setBounds(385, 190, 320, 25);
        textField.setFont(new Font("Raleway", Font.BOLD, 22));
        l3.add(textField);

        b1 = new JButton("DEPOSIT");
        b1.setBounds(590, 308, 150, 35);
        b1.setBackground(new Color(6, 108, 89));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);  // 👈 Re-enable this
        l3.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(590, 350, 150, 35);
        b2.setBackground(new Color(6, 108, 89));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);  // 👈 Re-enable this
        l3.add(b2);

        // Frame Settings
        setUndecorated(true);
        setLayout(null);
        setSize(1366, 768);
        setLocation(0, 0);
        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String amount = textField.getText();
            Date date = new Date();
            if (e.getSource()==b1) {
                if (textField.getText().equals("")) {
                    JOptionPane.showMessageDialog(null,"Please enter the Amount you want to Deposit");
                }else {
                    Conn c = new Conn();
                    c.s.executeUpdate("Insert into bank values('"+pin+"', '"+date+"', 'Deposit', '"+amount+"')");
                    JOptionPane.showMessageDialog(null,"Rs. "+amount+" Deposited Successfully");
                    setVisible(false);
                    new Main_Class(pin);
                }
            } else if (e.getSource()==b2) {
                setVisible(false);
                new Main_Class(pin);

            }
        }catch (Exception E) {
            E.printStackTrace();
        }


    }

    public static void main(String[] args) {
        new Deposit("");  //object
    }
}