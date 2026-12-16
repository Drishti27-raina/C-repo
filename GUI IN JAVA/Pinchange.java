import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Pinchange extends JFrame implements ActionListener{
      JPasswordField newpin,repin;
        JButton btn1,btn2;
        String pinno;

    Pinchange(String pinno){
        this.pinno=pinno;



     setLayout(null);
     ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
       Image i2= i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
       ImageIcon i3=new ImageIcon(i2);
       JLabel image=new JLabel(i3);
       image.setBounds(0, 0, 900, 900);
       add(image);


       JLabel text=new JLabel("CHANGE YOUR PIN ");
       text.setBounds(250,280,500,35);
       text.setForeground(Color.WHITE);
       text.setFont(new Font("System",Font.BOLD,16));
       image.add(text);

       

       JLabel text2=new JLabel("NEW PIN :");
       text2.setBounds(165,320,180,25);
       text2.setForeground(Color.WHITE);
       text2.setFont(new Font("System",Font.BOLD,16));
       image.add(text2);

        newpin=new JPasswordField();
       newpin.setFont(new Font("Raleway",Font.BOLD,25));
       newpin.setBounds(330,320,180,25);
       image.add(newpin);

       JLabel text3=new JLabel("RE-ENTER NEW PIN :");
       text3.setBounds(165,360,180,25);
       text3.setForeground(Color.WHITE);
       text3.setFont(new Font("System",Font.BOLD,16));
       image.add(text3);

       repin=new JPasswordField();
       repin.setFont(new Font("Raleway",Font.BOLD,25));
       repin.setBounds(330,360,180,25);
       image.add(repin);


       btn1=new JButton("CHANGE");
       btn1.setBounds(355,485,150,25);
       btn1.addActionListener(this);
       image.add(btn1);


       btn2=new JButton("BACK");
       btn2.setBounds(355,520,150,30);
       btn2.addActionListener(this);
       image.add(btn2);


       setSize(900,900);
       setLocation(300,0);
       setUndecorated(true);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setVisible(true);//set visible should always be written in end
    }
    public void actionPerformed(ActionEvent ae)
    { if(ae.getSource()==btn1){
        try{
            String npin =new String(newpin.getPassword());//gettext is deprecated for password

            String rpin= new String(repin.getPassword()) ;

            if(npin.equals("")||rpin.equals("")){
                JOptionPane.showMessageDialog(null, "Pinfield cannot be empty");
                return;
            }
            if(!npin.matches("[0-9]{4}")){
                JOptionPane.showMessageDialog(null,"PIN must be exactly 4 digits");
                return;
             }
            if(!npin.equals(rpin)){
                JOptionPane.showMessageDialog(null, "Pin does not match");
                return;
            }
            Conn conn=new Conn();
            
            String query1="update bank set pin = '"+npin+"' where pin='"+pinno+"'";
            String query2="update signupthree set pin = '"+npin+"' where pin='"+pinno+"'";
            String query3="update login set pin = '"+npin+"' where pin='"+pinno+"'";
            conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
            conn.s.executeUpdate(query3);

            JOptionPane.showMessageDialog(null, "PIN changed successfully");

            setVisible(false);
            new Transactions(npin).setVisible(true);


        }
        catch(Exception e){
            System.out.println(e);
        }
    }
      else{
        setVisible(false);
        new Transactions(pinno).setVisible(true);
      }
}

    public static void main(String[] args){
       new Pinchange("").setVisible(true);
    }
}

