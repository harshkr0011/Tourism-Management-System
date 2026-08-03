import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conns {
    public Statement stmt;
    public Connection c;

    public Conns() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String[] ports = { "3306", "3307" };
            String[][] creds = { { "root", "" }, { "root", "root" }, { "root", "admin" } };
            boolean connected = false;

            for (String port : ports) {
                for (String[] cred : creds) {
                    try {
                        // Step 1: Connect to MySQL server root and ensure database 'tms' exists
                        String baseUrl = "jdbc:mysql://localhost:" + port + "/?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true";
                        Connection tempConn = DriverManager.getConnection(baseUrl, cred[0], cred[1]);
                        Statement tempStmt = tempConn.createStatement();
                        tempStmt.executeUpdate("CREATE DATABASE IF NOT EXISTS tms;");
                        tempStmt.close();
                        tempConn.close();

                        // Step 2: Connect to database 'tms'
                        String url = "jdbc:mysql://localhost:" + port + "/tms?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true";
                        c = DriverManager.getConnection(url, cred[0], cred[1]);
                        stmt = c.createStatement();
                        
                        // Step 3: Auto-create tables if missing
                        autoSetupTables(stmt);

                        System.out.println("Database 'tms' connected successfully on port " + port + ".");
                        connected = true;
                        break;
                    } catch (SQLException se) {
                        // try next port / credentials
                    }
                }
                if (connected) break;
            }

            if (!connected) {
                System.err.println("Database connection failed. Please ensure MySQL in XAMPP Control Panel is started.");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

    private void autoSetupTables(Statement s) {
        try {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS account ("
                    + "username VARCHAR(100) PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "password VARCHAR(100) NOT NULL, "
                    + "security VARCHAR(255), "
                    + "answer VARCHAR(255));");

            s.executeUpdate("CREATE TABLE IF NOT EXISTS customer ("
                    + "username VARCHAR(100) PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "email VARCHAR(100) NOT NULL, "
                    + "phone VARCHAR(20) NOT NULL, "
                    + "address VARCHAR(255) NOT NULL, "
                    + "gender VARCHAR(20));");

            s.executeUpdate("CREATE TABLE IF NOT EXISTS hotel ("
                    + "name VARCHAR(100) PRIMARY KEY, "
                    + "location VARCHAR(100), "
                    + "cost_per_day INT DEFAULT 0, "
                    + "food_charges INT DEFAULT 0, "
                    + "ac_charges INT DEFAULT 0, "
                    + "image VARCHAR(255));");

            s.executeUpdate("CREATE TABLE IF NOT EXISTS bookhotel ("
                    + "username VARCHAR(100), "
                    + "hotel_name VARCHAR(100), "
                    + "persons INT, "
                    + "days INT, "
                    + "ac VARCHAR(10), "
                    + "food VARCHAR(10), "
                    + "id VARCHAR(100), "
                    + "number VARCHAR(100), "
                    + "phone VARCHAR(100), "
                    + "total_price VARCHAR(100));");

            s.executeUpdate("CREATE TABLE IF NOT EXISTS bookpackage ("
                    + "username VARCHAR(100), "
                    + "package VARCHAR(100), "
                    + "persons INT, "
                    + "id VARCHAR(100), "
                    + "number VARCHAR(100), "
                    + "phone VARCHAR(100), "
                    + "price VARCHAR(100));");

            // Seed default admin account if table is empty
            ResultSet rs = s.executeQuery("SELECT count(*) FROM account");
            if (rs.next() && rs.getInt(1) == 0) {
                s.executeUpdate("INSERT INTO account VALUES ('admin', 'Administrator', 'admin', 'Your fav Cartoon charactor ?', 'admin');");
                s.executeUpdate("INSERT INTO customer VALUES ('user1', 'John Doe', 'john@example.com', '1234567890', '123 Main St', 'Male');");
                s.executeUpdate("INSERT INTO account VALUES ('user1', 'John Doe', 'password123', 'Your fav Books ?', 'answer123');");
            }

            // Seed sample hotels if hotel table is empty
            ResultSet rsHotel = s.executeQuery("SELECT count(*) FROM hotel");
            if (rsHotel.next() && rsHotel.getInt(1) == 0) {
                s.executeUpdate("INSERT INTO hotel (name, location, cost_per_day, food_charges, ac_charges, image) VALUES "
                        + "('Hotel Paradise', 'Dubai', 5000, 500, 800, 'hotel1.jpg'), "
                        + "('Taj Manor', 'Agra', 3000, 300, 500, 'hotel2.jpg'), "
                        + "('Grand Hotel', 'London', 7000, 700, 1000, 'hotel3.jpg'), "
                        + "('Ocean View', 'Maldives', 8000, 800, 1200, 'hotel4.jpg'), "
                        + "('Mountain Resort', 'Switzerland', 6000, 600, 900, 'hotel5.jpg'), "
                        + "('City Palace', 'Paris', 6500, 650, 950, 'hotel6.jpg'), "
                        + "('Beach Resort', 'Bali', 4500, 450, 700, 'hotel7.jpg'), "
                        + "('Royal Stay', 'Rome', 5500, 550, 850, 'hotel8.jpg'), "
                        + "('Luxury Inn', 'Tokyo', 7500, 750, 1100, 'hotel9.jpg'), "
                        + "('Premium Suite', 'New York', 8500, 850, 1300, 'hotel10.jpg');");
            }
        } catch (Exception e) {
            System.err.println("Auto setup schema error: " + e.getMessage());
        }
    }
}
