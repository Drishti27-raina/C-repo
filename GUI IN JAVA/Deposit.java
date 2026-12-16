import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.util.*; //for date

public class Deposit extends JFrame implements ActionListener {
    JButton deposit, back;
    JTextField amount;
    String pinno;

    Deposit(String pinno) {
        this.pinno = pinno;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setBounds(170, 300, 400, 20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        amount = new JTextField();
        amount.setBounds(170, 350, 320, 25);
        amount.setFont(new Font("Raleway", Font.BOLD, 16));
        amount.setForeground(Color.BLACK);
        image.add(amount);

        deposit = new JButton("Deposit");
        deposit.setBounds(355, 485, 150, 30);
        deposit.addActionListener(this);
        image.add(deposit);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        // setUndecorated(true); //it removes amove white line for frame title
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == deposit) {
            String amt = amount.getText().trim();
            Date date = new Date();
            if (amt.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit");
            } else {
                try {
                    // Converts String input to a number to block non-numeric text and check if > 0
                    double depositAmount = Double.parseDouble(amt);
                    if (depositAmount <= 0) {
                        JOptionPane.showMessageDialog(null, "Please enter an amount greater than 0");
                        return;
                    }

                    Conn conn = new Conn();

                    String query = "insert into bank values(?,?,?,?)";

                    PreparedStatement pst = conn.c.prepareStatement(query);

                    pst.setString(1, pinno);
                    pst.setString(2, date.toString());
                    pst.setString(3, "Deposit");
                    pst.setString(4, amt);

                    pst.executeUpdate();
                    JOptionPane.showMessageDialog(null, "RS " + amt + " Deposited Successfully");
                    setVisible(false);
                    new Transactions(pinno).setVisible(true);

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid numeric amount");
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinno).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Deposit("");
    }
}
