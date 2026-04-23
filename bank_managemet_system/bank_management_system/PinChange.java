package bank_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class PinChange extends JFrame implements ActionListener {
    String pinnumber;
    JLabel text, pintext, newtext;
    JButton changeBtn, backBtn;
    JPasswordField pin1, pin2;
    PinChange(String pinnumber){
        this.pinnumber = pinnumber;

        setTitle("PIN Change");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 248, 255));
        add(panel);

        // Title
        text = new JLabel("Change Your PIN");
        text.setFont(new Font("Segoe UI", Font.BOLD, 24));
        text.setBounds(130, 40, 300, 30);
        panel.add(text);

        // New PIN label
        pintext = new JLabel("New PIN");
        pintext.setFont(new Font("Segoe UI", Font.BOLD, 18));
        pintext.setBounds(70, 110, 150, 30);
        panel.add(pintext);

        // New PIN field
        pin1 = new JPasswordField();
        pin1.setFont(new Font("Segoe UI", Font.BOLD, 20));
        pin1.setBounds(250, 110, 150, 30);
        panel.add(pin1);

        // Re-enter PIN label
        newtext = new JLabel("Re-enter New PIN");
        newtext.setFont(new Font("Segoe UI", Font.BOLD, 18));
        newtext.setBounds(70, 170, 200, 30);
        panel.add(newtext);

        // Re-enter PIN field
        pin2 = new JPasswordField();
        pin2.setFont(new Font("Segoe UI", Font.BOLD, 20));
        pin2.setBounds(250, 170, 150, 30);
        panel.add(pin2);

        // Buttons
        changeBtn = new JButton("Change");
        changeBtn.setBounds(100, 250, 120, 35);
        changeBtn.addActionListener(this);
        panel.add(changeBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(250, 250, 120, 35);
        backBtn.addActionListener(this);
        panel.add(backBtn);

        setUndecorated(true);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==changeBtn){
            try{
                String npin=pin1.getText();
                String repin=pin2.getText();
    
                if(!npin.equals(repin)){
                    JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                    return;
                }
                if(npin.equals("")){
                    JOptionPane.showMessageDialog(null, "Please Enter the PIN");
                    return;
                }
                if(repin.equals("")){
                    JOptionPane.showMessageDialog(null, "Please Re-enter the PIN");
                    return;
                }
                Conn conn=new Conn();
                String query1="update bank set pin ='"+repin+"' where pin='"+pinnumber+"'";
                String query2="update login set pin_number ='"+repin+"' where pin_number='"+pinnumber+"'";
                String query3="update signupthree set pin_number ='"+repin+"' where pin_number='"+pinnumber+"'";
                conn.s.executeUpdate(query1);
                conn.s.executeUpdate(query2);
                conn.s.executeUpdate(query3);
                JOptionPane.showMessageDialog(null, "PIN changed Successfully");
                setVisible(false);
                new transactions(pinnumber).setVisible(true);
            }catch(Exception e){
                System.out.println(e);
            }
        }else {
            setVisible(false);
            new transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new PinChange("");
    }
}