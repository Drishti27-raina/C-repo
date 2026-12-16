import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.util.*;

public class Signupthree extends JFrame implements ActionListener {
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;

    Signupthree(String formno) {
        this.formno = formno;
        setLayout(null);

        Color bgLight = new Color(218, 226, 238);
        Color deepNavy = new Color(20, 33, 61);
        Color mutedSlate = new Color(92, 107, 130);

        JLabel li = new JLabel("Page 3 : Account Details");
        li.setFont(new Font("Raleway", Font.BOLD, 22));
        li.setForeground(deepNavy);
        li.setBounds(280, 40, 400, 40);
        add(li);

        JLabel type = new JLabel("Account Type");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setForeground(deepNavy);
        type.setBounds(100, 140, 200, 30);
        add(type);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Arial", Font.BOLD, 16));
        r1.setBackground(bgLight);
        r1.setForeground(deepNavy);
        r1.setBounds(100, 180, 250, 20);
        add(r1);

        r2 = new JRadioButton("Recurring Account");
        r2.setFont(new Font("Arial", Font.BOLD, 16));
        r2.setBackground(bgLight);
        r2.setForeground(deepNavy);
        r2.setBounds(350, 180, 250, 20);
        add(r2);

        r3 = new JRadioButton("Fixed deposit Account");
        r3.setFont(new Font("Arial", Font.BOLD, 16));
        r3.setBackground(bgLight);
        r3.setForeground(deepNavy);
        r3.setBounds(100, 220, 250, 20);
        add(r3);

        r4 = new JRadioButton("Current Account");
        r4.setFont(new Font("Arial", Font.BOLD, 16));
        r4.setBackground(bgLight);
        r4.setForeground(deepNavy);
        r4.setBounds(350, 220, 250, 20);
        add(r4);

        ButtonGroup b1 = new ButtonGroup();
        b1.add(r1);
        b1.add(r2);
        b1.add(r3);
        b1.add(r4);

        JLabel card = new JLabel("Card Number");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setForeground(deepNavy);
        card.setBounds(100, 300, 200, 30);
        add(card);

        JLabel number = new JLabel("XXXX-XXXX-XXXX-4156");
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setForeground(deepNavy);
        number.setBounds(330, 300, 300, 30);
        add(number);

        JLabel detail = new JLabel("Your 16-digit card number");
        detail.setFont(new Font("Raleway", Font.BOLD, 15));
        detail.setBounds(100, 318, 300, 30);
        detail.setForeground(mutedSlate);
        add(detail);

        JLabel pin = new JLabel("PIN :");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setForeground(deepNavy);
        pin.setBounds(100, 370, 200, 30);
        add(pin);

        JLabel pdetail = new JLabel("Your 4-digit PIN ");
        pdetail.setFont(new Font("Raleway", Font.BOLD, 15));
        pdetail.setBounds(100, 388, 300, 30);
        pdetail.setForeground(mutedSlate);
        add(pdetail);

        JLabel pnumber = new JLabel("XXXX");
        pnumber.setFont(new Font("Raleway", Font.BOLD, 22));
        pnumber.setForeground(deepNavy);
        pnumber.setBounds(330, 370, 300, 30);
        add(pnumber);

        JLabel services = new JLabel("Services Required");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setForeground(deepNavy);
        services.setBounds(100, 450, 250, 30);
        add(services);

        c1 = new JCheckBox("ATM Card");
        c1.setFont(new Font("Arial", Font.BOLD, 16));
        c1.setBackground(bgLight);
        c1.setForeground(deepNavy);
        c1.setBounds(100, 500, 200, 30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Arial", Font.BOLD, 16));
        c2.setBackground(bgLight);
        c2.setForeground(deepNavy);
        c2.setBounds(350, 500, 200, 30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Arial", Font.BOLD, 16));
        c3.setBackground(bgLight);
        c3.setForeground(deepNavy);
        c3.setBounds(100, 550, 200, 30);
        add(c3);

        c4 = new JCheckBox("Email & SMS alerts");
        c4.setFont(new Font("Arial", Font.BOLD, 16));
        c4.setBackground(bgLight);
        c4.setForeground(deepNavy);
        c4.setBounds(350, 550, 200, 30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setFont(new Font("Arial", Font.BOLD, 16));
        c5.setBackground(bgLight);
        c5.setForeground(deepNavy);
        c5.setBounds(100, 600, 200, 30);
        add(c5);

        c6 = new JCheckBox("E-statement");
        c6.setFont(new Font("Arial", Font.BOLD, 16));
        c6.setBackground(bgLight);
        c6.setForeground(deepNavy);
        c6.setBounds(350, 600, 200, 30);
        add(c6);

        c7 = new JCheckBox("I HEREBY DECLARE THAT THE ABOVE ENTERED DETAILS ARE CORRECT TO THE BEST OF MY KNOWLEDGE");
        c7.setFont(new Font("Arial", Font.BOLD, 12));
        c7.setBackground(bgLight);
        c7.setForeground(deepNavy);
        c7.setBounds(100, 680, 700, 30);
        add(c7);

        submit = new JButton("Submit");
        submit.setBackground(deepNavy);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBounds(250, 720, 100, 30);
        submit.setOpaque(true);
        submit.setBorderPainted(false);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBackground(mutedSlate);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setBounds(420, 720, 100, 30);
        cancel.setOpaque(true);
        cancel.setBorderPainted(false);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(bgLight);
        setSize(850, 820);
        setLocation(350, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String acc_type = null;
            if (r1.isSelected()) {
                acc_type = "Saving Account";
            } else if (r2.isSelected()) {
                acc_type = "Recurring Account";
            } else if (r3.isSelected()) {
                acc_type = "Fixed Deposit";
            } else if (r4.isSelected()) {
                acc_type = "Current Account";
            }

            Random random = new Random();
            String cardno = "" + (Math.abs(random.nextLong() % 900000000L) + 2512010000000000L); //set account no with 25120107 as initial char
            String pinno = "" + (random.nextInt(9000) + 1000);//generate pin from 0 to 8999 and 1000 adde to give from 1000 to 9999

            String facility = "";
            if (c1.isSelected()) {
                facility = facility + " ATM card"; //it is multiselection checkbox so we connected them all in a string
            }
            if (c2.isSelected()) {
                facility = facility + " Internet Banking";
            }
            if (c3.isSelected()) {
                facility = facility + " Mobile Banking";
            }
            if (c4.isSelected()) {
                facility = facility + " Email & SMS alerts";
            }
            if (c5.isSelected()) {
                facility = facility + " Cheque Book";
            }
            if (c6.isSelected()) {
                facility = facility + " E-statement";
            }

            //connecting with database since database is external entity so exception may occur so always try catch
            try {
                //validation
                if (acc_type == null) {
                    JOptionPane.showMessageDialog(null, "Account type is required");
                } else if (!c7.isSelected()) {
                    JOptionPane.showMessageDialog(null, "Confirmition is required");
                } else {
                    
                    Conn conn = new Conn();

                    String query1 = "INSERT INTO signupthree (formno, account_type, cardno, pin, facility) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement ps1 = conn.c.prepareStatement(query1);
                    ps1.setString(1, formno);
                    ps1.setString(2, acc_type);
                    ps1.setString(3, cardno);
                    ps1.setString(4, pinno);
                    ps1.setString(5, facility);
                    ps1.executeUpdate();

                    String query2 = "INSERT INTO login (formno, cardno, pin) VALUES (?, ?, ?)";
                    PreparedStatement ps2 = conn.c.prepareStatement(query2);
                    ps2.setString(1, formno);
                    ps2.setString(2, cardno);
                    ps2.setString(3, pinno);
                    ps2.executeUpdate();

                    JTextArea textArea = new JTextArea("Card number: " + cardno + "\nPin: " + pinno);
                    textArea.setEditable(false);
                    textArea.setOpaque(false);
                    textArea.setFont(new Font("Raleway", Font.BOLD, 14));
                    JOptionPane.showMessageDialog(null, textArea);

                    setVisible(false);
                    new Deposit(pinno).setVisible(true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Signupthree("");
    }
}
