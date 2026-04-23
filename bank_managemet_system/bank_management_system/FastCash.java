package bank_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {
    JButton rs100, rs500, rs1000, rs2000, rs5000, rs10000, exit;
    String pinnumber;
    FastCash(String pinnumber){
        this.pinnumber=pinnumber;
        setTitle("Fast Cash");
        setLayout(null);

        // Background Panel (optional for better UI)
        getContentPane().setBackground(new Color(30, 30, 30));

        // Heading
        JLabel text = new JLabel("Select Withdrawal Amount");
        text.setBounds(250, 80, 400, 40);
        text.setFont(new Font("Raleway", Font.BOLD, 28));
        text.setForeground(Color.WHITE);
        add(text);

        // Button Style
        Font btnFont = new Font("Raleway", Font.BOLD, 14);
        Color btnColor = new Color(0, 102, 204);

        // Row 1
        rs100 = createButton("Rs-100", 150, 200, btnFont, btnColor);
        rs500 = createButton("Rs-500", 400, 200, btnFont, btnColor);

        // Row 2
        rs1000 = createButton("Rs-1000", 150, 280, btnFont, btnColor);
        rs2000 = createButton("Rs-2000", 400, 280, btnFont, btnColor);

        // Row 3
        rs5000 = createButton("Rs-5000", 150, 360, btnFont, btnColor);
        rs10000 = createButton("Rs-10000", 400, 360, btnFont, btnColor);

        // Exit Button (centered below)
        exit = createButton("Back", 275, 460, btnFont, Color.RED);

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
            setVisible(false);
            new transactions(pinnumber).setVisible(true);
        } else {
            String amount = ((JButton)ae.getSource()).getText().substring(3);
            Conn conn=new Conn();
            try{
                ResultSet rs=conn.s.executeQuery("select * from bank where pin='"+pinnumber+"'");
                int balance=0;
                while (rs.next()) {
                    if(rs.getString("type").equals("deposit")){
                        balance += Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(ae.getSource()!= exit && balance<Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }
                Date date=new Date();
                String query="insert into bank values('"+pinnumber+"','"+date+"','withdrawal','"+amount+"')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Rs "+amount+" Debited Successfully");

                setVisible(false);
                new transactions(pinnumber).setVisible(true);
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
    public static void main(String[] args) {
        new FastCash(""); 
    }
}
