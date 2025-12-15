package ma.ac.ensa;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class MailBoxController {
    @FXML
    private ListView<Mail> mailListView;
    @FXML
    private TextArea mailContent;
    @FXML
    private TextField fromField;
    @FXML
    private TextField toField;
    @FXML
    private TextField subjectField;
    @FXML
    private TextArea contentField;
    @FXML
    private TextField labelField;
    @FXML
    private TextField searchField;
    @FXML
    private Tab inboxTab;
    @FXML
    private Tab outboxTab;
    @FXML
    private ComboBox<String> labelComboBox;

    private MailDAO mailDAO;
    private SmtpMailSender mailSender;

    @FXML
    public void initialize() {
        try {
            mailDAO = new MailDAO();
            mailSender = new SmtpMailSender("votre_email@gmail.com", "votre_mot_de_passe");

            setupLabelComboBox();
            loadInbox();

            mailListView.setOnMouseClicked(event -> displaySelectedMail());
        } catch (Exception e) {
            System.err.println("Erreur initialisation controleur: " + e.getMessage());
            showAlert("Attention", "Certaines fonctionnalites ne sont pas disponibles.\nVerifiez votre connexion BD.");
        }
    }

    private void setupLabelComboBox() {
        ObservableList<String> labels = FXCollections.observableArrayList(
                "Important",
                "Travail",
                "Personnel",
                "Spam"
        );
        labelComboBox.setItems(labels);
    }

    @FXML
    private void loadInbox() {
        List<Mail> mails = mailDAO.getInbox();
        ObservableList<Mail> observableMails = FXCollections.observableArrayList(mails);
        mailListView.setItems(observableMails);
    }

    @FXML
    private void loadOutbox() {
        List<Mail> mails = mailDAO.getOutbox();
        ObservableList<Mail> observableMails = FXCollections.observableArrayList(mails);
        mailListView.setItems(observableMails);
    }

    @FXML
    private void displaySelectedMail() {
        Mail selectedMail = mailListView.getSelectionModel().getSelectedItem();
        if (selectedMail != null) {
            mailContent.setText("De: " + selectedMail.getSender() + "\n" +
                    "Sujet: " + selectedMail.getSubject() + "\n" +
                    "Label: " + selectedMail.getLabel() + "\n" +
                    "Date: " + selectedMail.getDate() + "\n\n" +
                    selectedMail.getContent());
        }
    }

    @FXML
    private void sendMail() {
        String recipient = toField.getText();
        String subject = subjectField.getText();
        String content = contentField.getText();
        String label = labelComboBox.getValue() != null ? labelComboBox.getValue() : "Non classe";

        if (recipient.isEmpty() || subject.isEmpty() || content.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs");
            return;
        }

        boolean sent = mailSender.sendMail(recipient, subject, content, label);
        if (sent) {
            showAlert("Succes", "Mail envoye avec succes");
            clearSendFields();
        } else {
            showAlert("Erreur", "Erreur lors de l'envoi du mail");
        }
    }

    @FXML
    private void searchMails() {
        String query = searchField.getText();
        if (query.isEmpty()) {
            loadInbox();
            return;
        }

        List<Mail> results = mailDAO.searchByLabel(query);
        ObservableList<Mail> observableResults = FXCollections.observableArrayList(results);
        mailListView.setItems(observableResults);
    }

    private void clearSendFields() {
        toField.clear();
        subjectField.clear();
        contentField.clear();
        labelField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
