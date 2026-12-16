import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import java.awt.*;

public class BalanceEnquiry extends JFrame implements ActionListener {
    JButton back;
    String pinno;

    BalanceEnquiry(String pinno) {
        this.pinno = pinno;
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        back = new JButton("BACK");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        // we waant as the frame opens balance opens wwithout any btn click so we did it
        // inside constructor
        double balance = 0;

        try {
            Conn conn = new Conn();

            String query = "select * from bank where pin = ?";

            PreparedStatement pst = conn.c.prepareStatement(query);

            pst.setString(1, pinno);

            ResultSet rs = pst.executeQuery();
            // only for select

            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Double.parseDouble(rs.getString("amount"));// parsedouble converts string to double

                } else {
                    balance -= Double.parseDouble(rs.getString("amount"));

                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        JLabel text = new JLabel("Your current account balance is RS : " + balance);
        text.setForeground(Color.WHITE);
        text.setBounds(170, 300, 400, 30);
        image.add(text);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);// set visible should always be written in end
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinno).setVisible(true);
        }

    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}
