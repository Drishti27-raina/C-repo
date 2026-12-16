import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Date;

import javax.swing.*;

public class Fastcash extends JFrame implements ActionListener {
    JButton _100, _500, _1000, _2000, _5000, _10000, back;
    String pinno;

    Fastcash(String pinno) {
        this.pinno = pinno;
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Select Withdrawl Amount");
        text.setBounds(210, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        _100 = new JButton("RS 100");
        _100.setBounds(170, 415, 150, 30);
        _100.addActionListener(this);
        image.add(_100);

        _500 = new JButton(" RS 500");
        _500.setBounds(355, 415, 150, 30);
        _500.addActionListener(this);
        image.add(_500);

        _1000 = new JButton("RS 1000");
        _1000.setBounds(170, 450, 150, 30);
        _1000.addActionListener(this);
        image.add(_1000);

        _2000 = new JButton("RS 2000");
        _2000.setBounds(355, 450, 150, 30);
        _2000.addActionListener(this);
        image.add(_2000);

        _5000 = new JButton("RS 5000");
        _5000.setBounds(170, 485, 150, 30);
        _5000.addActionListener(this);
        image.add(_5000);

        _10000 = new JButton("RS 10000");
        _10000.setBounds(355, 485, 150, 30);
        _10000.addActionListener(this);
        image.add(_10000);

        back = new JButton("BACK");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);// set visible should always be written in end
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinno).setVisible(true);
        } else {
            String amount = ((JButton) ae.getSource()).getText().substring(3);// we type casted jbutton because it
                                                                              // returns object and get text will not
                                                                              // work
            // also we dont want RS in 500 so started from 3
            try {
                Conn conn = new Conn();
                String query1 = "select * from bank where pin = ?";
                PreparedStatement pst1 = conn.c.prepareStatement(query1);
                pst1.setString(1, pinno);
                ResultSet rs = pst1.executeQuery();
                double balance = 0;
                while (rs.next()) {
                    if (rs.getString("type").equals("Deposit")) {
                        balance += Double.parseDouble(rs.getString("amount"));// parsedouble converts string to double

                    } else {
                        balance -= Double.parseDouble(rs.getString("amount"));

                    }
                }
                if (balance < Double.parseDouble(amount)) {
                    JOptionPane.showMessageDialog(null,
                            "Insufficient Withdrawl amount :Your current balance is: RS " + balance);
                    return;

                }
                Date date = new Date();
                String query2 = "insert into bank values(?,?,?,?)";

                PreparedStatement pst2 = conn.c.prepareStatement(query2);

                pst2.setString(1, pinno);
                pst2.setString(2, date.toString());
                pst2.setString(3, "Withdraw");
                pst2.setString(4, amount);

                pst2.executeUpdate();
                JOptionPane.showMessageDialog(null, "RS " + amount + " debited successfuly");

                setVisible(false);
                new Transactions(pinno).setVisible(true);

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        new Fastcash("");
    }
}
