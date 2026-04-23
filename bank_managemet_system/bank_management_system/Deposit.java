package bank_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Deposit extends JFrame implements ActionListener {

    JTextField amount;
    JButton depositBtn, backBtn;
    String pinnumber;

    Deposit(String pinnumber) {
        this.pinnumber = pinnumber;

        setTitle("Deposit Money");
        setSize(500, 400);
        setLocationRelativeTo(null); // center screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 248, 255));
        add(panel);

        // Title
        JLabel title = new JLabel("Deposit Amount");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(130, 40, 300, 30);
        panel.add(title);

        // Instruction Text
        JLabel text = new JLabel("Enter amount:");
        text.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        text.setBounds(70, 120, 150, 25);
        panel.add(text);

        // Text Field
        amount = new JTextField();
        amount.setFont(new Font("Segoe UI", Font.BOLD, 18));
        amount.setBounds(200, 120, 200, 30);
        amount.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        panel.add(amount);

        // Deposit Button
        depositBtn = new JButton("Deposit");
        depositBtn.setBounds(260, 220, 130, 40);
        depositBtn.setBackground(new Color(0, 123, 255));
        depositBtn.setForeground(Color.WHITE);
        depositBtn.setFocusPainted(false);
        depositBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        depositBtn.addActionListener(this);
        panel.add(depositBtn);

        // Back Button
        backBtn = new JButton("Back");
        backBtn.setBounds(90, 220, 130, 40);
        backBtn.setBackground(new Color(108, 117, 125));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backBtn.addActionListener(this);
        panel.add(backBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == depositBtn) {
            String number = amount.getText();
            Date date = new Date();

            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount");
            } else {
                try {
                    Conn conn = new Conn();
                    String query = "insert into bank values('" + pinnumber + "','" + date + "','deposit','" + number + "')";
                    conn.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "₹ " + number + " Deposited Successfully");

                    setVisible(false);
                    new transactions(pinnumber).setVisible(true);

                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Deposit("");
    }
}