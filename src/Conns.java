
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conns {
    public Statement stmt;
    public Connection c;

    public Conns() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String[] ports = { "3307", "3306" };
            String[][] creds = { { "root", "" }, { "root", "root" } };
            boolean connected = false;

            for (String port : ports) {
                for (String[] cred : creds) {
                    try {
                        String url = "jdbc:mysql://localhost:" + port + "/tms?serverTimezone=UTC&useSSL=false";
                        c = DriverManager.getConnection(url, cred[0], cred[1]);
                        stmt = c.createStatement();
                        System.out.println("Database connected successfully on port " + port + " with user='" + cred[0] + "'.");
                        connected = true;
                        break;
                    } catch (SQLException se) {
                        // try next credential / port
                    }
                }
                if (connected) break;
            }

            if (!connected) {
                System.err.println("Database connection failed. Make sure MySQL is running on port 3307 or 3306 and database 'tms' exists.");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL Driver not found: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
