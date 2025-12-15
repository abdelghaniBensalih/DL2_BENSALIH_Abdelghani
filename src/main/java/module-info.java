module ma.ac.ensa {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.mail;
    requires java.sql;

    opens ma.ac.ensa to javafx.fxml;
    exports ma.ac.ensa;
}