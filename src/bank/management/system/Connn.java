package bank.management.system;
import java.sql.*;

public class Connn { // for creating the connection with the MySQL
    Connection connection;
    Statement statement;
    public Connn() {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem", "root", "P@$5w0rd");
            statement = connection.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
