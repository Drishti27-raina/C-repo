import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import java.util.*; //for date
import java.sql.PreparedStatement; // <-- Add this for PreparedStaement//why not.* becz date exist in both util and sql it will give ambiguity 
import java.sql.ResultSet;

public class Withdrawl extends JFrame implements ActionListener {
    JButton withdraw, back;
    JTextField amount;
    String pinno;

    Withdrawl(String pinno) {
        this.pinno = pinno;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setBounds(170, 300, 400, 20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        amount = new JTextField();
        amount.setBounds(170, 350, 320, 25);
        amount.setFont(new Font("Raleway", Font.BOLD, 16));
        amount.setForeground(Color.BLACK);
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355, 485, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true); // it removes amove white line for frame title
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String amt = amount.getText().trim();
            Date date = new Date();
            if (amt.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
            }

            else {
                try {
                    // Converts String input to a number to block non-numeric text and check if <=0
                    double withdrawAmount = Double.parseDouble(amt);
                    if (withdrawAmount <= 0) {
                        JOptionPane.showMessageDialog(null, "Please enter an amount greater than 0");
                        return;
                    }

                    Conn conn = new Conn();
                    // Fetch all past transactions for this PIN to calculate current balance
                    String query1 = "SELECT * FROM bank WHERE pin = ?";
                    PreparedStatement pst1 = conn.c.prepareStatement(query1);
                    pst1.setString(1, pinno);
                    ResultSet rs = pst1.executeQuery();
                    double balance = 0;
                    while (rs.next()) {
                        if (rs.getString("type").equals("Deposit")) {
                            balance += Double.parseDouble(rs.getString("amount"));
                        } else {
                            balance -= Double.parseDouble(rs.getString("amount"));
                        }
                    }

                    // Check if withdrawal exceeds current balance
                    if (withdrawAmount > balance) {
                        JOptionPane.showMessageDialog(null,
                                "Insufficient Balance! Your current balance is Rs " + balance);
                        return;
                    }
                    String query2 = "insert into bank values(?,?,?,?)";

                    PreparedStatement pst2 = conn.c.prepareStatement(query2);

                    pst2.setString(1, pinno);
                    pst2.setString(2, date.toString());
                    pst2.setString(3, "Withdraw");
                    pst2.setString(4, amt);

                    pst2.executeUpdate();
                    JOptionPane.showMessageDialog(null, "RS " + amt + " Withdrawn Successfully");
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
        new Withdrawl("");
    }
}
