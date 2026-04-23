package bank_management_system;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            // For MySQL Connector J 8.0+
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank_management_system", "root", "Root");
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}