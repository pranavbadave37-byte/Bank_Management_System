package bank_management_system;

import java.awt.Color;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupOne extends JFrame implements ActionListener{
    long random;
    JTextField nameTextField,fnameTextField,dobTextField,addressTextField,emailTextField,cityTextField,stateTextField,pinTextField;
    JButton next;
    JRadioButton male, fmale, married, unmarried,other;
    SignupOne(){
        setLayout(null);
        Random ran=new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);
        JLabel formno= new JLabel("Application Form No. "+random);
        formno.setFont(new Font("Raleway",Font.BOLD,38 ));
        formno.setBounds(140, 20, 600, 40);
        add(formno);

        JLabel personaldetail= new JLabel("Page 1 : Personal Details");
        personaldetail.setFont(new Font("Raleway",Font.BOLD,22 ));
        personaldetail.setBounds(290, 80, 400, 30);
        add(personaldetail);

        JLabel name= new JLabel("Name: ");
        name.setFont(new Font("Raleway",Font.BOLD,20 ));
        name.setBounds(100, 140, 100, 30);
        add(name);

        nameTextField=new JTextField();
        nameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        nameTextField.setBounds(300,140,400,30);
        add(nameTextField);

        JLabel fname= new JLabel("Father's Name: ");
        fname.setFont(new Font("Raleway",Font.BOLD,20 ));
        fname.setBounds(100, 190, 200, 30);
        add(fname);

        fnameTextField=new JTextField();
        fnameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        fnameTextField.setBounds(300,190,400,30);
        add(fnameTextField);

        JLabel dob= new JLabel("Date of Birth: ");
        dob.setFont(new Font("Raleway",Font.BOLD,20 ));
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        dobTextField = new JTextField();
        dobTextField.setBounds(300, 240, 200, 30);
        add(dobTextField);

        JLabel gender= new JLabel("Gender: ");
        gender.setFont(new Font("Raleway",Font.BOLD,20 ));
        gender.setBounds(100, 290, 200, 30);
        add(gender);

        male=new JRadioButton("Male");
        male.setBounds(300,290,60,30);
        male.setBackground(Color.WHITE);
        add(male);

        fmale=new JRadioButton("Female");
        fmale.setBounds(450,290,100,30);
        fmale.setBackground(Color.WHITE);
        add(fmale);

        ButtonGroup gendeGroup=new ButtonGroup();
        gendeGroup.add(fmale);
        gendeGroup.add(male);

        JLabel email= new JLabel("Emai Address: ");
        email.setFont(new Font("Raleway",Font.BOLD,20 ));
        email.setBounds(100, 340, 200, 30);
        add(email);

        emailTextField=new JTextField();
        emailTextField.setFont(new Font("Raleway",Font.BOLD,14));
        emailTextField.setBounds(300,340,400,30);
        add(emailTextField);

        JLabel marital= new JLabel("Marital Status: ");
        marital.setFont(new Font("Raleway",Font.BOLD,20 ));
        marital.setBounds(100, 390, 200, 30);
        add(marital);

        married=new JRadioButton("Married");
        married.setBounds(300,390,100,30);
        married.setBackground(Color.WHITE);
        add(married);

        unmarried=new JRadioButton("Unmarried");
        unmarried.setBounds(450,390,100,30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried);

        other=new JRadioButton("Other");
        other.setBounds(630,390,100,30);
        other.setBackground(Color.WHITE);
        add(other);

        ButtonGroup marrageGroup=new ButtonGroup();
        marrageGroup.add(married);
        marrageGroup.add(unmarried);
        marrageGroup.add(other);

        JLabel address= new JLabel("Address: ");
        address.setFont(new Font("Raleway",Font.BOLD,20 ));
        address.setBounds(100, 440, 200, 30);
        add(address);

        addressTextField=new JTextField();
        addressTextField.setFont(new Font("Raleway",Font.BOLD,14));
        addressTextField.setBounds(300,440,400,30);
        add(addressTextField);

        JLabel city= new JLabel("City: ");
        city.setFont(new Font("Raleway",Font.BOLD,20 ));
        city.setBounds(100, 490, 200, 30);
        add(city);

        cityTextField=new JTextField();
        cityTextField.setFont(new Font("Raleway",Font.BOLD,14));
        cityTextField.setBounds(300,490,400,30);
        add(cityTextField);

        JLabel state= new JLabel("State: ");
        state.setFont(new Font("Raleway",Font.BOLD,20 ));
        state.setBounds(100, 540, 200, 30);
        add(state);

        stateTextField=new JTextField();
        stateTextField.setFont(new Font("Raleway",Font.BOLD,14));
        stateTextField.setBounds(300,540,400,30);
        add(stateTextField);

        JLabel pincode= new JLabel("Pin Code: ");
        pincode.setFont(new Font("Raleway",Font.BOLD,20 ));
        pincode.setBounds(100, 590, 200, 30);
        add(pincode);

        pinTextField=new JTextField();
        pinTextField.setFont(new Font("Raleway",Font.BOLD,14));
        pinTextField.setBounds(300,590,400,30);
        add(pinTextField);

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
        String formno = String.valueOf(random);
        String name=nameTextField.getText();
        String fname=fnameTextField.getText();
        String dob=dobTextField.getText();
        String gender=null;
        if(male.isSelected()){
            gender= "Male";
        }
        else if(fmale.isSelected()){
            gender="Female";
        }
        String email=emailTextField.getText();
        String marital=null;
        if(married.isSelected()){
            marital="Married";
        }
        else if(unmarried.isSelected()){
            marital="Unmarried";
        }
        else if(other.isSelected()){
            marital="Other";
        }
        String address=addressTextField.getText();
        String city=cityTextField.getText();
        String state=stateTextField.getText();
        String pincode=pinTextField.getText();

        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is required");
            }
            else if(dob.equals("")){
                JOptionPane.showMessageDialog(null, "Date of Birth is required");
            }
            else if(pincode.equals("")){
                JOptionPane.showMessageDialog(null, "Pinocde is required");
            }
            else{
                Conn c=new Conn();
                String query = "INSERT INTO signup VALUES('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','" + state + "','" + pincode + "')";
                c.s.executeUpdate(query);
                setVisible(false);
                new SignupTwo(formno).setVisible(true);
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        new SignupOne();
    }
}
