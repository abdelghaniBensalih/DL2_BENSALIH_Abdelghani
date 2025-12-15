package ma.ac.ensa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MailDAO {

    public void saveMail(Mail mail, String type) {
        String sql = type.equals("inbox") ?
                "INSERT INTO inbox (sender, subject, content, label) VALUES (?, ?, ?, ?)" :
                "INSERT INTO outbox (recipient, subject, content, label) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (type.equals("inbox")) {
                pstmt.setString(1, mail.getSender());
            } else {
                pstmt.setString(1, mail.getRecipient());
            }
            pstmt.setString(2, mail.getSubject());
            pstmt.setString(3, mail.getContent());
            pstmt.setString(4, mail.getLabel());

            pstmt.executeUpdate();
            checkAndCreateFolder(mail, type);
        } catch (SQLException e) {
            System.err.println("Erreur sauvegarde mail: " + e.getMessage());
        }
    }

    public List<Mail> getInbox() {
        List<Mail> mails = new ArrayList<>();
        String sql = "SELECT id, sender, subject, content, received_date, label FROM inbox ORDER BY received_date DESC";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Mail mail = new Mail(
                        rs.getInt("id"),
                        rs.getString("sender"),
                        rs.getString("subject"),
                        rs.getString("content"),
                        rs.getTimestamp("received_date").toLocalDateTime(),
                        rs.getString("label")
                );
                mails.add(mail);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lecture inbox: " + e.getMessage());
        }

        return mails;
    }

    public List<Mail> getOutbox() {
        List<Mail> mails = new ArrayList<>();
        String sql = "SELECT id, recipient, subject, content, sent_date, label FROM outbox ORDER BY sent_date DESC";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Mail mail = new Mail(
                        rs.getInt("id"),
                        rs.getString("recipient"),
                        rs.getString("subject"),
                        rs.getString("content"),
                        rs.getTimestamp("sent_date").toLocalDateTime(),
                        rs.getString("label")
                );
                mails.add(mail);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lecture outbox: " + e.getMessage());
        }

        return mails;
    }

    public List<Mail> searchByLabel(String label) {
        List<Mail> mails = new ArrayList<>();
        String sql = "SELECT id, sender, subject, content, received_date, label FROM inbox WHERE label = ? " +
                     "UNION ALL SELECT id, recipient, subject, content, sent_date, label FROM outbox WHERE label = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, label);
            pstmt.setString(2, label);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Mail mail = new Mail(
                        rs.getInt("id"),
                        rs.getString("sender"),
                        rs.getString("subject"),
                        rs.getString("content"),
                        rs.getTimestamp("received_date") != null ?
                                rs.getTimestamp("received_date").toLocalDateTime() :
                                rs.getTimestamp("sent_date").toLocalDateTime(),
                        rs.getString("label")
                );
                mails.add(mail);
            }
        } catch (SQLException e) {
            System.err.println("Erreur recherche: " + e.getMessage());
        }

        return mails;
    }

    private void checkAndCreateFolder(Mail mail, String type) {
        if (mail.getContent().toLowerCase().contains("dossier")) {
            String folderName = mail.getSubject().replaceAll("[^a-zA-Z0-9]", "_");
            saveFolderTrigger(mail.getId(), type, folderName);
        }
    }

    private void saveFolderTrigger(int mailId, String mailType, String folderName) {
        String sql = "INSERT INTO folders (mail_id, mail_type, folder_name) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, mailId);
            pstmt.setString(2, mailType);
            pstmt.setString(3, folderName);

            pstmt.executeUpdate();
            System.out.println("Dossier cree: " + folderName);
        } catch (SQLException e) {
            System.err.println("Erreur creation dossier: " + e.getMessage());
        }
    }
}
