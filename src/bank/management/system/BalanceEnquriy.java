package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquriy extends JFrame implements ActionListener {
    JLabel label2;
    JButton b1;
    String pin;


    BalanceEnquriy(String pin) {
        this.pin = pin;


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1350, 720, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(20, 0, 1350, 720);
        add(l3);

        JLabel label1 = new JLabel("Your Current Balance is Rs ");
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(380, 150, 700, 35);
        label1.setForeground(Color.WHITE);
        l3.add(label1);

        label2 = new JLabel();
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(380, 180, 700, 35);
        label2.setForeground(Color.WHITE);
        l3.add(label2);

        b1 = new JButton("BACK");
        b1.setBounds(590, 346, 150, 35);
        b1.setBackground(new Color(6, 108, 89));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);  // 👈 Re-enable this
        l3.add(b1);

        int balance =0;
        try {
            Conn c = new Conn();
            ResultSet resultSet = c.s.executeQuery("Select * from bank where pin = '"+pin+"'");
            while (resultSet.next()){
                    if (resultSet.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(resultSet.getString("amount"));
                    }else {
                        balance -= Integer.parseInt(resultSet.getString("amount"));
                    }
                }
        }catch (Exception e){
            e.printStackTrace();
        }

        label2.setText(""+balance);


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
        setVisible(false);
        new Main_Class(pin);

    }

    public static void main(String[] args) {
        new BalanceEnquriy("");

    }

}
