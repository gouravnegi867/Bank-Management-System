package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_Class extends JFrame implements ActionListener {

    JButton b1,b2,b3,b4,b5,b6,b7;

    String pin;

    Main_Class(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1350, 720, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(20, 0, 1350, 720);
        add(l3);

        JLabel label = new JLabel("Please Select Your Transaction");
        label.setBounds(363,150,600,35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System",Font.BOLD,25));
        l3.add(label);

        b1 = new JButton("DEPOSIT");
        b1.setForeground(Color.WHITE);
        b1.setBackground(new Color(6,108,89));
        b1.setBounds(355, 235, 150, 35);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("CASH WITHDRAWAL");
        b2.setForeground(Color.WHITE);
        b2.setBackground(new Color(6,108,89));
        b2.setBounds(590, 235, 150, 35);
        b2.addActionListener(this);
        l3.add(b2);

        b3 = new JButton("FAST CASH");
        b3.setForeground(Color.WHITE);
        b3.setBackground(new Color(6,108,89));
        b3.setBounds(355, 275, 150, 35);
        b3.addActionListener(this);
        l3.add(b3);

        b4 = new JButton("MINI STATEMENT");
        b4.setForeground(Color.WHITE);
        b4.setBackground(new Color(6,108,89));
        b4.setBounds(590, 275, 150, 35);
        b4.addActionListener(this);
        l3.add(b4);

        b5 = new JButton("PIN CHANGE");
        b5.setForeground(Color.WHITE);
        b5.setBackground(new Color(6,108,89));
        b5.setBounds(355, 315, 150, 35);
        b5.addActionListener(this);
        l3.add(b5);

        b6 = new JButton("BALANCE ENQUIRY");
        b6.setForeground(Color.WHITE);
        b6.setBackground(new Color(6,108,89));
        b6.setBounds(590, 315, 150, 35);
        b6.addActionListener(this);
        l3.add(b6);

        b7 = new JButton("EXIT");
        b7.setForeground(Color.WHITE);
        b7.setBackground(new Color(6,108,89));
        b7.setBounds(590, 355, 150, 35);
        b7.addActionListener(this);
        l3.add(b7);


        // Frame Settings
        setUndecorated(true);
        setLayout(null);
        setSize(1366, 768);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            new Deposit(pin);
            setVisible(false);

        } else if (e.getSource() == b7) {
            System.exit(0);

        } else if (e.getSource() == b2) {
            new Withdrawl(pin);
            setVisible(false);

        } else if (e.getSource() == b6) {
            new BalanceEnquriy(pin);
            setVisible(false);

        } else if (e.getSource() == b3) {
            new FastCash(pin);
            setVisible(false);

        } else if (e.getSource() == b5) {
            new ChangePin(pin);
            setVisible(false);
        } else if (e.getSource() == b4) {
            new Mini(pin);
//            setVisible(false);
        }
    }


    public static void main(String[] args) {
        new Main_Class("");

    }
}
