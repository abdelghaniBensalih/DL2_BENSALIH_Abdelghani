package ma.ac.ensa;

import java.util.ArrayList;
import java.util.List;

public class MailService {
    private MailDAO mailDAO;
    private SmtpMailSender mailSender;

    public MailService(SmtpMailSender mailSender) {
        this.mailDAO = new MailDAO();
        this.mailSender = mailSender;
    }

    public List<Mail> getAllMails() {
        List<Mail> allMails = new ArrayList<>();
        allMails.addAll(mailDAO.getInbox());
        allMails.addAll(mailDAO.getOutbox());
        return allMails;
    }

    public List<Mail> getInboxMails() {
        return mailDAO.getInbox();
    }

    public List<Mail> getOutboxMails() {
        return mailDAO.getOutbox();
    }

    public List<Mail> searchByLabel(String label) {
        return mailDAO.searchByLabel(label);
    }

    public boolean sendMail(String recipient, String subject, String content, String label) {
        return mailSender.sendMail(recipient, subject, content, label);
    }

    public void saveMail(Mail mail, String type) {
        mailDAO.saveMail(mail, type);
    }
}
