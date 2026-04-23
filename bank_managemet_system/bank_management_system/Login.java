package bank_management_system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JLabel title, userLabel, passLabel;
    JTextField userText;
    JPasswordField passText;
    JButton loginBtn, resetBtn, signupBtn;

    Login() {
        setTitle("Bank Management System - Login");
        setSize(400, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        title = new JLabel("Bank Login");
        title.setBounds(140, 20, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        userLabel = new JLabel("Card No:");
        userLabel.setBounds(50, 80, 100, 25);
        add(userLabel);

        userText = new JTextField();
        userText.setBounds(150, 80, 150, 25);
        add(userText);

        passLabel = new JLabel("PIN:");
        passLabel.setBounds(50, 120, 100, 25);
        add(passLabel);

        passText = new JPasswordField();
        passText.setBounds(150, 120, 150, 25);
        add(passText);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 180, 90, 30);
        loginBtn.addActionListener(this);
        add(loginBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(150, 180, 90, 30);
        resetBtn.addActionListener(this);
        add(resetBtn);

        signupBtn = new JButton("Sign Up");
        signupBtn.setBounds(250, 180, 90, 30);
        signupBtn.addActionListener(this);
        add(signupBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        
        

        if (e.getSource() == loginBtn) {
            Conn conn=new Conn();
            String username = userText.getText().trim();
            String password = new String(passText.getPassword()).trim();
            String query = "SELECT * FROM login WHERE card_number = '" + username + "' AND pin_number = '" + password + "'";
            try{
                ResultSet rs=conn.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new transactions(password).setVisible(true);;
                }
                else{
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }
            }
            catch(Exception ex){
                System.out.println(ex);
            }
        }

        if (e.getSource() == resetBtn) {
            userText.setText("");
            passText.setText("");
        }

        if (e.getSource() == signupBtn) {
            new SignupOne();   
            dispose();          
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}