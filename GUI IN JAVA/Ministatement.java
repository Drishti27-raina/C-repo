
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class Ministatement extends JFrame implements ActionListener {

    String pinno;

    Ministatement(String pinno) {
        this.pinno = pinno;

        setLayout(null);
        setTitle("Mini Statement");

        Color bg = new Color(14, 14, 17);
        Color panelColor = new Color(24, 24, 28);
        Color gold = new Color(212, 175, 55);

        JLabel bankTitle = new JLabel("CHILDREN BANK ");
        bankTitle.setFont(new Font("Arial", Font.BOLD, 22));
        bankTitle.setForeground(gold);
        bankTitle.setBounds(100, 20, 250, 30);
        add(bankTitle);

        // ACCOUNT DETAILS PANEL

        JPanel accountPanel = new JPanel();
        accountPanel.setLayout(null);
        accountPanel.setBackground(panelColor);
        accountPanel.setBounds(20, 70, 360, 60);
        add(accountPanel);

        JLabel card = new JLabel();
        card.setBounds(15, 15, 330, 30);
        card.setForeground(new Color(240, 215, 140));
        card.setFont(new Font("Arial", Font.BOLD, 14));
        accountPanel.add(card);

        // TRANSACTION HISTORY PANEL

        JPanel transactionPanel = new JPanel();
        transactionPanel.setLayout(null);
        transactionPanel.setBackground(panelColor);
        transactionPanel.setBounds(20, 145, 360, 240);
        add(transactionPanel);

        String column[] = {"Date", "Type", "Amount"};

        DefaultTableModel model = new DefaultTableModel(column, 0);

        JTable table = new JTable(model);

        table.setBackground(panelColor);
        table.setForeground(new Color(224, 224, 224));
        table.setGridColor(Color.GRAY);
        table.setRowHeight(25);//25 cells or pixels

        table.getTableHeader().setBackground(gold);
        table.getTableHeader().setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 10, 340, 220);
        transactionPanel.add(scrollPane);

        // BALANCE PANEL

        JPanel balancePanel = new JPanel();
        balancePanel.setLayout(null);
        balancePanel.setBackground(panelColor);
        balancePanel.setBounds(20, 400, 360, 55);
        add(balancePanel);

        JLabel bal = new JLabel();
        bal.setBounds(15, 10, 330, 35);
        bal.setForeground(new Color(80, 200, 120));
        bal.setFont(new Font("Arial", Font.BOLD, 15));
        balancePanel.add(bal);

        // FETCH CARD NUMBER

        try {
            Conn conn = new Conn();

            String query1 = "select * from login where pin = ?";
            PreparedStatement pst1 = conn.c.prepareStatement(query1);
            pst1.setString(1, pinno);

            ResultSet rs = pst1.executeQuery();

            if (rs.next()) {
                card.setText("Card Number : " +
                        rs.getString("cardno").substring(0, 4) +
                        "-XXXX-XXXX-" +
                        rs.getString("cardno").substring(12));
            } else {
                card.setText("Card Number not found");
            }

            conn.c.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        // FETCH TRANSACTIONS AND CALCULATE BALANCE

        try {
            Conn conn = new Conn();

            double balance = 0;

            String query2 = "select * from bank where pin = ?";
            PreparedStatement pst2 = conn.c.prepareStatement(query2);
            pst2.setString(1, pinno);

            ResultSet rs = pst2.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("date"),
                    rs.getString("type"),
                    rs.getString("amount")
                });

                if (rs.getString("type").equals("Deposit")) {
                    balance += Double.parseDouble(rs.getString("amount"));
                } else {
                    balance -= Double.parseDouble(rs.getString("amount"));
                }
            }

            bal.setText("Your Current Balance : Rs. " + balance);

            conn.c.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        setSize(400, 520);
        setLocation(20, 20);
        getContentPane().setBackground(bg);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

    }

    public static void main(String[] args) {
        new Ministatement("");
    }
}
