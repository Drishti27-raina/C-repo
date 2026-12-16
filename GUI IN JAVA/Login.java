
import javax.swing.*; // javax means java extended version//modern gui features jframe,jlabel etc
import java.awt.*; // color,font,image,actionlistener //.* (wildcard) import only files of awt not its subpackage files
import java.awt.event.*;//subpackage inside awt
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton login, clear, signup;
    JTextField cardTextField;
    JPasswordField pinTextField;

    Login() {

        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        Color bgCharcoal = new Color(24, 24, 27);
        Color offWhite = new Color(244, 244, 245);
        Color accentGold = new Color(245, 158, 11);
        Color slateBtn = new Color(51, 65, 85);

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("icons/logo.jpg"));

        Image i2 = i1.getImage().getScaledInstance(
                100, 100, Image.SCALE_DEFAULT);//use scaledefault for normal quality of image

        ImageIcon i3 = new ImageIcon(i2);//jlabel does not accept image object only image icon object

        JLabel label = new JLabel(i3);
        label.setBounds(70, 10, 100, 100);
        add(label);

        JLabel text = new JLabel("Welcome to ATM");
        text.setBounds(200, 40, 400, 40);
        text.setFont(new Font("Osward", Font.BOLD, 38));//Font(name,style,size)
        text.setForeground(accentGold);
        add(text);

        JLabel card = new JLabel("Card No. :");
        card.setBounds(120, 150, 150, 40);
        card.setFont(new Font("Raleway",Font.BOLD,28));
        card.setForeground(offWhite);
        add(card);

        cardTextField = new JTextField();
        cardTextField.setBounds(300, 150, 250, 30);
        cardTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(cardTextField);

        JLabel pin = new JLabel("PIN :");
        pin.setBounds(120, 220, 250, 40);
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setForeground(offWhite);
        add(pin);

        pinTextField = new JPasswordField();
        pinTextField.setBounds(300, 220, 250, 30);
        add(pinTextField);

        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.setBackground(accentGold);
        login.setForeground(bgCharcoal);
        login.setFont(new Font("Raleway", Font.BOLD, 13));
        login.setOpaque(true); //default trasparent in mac so no background color appears
        login.setBorderPainted(false); //default white border appears
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(slateBtn);
        clear.setForeground(offWhite);
        clear.setFont(new Font("Raleway", Font.BOLD, 13));
        clear.setOpaque(true);
        clear.setBorderPainted(false);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 230, 30);
        signup.setBackground(slateBtn);
        signup.setForeground(offWhite);
        signup.setFont(new Font("Raleway", Font.BOLD, 13));
        signup.setOpaque(true);
        signup.setBorderPainted(false);
        signup.addActionListener(this);
        add(signup); //internally getContentpane.add(signup)or .setBackground

        getContentPane().setBackground(bgCharcoal);//getcontentpane returns actual are where content reside inside frame like canvas inside frame
        setSize(800, 480);
        setLocation(350, 200);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == login) {
            //getSource returns object and getActioCommand returns string

            String cardnumber = cardTextField.getText().trim();
            String pin = new String(pinTextField.getPassword());

            // Card Number Validation

            if (cardnumber.equals("")) {
                JOptionPane.showMessageDialog(null,  //null if we dont want to specify parent componet to use default message box
                        "Please enter your Card Number");
                return;
            }

            if (!cardnumber.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(null,
                        "Card Number must contain only digits");
                return;
            }

            if (!cardnumber.matches("[0-9]{16}")) {
                JOptionPane.showMessageDialog(null,
                        "Card Number must be exactly 16 digits");
                return;
            }

            // PIN Validation

            if (pin.equals("")) {
                JOptionPane.showMessageDialog(null,
                        "Please enter your PIN");
                return;
            }

            if (!pin.matches("[0-9]{4}")) {
                JOptionPane.showMessageDialog(null,
                        "PIN must contain exactly 4 digits");
                return;
            }

            
            
            //sqlconnection
            Conn conn = new Conn();
           String query = "select * from login where cardno = ? and pin = ?";

        try {
                PreparedStatement pst = conn.c.prepareStatement(query);// in prepared statement We write the SQL query using ? placeholders and pass values separately.
//whereas in statement. We write the SQL query and directly join Java variables into it. '"+variable+"'
                  pst.setString(1, cardnumber);
                  pst.setString(2, pin);

                 ResultSet rs = pst.executeQuery(); //returns a resultset object that contains data produced by query

            if (rs.next()) {
            setVisible(false);
            new Transactions(pin).setVisible(true);
             } 
            else {
            JOptionPane.showMessageDialog(null, "Incorrect card number or pin");
              }
            }
        catch(Exception i ){
                System.out.println(i);}}


            

        else if (e.getSource() == clear) {

            cardTextField.setText("");
            pinTextField.setText("");

        }

        else if (e.getSource() == signup) {

            setVisible(false);//CLOSES CURRENT WINDOW OPENS SIGNUP BY CALLING ITS CONSTRUCTOR CREATING OBJECT
            new Signupone().setVisible(true);

        }
    }

    public static void main(String[] args) {

        new Login();

    }
}
