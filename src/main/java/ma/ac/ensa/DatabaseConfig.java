package ma.ac.ensa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConfig {
    private static final String URL = "jdbc:mysql://localhost:3306/mailbox_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static boolean dbAvailable = false;

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Erreur base de donnees: " + e.getMessage());
            dbAvailable = false;
            throw e;
        }
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS inbox (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "sender VARCHAR(255)," +
                    "subject VARCHAR(255)," +
                    "content LONGTEXT," +
                    "received_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "label VARCHAR(100)" +
                    ")");

            stmt.execute("CREATE TABLE IF NOT EXISTS outbox (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "recipient VARCHAR(255)," +
                    "subject VARCHAR(255)," +
                    "content LONGTEXT," +
                    "sent_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "label VARCHAR(100)" +
                    ")");

            stmt.execute("CREATE TABLE IF NOT EXISTS folders (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "mail_id INT," +
                    "mail_type VARCHAR(10)," +
                    "folder_name VARCHAR(255)," +
                    "created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY (mail_id) REFERENCES inbox(id)" +
                    ")");

            dbAvailable = true;
            System.out.println("Base de donnees initialisee avec succes");
        } catch (SQLException e) {
            dbAvailable = false;
            System.err.println("Erreur initialisation BD: " + e.getMessage());
        }
    }

    public static boolean isAvailable() {
        return dbAvailable;
    }
}
