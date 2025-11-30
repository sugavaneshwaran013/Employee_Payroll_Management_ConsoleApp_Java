import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/payroll_system";
    private static final String USER = "root"; // your MySQL user
    private static final String PASSWORD = "jamesschool"; // your MySQL password

    public static Connection getConnection() {
        try {
            // Explicitly load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found: " + e);
        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " + e);
        }
        return null;
    }
}
