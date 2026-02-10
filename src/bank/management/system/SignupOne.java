package bank.management.system;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;


public class SignupOne extends JFrame implements ActionListener {
    JRadioButton male, female, m, u, o;

    JButton next;

    JTextField textName, textFname, textEmail, textAdd, textCity, textPin, textState;

    JDateChooser dateChooser;

    Random ran = new Random();
    long first4 =(ran.nextLong() % 9000l) + 1000l;
    String first = " " + Math.abs(first4);




    //constructor
    SignupOne() {

        super("APPLICATION FORM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25, 10, 100, 100);
        add(image);

        JLabel label1 = new JLabel("APPLICATION FORM NO." + first);
        label1.setBounds(160, 20, 600, 40);
        label1.setFont(new Font("Raleway", Font.BOLD, 38));
        add(label1);

        JLabel Details = new JLabel("Page 1: Personal Details");
        Details.setBounds(320, 70, 600, 30);
        Details.setFont(new Font("Raleway", Font.BOLD, 22));
        add(Details);

        JLabel name = new JLabel("Name :");
        name.setBounds(100, 150, 100, 30);
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        add(name);
        textName = new JTextField();
        textName.setBounds(300, 150, 400, 30);
        textName.setFont(new Font("Raleway", Font.BOLD, 14));
        add(textName);

        JLabel fname = new JLabel("Father`s Name :");
        fname.setBounds(100, 200, 200, 30);
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        add(fname);
        textFname = new JTextField();
        textFname.setBounds(300, 200, 400, 30);
        textFname.setFont(new Font("Raleway", Font.BOLD, 14));
        add(textFname);

        JLabel gender = new JLabel("Gender :");
        gender.setBounds(100, 250, 200, 30);
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        add(gender);
        male = new JRadioButton("Male");
        male.setBounds(300, 250, 80, 30);
        male.setFont(new Font("Raleway", Font.BOLD, 14));
        male.setBackground(new Color(176, 224, 165));
        add(male);
        female = new JRadioButton("Female");
        female.setBounds(450, 250, 90, 30);
        female.setFont(new Font("Raleway", Font.BOLD, 14));
        female.setBackground(new Color(176, 224, 165));
        add(female);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(male);
        buttonGroup.add(female);

        JLabel dob = new JLabel("Date of Birth :");
        dob.setBounds(100, 300, 200, 30);
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        add(dob);
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 300, 400, 30);
        dateChooser.setForeground(new Color(105, 105, 105));
        add(dateChooser);

        JLabel email = new JLabel("Email address :");
        email.setBounds(100, 350, 200, 30);
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        add(email);
        textEmail = new JTextField();
        textEmail.setBounds(300, 350, 400, 30);
        textEmail.setFont(new Font("Raleway", Font.BOLD, 14));
        add(textEmail);

        JLabel ms = new JLabel("Maritial Status :");
        ms.setBounds(100, 400, 200, 30);
        ms.setFont(new Font("Raleway", Font.BOLD, 20));
        add(ms);
        m = new JRadioButton("Married");
        m.setBounds(300, 400, 100, 30);
        m.setFont(new Font("Raleway", Font.BOLD, 14));
        m.setBackground(new Color(176, 224, 165));
        add(m);
        u = new JRadioButton("Unmarried");
        u.setBounds(450, 400, 100, 30);
        u.setFont(new Font("Raleway", Font.BOLD, 14));
        u.setBackground(new Color(176, 224, 165));
        add(u);
        o = new JRadioButton("Other");
        o.setBounds(635, 400, 100, 30);
        o.setFont(new Font("Raleway", Font.BOLD, 14));
        o.setBackground(new Color(176, 224, 165));
        add(o);
        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(m);
        buttonGroup1.add(u);
        buttonGroup1.add(o);

        JLabel add = new JLabel("Address :");
        add.setBounds(100, 450, 200, 30);
        add.setFont(new Font("Raleway", Font.BOLD, 20));
        add(add);
        textAdd = new JTextField();
        textAdd.setBounds(300, 450, 400, 30);
        textAdd.setFont(new Font("Raleway", Font.BOLD, 14));
        add(textAdd);

        JLabel city = new JLabel("City :");
        city.setBounds(100, 500, 200, 30);
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        add(city);
        textCity = new JTextField();
        textCity.setBounds(300, 500, 400, 30);
        textCity.setFont(new Font("Raleway", Font.BOLD, 14));
        add(textCity);

        JLabel pc = new JLabel("Pin Code :");
        pc.setBounds(100, 550, 200, 30);
        pc.setFont(new Font("Raleway", Font.BOLD, 20));
        add(pc);
        textPin = new JTextField();
        textPin.setBounds(300, 550, 400, 30);
        textPin.setFont(new Font("Raleway", Font.BOLD, 14));
        add(textPin);

        JLabel state = new JLabel("State :");
        state.setBounds(100, 600, 200, 30);
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        add(state);
        textState = new JTextField();
        textState.setBounds(300, 600, 400, 30);
        textState.setFont(new Font("Raleway", Font.BOLD, 14));
        add(textState);

        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground(Color.black);
        next.setForeground(Color.white);
        next.setBounds(620, 645, 80, 30);  // 👈 Button upar la diya
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(176, 224, 165));
        //setUndecorated(true);
        setLayout(null);
        setSize(850, 720);
        setLocation(270, 5);
        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {

        String formno = first;
        String name = textName.getText();
        String fname =  textFname.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = null;
        if(male.isSelected()) {
            gender = "Male";
        }else if (female.isSelected()) {
            gender = "Female";
        }

        String email = textEmail.getText();

        String marital = null;
        if (m.isSelected()) {
            marital = "Married";
        } else if (u.isSelected()) {
            marital = "Unmarried";
        } else if (o.isSelected()) {
            marital = "Other";
        }

        String address = textAdd.getText();
        String city = textCity.getText();
        String pincode = textPin.getText();
        String state = textState.getText();

        try{
            if (textName.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields.");
            }else {
                Conn con1 = new Conn();  //object create of Conn class
                String q = "insert into signup values('"+formno+"', '"+name+"', '"+fname+"', '"+dob+"', '"+gender+"', '"+email+"', '"+marital+"', '"+address+"', '"+city+"', '"+pincode+"', '"+state+"')";
                con1.s.executeUpdate(q);
                new Signup2(formno);
                setVisible(false);
            }
        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignupOne();  //object
    }
}

