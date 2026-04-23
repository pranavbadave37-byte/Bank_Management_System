package bank_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class transactions extends JFrame implements ActionListener {

    JButton deposit, withdrawal, fastcash, ministatement, pinchange, balance_enquiry, exit;
    String pinnumber;
    transactions(String pinnumber) {
        this.pinnumber=pinnumber;
        setTitle("ATM Transactions");
        setLayout(null);

        // Background Panel (optional for better UI)
        getContentPane().setBackground(new Color(30, 30, 30));

        // Heading
        JLabel text = new JLabel("Select Transaction");
        text.setBounds(250, 80, 400, 40);
        text.setFont(new Font("Raleway", Font.BOLD, 28));
        text.setForeground(Color.WHITE);
        add(text);

        // Button Style
        Font btnFont = new Font("Raleway", Font.BOLD, 14);
        Color btnColor = new Color(0, 102, 204);

        // Row 1
        deposit = createButton("Deposit", 150, 200, btnFont, btnColor);
        withdrawal = createButton("Withdrawal", 400, 200, btnFont, btnColor);

        // Row 2
        fastcash = createButton("Fast Cash", 150, 280, btnFont, btnColor);
        ministatement = createButton("Mini Statement", 400, 280, btnFont, btnColor);

        // Row 3
        pinchange = createButton("PIN Change", 150, 360, btnFont, btnColor);
        balance_enquiry = createButton("Balance Enquiry", 400, 360, btnFont, btnColor);

        // Exit Button (centered below)
        exit = createButton("Exit", 275, 460, btnFont, Color.RED);

        setSize(700, 650);
        setLocationRelativeTo(null); // center screen
        setVisible(true);
    }

    // Reusable Button Method
    private JButton createButton(String text, int x, int y, Font font, Color color) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 180, 40);
        btn.setFont(font);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
        add(btn);
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == exit) {
            System.exit(0);
        } else if(ae.getSource()==deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }else if(ae.getSource()==withdrawal){
            setVisible(false);
            new Withdraw(pinnumber).setVisible(true);
        }else if(ae.getSource()==fastcash){
            setVisible(false);
            new FastCash(pinnumber).setVisible(true);
        }else if(ae.getSource()==pinchange){
            setVisible(false);
            new PinChange(pinnumber).setVisible(true);
        }else if(ae.getSource()==balance_enquiry){
            setVisible(false);
            new balanceenquiry(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new transactions("");
    }
}