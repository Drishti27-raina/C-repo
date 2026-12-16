
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Closeaccount extends JFrame implements ActionListener{

    JButton close,back;
    String pinno;
    JLabel cardLabel,balanceLabel;

    Closeaccount(String pinno){
        this.pinno=pinno;

        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel heading=new JLabel("CLOSE YOUR ACCOUNT");
        heading.setBounds(220,290,500,35);
        heading.setForeground(Color.YELLOW);
        heading.setFont(new Font("System",Font.BOLD,18));
        image.add(heading);

        JLabel card=new JLabel("CARD NUMBER :");
        card.setBounds(165,325,180,25);
        card.setForeground(Color.WHITE);
        card.setFont(new Font("System",Font.BOLD,15));
        image.add(card);

        cardLabel=new JLabel();
        cardLabel.setBounds(350,325,300,25);
        cardLabel.setForeground(Color.WHITE);
        cardLabel.setFont(new Font("System",Font.BOLD,15));
        image.add(cardLabel);

        JLabel balance=new JLabel("CURRENT BALANCE :");
        balance.setBounds(165,370,180,25);
        balance.setForeground(Color.WHITE);
        balance.setFont(new Font("System",Font.BOLD,15));
        image.add(balance);

        balanceLabel=new JLabel();
        balanceLabel.setBounds(350,370,250,25);
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setFont(new Font("System",Font.BOLD,15));
        image.add(balanceLabel);

        JLabel warning=new JLabel("DO YOU WANT TO CLOSE YOUR ACCOUNT?");
        warning.setBounds(170,420,500,30);
        warning.setForeground(Color.RED);
        warning.setFont(new Font("System",Font.BOLD,14));
        image.add(warning);

        close=new JButton("CLOSE ACCOUNT");
        close.setBounds(355,485,170,30);
        close.setBackground(Color.BLACK);
        close.addActionListener(this);
        image.add(close);

        back=new JButton("BACK");
        back.setBounds(355,525,170,30);
        back.addActionListener(this);
        image.add(back);

        loadAccountDetails();

        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    //Load account details
    public void loadAccountDetails(){

        try{
            Conn conn=new Conn();

            String query="select * from login where pin = '"+pinno+"'";
            ResultSet rs=conn.s.executeQuery(query);

            if(rs.next()){
                cardLabel.setText(rs.getString("cardno"));
            }
            else{
                cardLabel.setText("Account not found");
                close.setEnabled(false);//now close btn is not visible
                conn.c.close();//and connection closes
                return;
            }

            double balance=0;

            String query2="select * from bank where pin = '"+pinno+"'";
            ResultSet rs2=conn.s.executeQuery(query2);

            while(rs2.next()){
                if(rs2.getString("type").equals("Deposit")){
                    balance+=Double.parseDouble(rs2.getString("amount"));
                }
                else{
                    balance-=Double.parseDouble(rs2.getString("amount"));
                }
            }

            balanceLabel.setText("Rs. "+balance);

            conn.c.close();

        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource()==close){

            int confirm=JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to close your account?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
            );

            if(confirm==JOptionPane.YES_OPTION){

                try{
                    Conn conn=new Conn();

                    //Check current balance
                    double balance=0;

                    String query1="select * from bank where pin = '"+pinno+"'";
                    ResultSet rs=conn.s.executeQuery(query1);

                    while(rs.next()){
                        if(rs.getString("type").equals("Deposit")){
                            balance+=Double.parseDouble(rs.getString("amount"));
                        }
                        else{
                            balance-=Double.parseDouble(rs.getString("amount"));
                        }
                    }

                    if(Math.abs(balance)>0.001){
                        JOptionPane.showMessageDialog(null,"Please clear your remaining balance before closing your account.");
                        conn.c.close();
                        return;
                    }

                    //Update account status
                    String query2="update signupthree set status = 'Closed' where pin = '"+pinno+"'";
                    conn.s.executeUpdate(query2);

                    //Delete login details
                    String query3="delete from login where pin = '"+pinno+"'";
                    conn.s.executeUpdate(query3);

                    JOptionPane.showMessageDialog(null,"Your account has been closed successfully!");

                    conn.c.close();

                    setVisible(false);
                    new Login().setVisible(true);

                }
                catch(Exception e){
                    System.out.println(e);
                }
            }
        }
        else if(ae.getSource()==back){
            setVisible(false);
            new Transactions(pinno).setVisible(true);
        }
    }

    public static void main(String[] args){
        new Closeaccount("");
    }
}
