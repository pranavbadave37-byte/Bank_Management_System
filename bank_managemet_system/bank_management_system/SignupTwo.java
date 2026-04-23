package bank_management_system;

import java.awt.Color;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo  extends JFrame implements ActionListener{
    long random;
    JTextField PAN,Aadhar;
    JButton next;
    JRadioButton syes,sNo,eyes,eNo;
    String formno;
    JComboBox religion, category, education, occupation, income;
    SignupTwo(String formno){
        this.formno=formno;
        setLayout(null);
        setTitle("New Account Application - Page 2");

        JLabel additionaldetail= new JLabel("Page 2 : Additional Details");
        additionaldetail.setFont(new Font("Raleway",Font.BOLD,22 ));
        additionaldetail.setBounds(290, 80, 400, 30);
        add(additionaldetail);

        JLabel sreligion= new JLabel("Religion: ");
        sreligion.setFont(new Font("Raleway",Font.BOLD,20 ));
        sreligion.setBounds(100, 140, 100, 30);
        add(sreligion);

        String valReligion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        religion=new JComboBox<>(valReligion);
        religion.setBounds(300,140,400,30);
        setBackground(Color.WHITE);
        add(religion);

        JLabel scategory= new JLabel("Category: ");
        scategory.setFont(new Font("Raleway",Font.BOLD,20 ));
        scategory.setBounds(100, 190, 200, 30);
        add(scategory);

        String valcategory[]={"General","OBC","SC","ST","Other"};
        category=new JComboBox<>(valcategory);
        category.setBounds(300,190,400,30);
        setBackground(Color.WHITE);
        add(category);

        JLabel sincome= new JLabel("Income: ");
        sincome.setFont(new Font("Raleway",Font.BOLD,20 ));
        sincome.setBounds(100, 240, 200, 30);
        add(sincome);

        String valincome[]={"Null","< 10000","11000-25000","26000-50000","51000-75000","76000-100000", "Upto 200000","above 200000"};
        income=new JComboBox<>(valincome);
        income.setBounds(300,240,400,30);
        setBackground(Color.WHITE);
        add(income);

        JLabel sedu= new JLabel("Educational: ");
        sedu.setFont(new Font("Raleway",Font.BOLD,20 ));
        sedu.setBounds(100, 290, 200, 30);
        add(sedu);

        JLabel sqal= new JLabel("Qualification: ");
        sqal.setFont(new Font("Raleway",Font.BOLD,20 ));
        sqal.setBounds(100, 315, 200, 30);
        add(sqal);

        String valedu[]={"Non-Graduate","Graduate","Post-Graduate","Doctarate","Other"};
        education=new JComboBox<>(valedu);
        education.setBounds(300,315,400,30);
        setBackground(Color.WHITE);
        add(education);

        JLabel soccu= new JLabel("Occupation: ");
        soccu.setFont(new Font("Raleway",Font.BOLD,20 ));
        soccu.setBounds(100, 390, 200, 30);
        add(soccu);

        String valoccupation[]={"Salareid","Self-Employed","Bussiness","Student","Retired","Other"};
        occupation=new JComboBox<>(valoccupation);
        occupation.setBounds(300,390,400,30);
        setBackground(Color.WHITE);
        add(occupation);

        JLabel pan= new JLabel("PAN Number: ");
        pan.setFont(new Font("Raleway",Font.BOLD,20 ));
        pan.setBounds(100, 440, 200, 30);
        add(pan);

        PAN=new JTextField();
        PAN.setFont(new Font("Raleway",Font.BOLD,14));
        PAN.setBounds(300,440,400,30);
        add(PAN);

        JLabel aadhar= new JLabel("Aadhar Number: ");
        aadhar.setFont(new Font("Raleway",Font.BOLD,20 ));
        aadhar.setBounds(100, 490, 200, 30);
        add(aadhar);

        Aadhar=new JTextField();
        Aadhar.setFont(new Font("Raleway",Font.BOLD,14));
        Aadhar.setBounds(300,490,400,30);
        add(Aadhar);

        JLabel scitizen= new JLabel("Senior Citizen: ");
        scitizen.setFont(new Font("Raleway",Font.BOLD,20 ));
        scitizen.setBounds(100, 540, 200, 30);
        add(scitizen);

        syes=new JRadioButton("YES");
        syes.setBounds(300,540,60,30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sNo=new JRadioButton("NO");
        sNo.setBounds(450,540,100,30);
        sNo.setBackground(Color.WHITE);
        add(sNo);

        ButtonGroup gendeGroup=new ButtonGroup();
        gendeGroup.add(syes);
        gendeGroup.add(sNo);

        JLabel eaccount= new JLabel("Existing Account: ");
        eaccount.setFont(new Font("Raleway",Font.BOLD,20 ));
        eaccount.setBounds(100, 590, 200, 30);
        add(eaccount);

        eyes=new JRadioButton("YES");
        eyes.setBounds(300,590,60,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eNo=new JRadioButton("NO");
        eNo.setBounds(450,590,100,30);
        eNo.setBackground(Color.WHITE);
        add(eNo);

        ButtonGroup egendeGroup=new ButtonGroup();
        egendeGroup.add(eyes);
        egendeGroup.add(eNo);

        next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(800,850);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        // String formno=""+random;
        String sreligion=(String) religion.getSelectedItem();
        String scategory=(String) category.getSelectedItem();
        String sincome=(String) income.getSelectedItem();
        String sedu=(String) education.getSelectedItem();
        String soccu=(String) occupation.getSelectedItem();
        String pan=PAN.getText();
        String aadhar=Aadhar.getText();
        String scitizen=null;
        if(syes.isSelected()){
            scitizen="YEs";
        }
        else if(sNo.isSelected()){
            scitizen="NO";
        }
        String eaccount=null;
        if(eyes.isSelected()){
            eaccount="YES";
        }
        else if(eNo.isSelected()){
            eaccount="NO";
        }
        try{
                Conn c=new Conn();
                String query = "INSERT INTO signuptwo VALUES('" + formno + "','" + sreligion + "','" + scategory + "','" + sincome + "','" + sedu + "','" + soccu + "','" + pan + "','" + aadhar + "','" + scitizen + "','" + eaccount + "')";
                c.s.executeUpdate(query);
                setVisible(false);
                new SignupThree(formno).setVisible(true);
                
        }catch(Exception e){
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        new SignupTwo("");
    }
}
