package ma.ac.ensa;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MailBoxApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        try {
            DatabaseConfig.initializeDatabase();
        } catch (Exception e) {
            System.out.println("Attention: Base de donnees n'est pas encoe iitialisee. Certaines fonctionnalites seront limitees.");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("mailbox-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 700);
        stage.setTitle("MailBox Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
