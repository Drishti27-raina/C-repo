

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.PreparedStatement;

public class Signuptwo extends JFrame implements ActionListener {

    JComboBox <String> religion,category,income,educationq,occupation;

    JTextField  panTextField, aadharTextField;

    JButton next;

    JRadioButton  syes, sno, eyes,eno;
    String formno;

    

    Signuptwo(String formno) {
        this.formno=formno;

        setLayout(null); // by default border layout on which setbounds does not work

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        Color bgLight = new Color(218, 226, 238);
        Color deepNavy = new Color(20, 33, 61);


        JLabel additionalDetails = new JLabel("Page 2 :   Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setForeground(deepNavy);
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);

        JLabel reli = new JLabel("Religion: ");
        reli.setFont(new Font("Raleway", Font.BOLD, 20));
        reli.setForeground(deepNavy);
        reli.setBounds(100, 140, 200, 30);
        add(reli);

        String valRelg[]={"Hindu","Muslim","Sikh","Christian","Others"};
        religion=new JComboBox<>(valRelg);
        religion.setBounds(300, 140, 400, 30);
        add(religion);


       

        JLabel catg = new JLabel("Category : ");
        catg.setFont(new Font("Raleway", Font.BOLD, 20));
        catg.setForeground(deepNavy);
        catg.setBounds(100, 190, 200, 30);
        add(catg);

        String valCatg[]={"General","OBC","SC","ST","Others"};
        category=new JComboBox<>(valCatg);
        category.setBounds(300, 190, 400, 30);
        add(category);


        JLabel inc = new JLabel("Income : ");
        inc.setFont(new Font("Raleway", Font.BOLD, 20));
        inc.setForeground(deepNavy);
        inc.setBounds(100, 240, 200, 30);
        add(inc);


        String valIcm[]={"NULL","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000"};
        income=new JComboBox<>(valIcm);
        income.setBounds(300, 240, 400, 30);
        add(income);

       

        JLabel edu = new JLabel("Educational  : ");
        edu.setFont(new Font("Raleway", Font.BOLD, 20));
        edu.setForeground(deepNavy);
        edu.setBounds(100, 290, 200, 30);
        add(edu);
        JLabel quali = new JLabel("Qualification : ");
        quali.setFont(new Font("Raleway", Font.BOLD, 20));
        quali.setForeground(deepNavy);
        quali.setBounds(100, 315, 200, 30);
        add(quali);

        String valEdu[]={"Matriculation","Intermediate (12th)","Under-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
        educationq=new JComboBox<>(valEdu);
        educationq.setBounds(300, 315, 400, 30);
        add(educationq);

        JLabel occ = new JLabel("Occupation : ");
        occ.setFont(new Font("Raleway", Font.BOLD, 20));
        occ.setForeground(deepNavy);
        occ.setBounds(100, 390, 200, 30);
        add(occ);


        String valOcc[]={"Salaried","Self-employed","Business","Student","Retired","Others"};
        occupation=new JComboBox<>(valOcc);
        occupation.setBounds(300, 390, 400, 30);
        add(occupation);


        
        JLabel pan = new JLabel("PAN number : ");
        pan.setFont(new Font("Raleway", Font.BOLD, 20));
        pan.setForeground(deepNavy);
        pan.setBounds(100, 440, 200, 30);
        add(pan);

        panTextField = new JTextField();
        panTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        panTextField.setBounds(300, 440, 400, 30);
        add(panTextField);

        JLabel aadh = new JLabel("Aadhar Number : ");
        aadh.setFont(new Font("Raleway", Font.BOLD, 20));
        aadh.setForeground(deepNavy);
        aadh.setBounds(100, 490, 200, 30);
        add(aadh);

        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        aadharTextField.setBounds(300, 490, 400, 30);
        add(aadharTextField);

        JLabel citizen = new JLabel("Senior Citizen: ");
        citizen.setFont(new Font("Raleway", Font.BOLD, 20));
        citizen.setForeground(deepNavy);
        citizen.setBounds(100, 540, 200, 30);
        add(citizen);

        syes=new JRadioButton("YES");
        syes.setBounds(300,530,100,30);
        syes.setBackground(bgLight);
        add(syes);
        sno=new JRadioButton("No");
        sno.setBounds(400,530,100,30);
        sno.setBackground(bgLight);
        add(sno);

        ButtonGroup seniorgp=new ButtonGroup();
        seniorgp.add(syes);
        seniorgp.add(sno);



        JLabel pin = new JLabel("Exisiting Account : ");
        pin.setFont(new Font("Raleway", Font.BOLD, 20));
        pin.setForeground(deepNavy);
        pin.setBounds(100, 590, 200, 30);
        add(pin);

        eyes=new JRadioButton("YES");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(bgLight);
        add(eyes);
        eno=new JRadioButton("No");
        eno.setBounds(400,590,100,30);
        eno.setBackground(bgLight);
        add(eno);

        ButtonGroup accgp=new ButtonGroup();
        accgp.add(eyes);
        accgp.add(eno);



       

        next = new JButton("Next");
        next.setBackground(deepNavy);
        next.setForeground(Color.WHITE);
        next.setOpaque(true);
        next.setBorderPainted(false);

        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(bgLight);
        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        
        String Religion = (String)religion.getSelectedItem();//returns object so type cast
        String Category= (String)category.getSelectedItem();
        String Income= (String)income.getSelectedItem();//getselected for combobox
        String EduQuali= (String)educationq.getSelectedItem();
        String Occupation= (String)occupation.getSelectedItem();
        String PAN = panTextField.getText().trim();//gettext for textfield
        String Aadhar= aadharTextField.getText().trim();

        String SeniorCitizen = null;

        if (syes.isSelected()) {
            SeniorCitizen = "Yes";
        } else if (sno.isSelected()) {//isselected for radio
           SeniorCitizen = "No";
        } 
        
        String ExistingACC = null;

        if (eyes.isSelected()) {
            ExistingACC = "Yes";
        } else if (eno.isSelected()) {
            ExistingACC = "No";
        } 

    
        
        // VALIDATIONS
try{
        if (PAN.trim().equals("")) {
            JOptionPane.showMessageDialog(null, "PAN number is required");
            return;
        }
         if (!PAN.trim().toUpperCase().matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
        JOptionPane.showMessageDialog(null, "Please enter a valid 10-character PAN Number");
        return;
    }
    if (Aadhar.trim().equals("")) {
        JOptionPane.showMessageDialog(null, "Aadhar Number is required");
        return;
    }
    if (!Aadhar.trim().matches("[0-9]{12}")) {
        JOptionPane.showMessageDialog(null, "Please enter a valid 12-digit Aadhar Number");
        return;
    }
     if (SeniorCitizen == null) {
        JOptionPane.showMessageDialog(null, "Please select Senior Citizen status");
        return;
    }
    if (ExistingACC == null) {
        JOptionPane.showMessageDialog(null, "Please select Existing Account status");
        return;
    }
    

       
    JOptionPane.showMessageDialog(null,
                "All fields validated successfully!");

    
    Conn c = new Conn();

String query = "insert into signuptwo values(?,?,?,?,?,?,?,?,?,?)";

PreparedStatement pst = c.c.prepareStatement(query);

pst.setString(1, formno);
pst.setString(2, Religion);
pst.setString(3, Category);
pst.setString(4, Income);
pst.setString(5, EduQuali);
pst.setString(6, Occupation);
pst.setString(7, PAN);
pst.setString(8, Aadhar);
pst.setString(9, SeniorCitizen);
pst.setString(10, ExistingACC);

pst.executeUpdate();

    //Signupthree object
    setVisible(false);
    new Signupthree (formno).setVisible(true);


    
}
catch(Exception ae){
    System.out.println(ae);
}}

    public static void main(String[] args) {
        new Signuptwo("");//we passed empty string (no default constructor)becuause it takes form no from signup one
    }
}
