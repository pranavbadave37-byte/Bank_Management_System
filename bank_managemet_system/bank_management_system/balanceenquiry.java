package bank_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class balanceenquiry extends JFrame implements ActionListener {
    String pinnumber;
    JButton back;
    int balance = 0;

    balanceenquiry(String pinnumber){
        this.pinnumber = pinnumber;

        setTitle("Balance Enquiry");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 248, 255));
        add(panel);

        // Calculate balance
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from bank where pin=  '"+pinnumber+"'");

            while (rs.next()) {
                if(rs.getString("type").equals("deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
        } catch(Exception e){
            System.out.println(e);
        }

        // Balance text
        JLabel text = new JLabel("Your Current Balance is Rs " + balance);
        text.setFont(new Font("Segoe UI", Font.BOLD, 18));
        text.setBounds(80, 120, 350, 30);
        panel.add(text);

        // Back button (fixed position)
        back = new JButton("Back");
        back.setBounds(180, 220, 120, 35);
        back.addActionListener(this);
        panel.add(back);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new transactions(pinnumber).setVisible(true);
    }

    public static void main(String[] args) {
        new balanceenquiry("");
    }
}