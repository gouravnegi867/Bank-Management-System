package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangePin extends JFrame implements ActionListener {
    JButton b1, b2;

    JPasswordField p1,p2;

    String pin;

    ChangePin(String pin) {
        this.pin =pin;

        // Background Image Load & Resize
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1350, 720, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(20, 0, 1350, 720);
        add(l3);

        JLabel label1 = new JLabel("CHANGE YOUR PIN");
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(385, 150, 400, 35);
        label1.setForeground(Color.WHITE);
        l3.add(label1);

        JLabel label2 = new JLabel("New PIN:");
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(385, 185, 400, 35);
        label2.setForeground(Color.WHITE);
        l3.add(label2);

        p1 = new JPasswordField();
        p1.setBackground(new Color(6, 108, 89));
        p1.setForeground(Color.WHITE);
        p1.setBounds(545, 190, 150, 23);
        p1.setFont(new Font("Raleway", Font.BOLD, 22));
        l3.add(p1);

        JLabel label3 = new JLabel("Re-Enter New PIN:");
        label3.setFont(new Font("System", Font.BOLD, 16));
        label3.setBounds(385, 215, 400, 35);
        label3.setForeground(Color.WHITE);
        l3.add(label3);

        p2 = new JPasswordField();
        p2.setBackground(new Color(6, 108, 89));
        p2.setForeground(Color.WHITE);
        p2.setBounds(545, 220, 150, 23);
        p2.setFont(new Font("Raleway", Font.BOLD, 22));
        l3.add(p2);


        b1 = new JButton("CHANGE");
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

            String pin1 = p1.getText();
            String pin2 = p2.getText();

            if(!pin1.equals(pin2)) {
                JOptionPane.showMessageDialog(null,"Entered PIN does not match");
                return;
            }
            if (e.getSource()==b1) {
                if(p1.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Enter New PIN");
                    return;
                }
                if (p2.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Re-Enter New PIN");
                    return;
                }

                Conn c = new Conn();
                String q1 = "update bank set pin = '"+pin1+"' where pin ='"+pin+"'";
                String q2 = "update login set pin = '"+pin1+"' where pin ='"+pin+"'";
                String q3 = "update signupthree set pin = '"+pin1+"' where pin ='"+pin+"'";

                c.s.executeUpdate(q1);
                c.s.executeUpdate(q2);
                c.s.executeUpdate(q3);

                JOptionPane.showMessageDialog(null,"PIN Changed Successfully");
                setVisible(false);
                new Main_Class(pin);

                } else if (e.getSource()==b2) {
                new Main_Class(pin);
                setVisible(false);
            }

        }catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new ChangePin("");

    }
}
