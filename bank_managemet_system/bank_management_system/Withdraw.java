package bank_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Withdraw extends JFrame implements ActionListener {

    JTextField amount;
    JButton withdrawBtn, backBtn;
    String pinnumber;

    Withdraw(String pinnumber) {
        this.pinnumber = pinnumber;

        setTitle("Withdraw Money");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 248, 255));
        add(panel);

        JLabel title = new JLabel("Withdraw Amount");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(130, 40, 300, 30);
        panel.add(title);

        JLabel text = new JLabel("Enter amount:");
        text.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        text.setBounds(70, 120, 150, 25);
        panel.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Segoe UI", Font.BOLD, 18));
        amount.setBounds(200, 120, 200, 30);
        amount.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        panel.add(amount);

        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(260, 220, 130, 40);
        withdrawBtn.setBackground(new Color(0, 123, 255));
        withdrawBtn.setForeground(Color.WHITE);
        withdrawBtn.setFocusPainted(false);
        withdrawBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        withdrawBtn.addActionListener(this);
        panel.add(withdrawBtn);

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

        if (ae.getSource() == withdrawBtn) {

            String number = amount.getText().trim();

            // Empty check
            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount");
                return;
            }

            // Numeric validation
            if (!number.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Enter a valid numeric amount");
                return;
            }

            int withdrawAmount = Integer.parseInt(number);

            try {
                Conn conn = new Conn();

                // Calculate current balance
                int balance = 0;
                String query1 = "select * from bank where pin = '" + pinnumber + "'";
                ResultSet rs = conn.s.executeQuery(query1);

                while (rs.next()) {
                    if (rs.getString("type").equals("deposit")) {
                        balance += Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }

                // Balance check
                if (balance < withdrawAmount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                // Insert withdrawal
                Date date = new Date();
                String query2 = "insert into bank values('" + pinnumber + "','" + date + "','withdraw','" + number + "')";
                conn.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "₹ " + number + " Withdrawn Successfully");

                setVisible(false);
                new transactions(pinnumber).setVisible(true);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Withdraw("");
    }
}