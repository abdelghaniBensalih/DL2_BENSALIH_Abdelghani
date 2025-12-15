package ma.ac.ensa;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private static Properties properties;

    static {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("Fichier config.properties non trouve, utilisation des valeurs par defaut");
            properties.setProperty("db.url", "jdbc:mysql://localhost:3306/mailbox_db");
            properties.setProperty("db.user", "root");
            properties.setProperty("db.password", "");
            properties.setProperty("smtp.host", "smtp.gmail.com");
            properties.setProperty("smtp.port", "587");
            properties.setProperty("smtp.user", "email");
            properties.setProperty("smtp.password", "mot de passe");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
