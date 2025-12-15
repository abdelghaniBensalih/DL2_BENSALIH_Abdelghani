package ma.ac.ensa;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class SmtpMailSender {
    private String senderEmail;
    private String senderPassword;
    private MailDAO mailDAO;

    public SmtpMailSender(String senderEmail, String senderPassword) {
        this.senderEmail = senderEmail;
        this.senderPassword = senderPassword;
        this.mailDAO = new MailDAO();
    }

    public boolean sendMail(String recipient, String subject, String content, String label) {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
            message.setSubject(subject);
            message.setText(content);

            Transport.send(message);

            Mail mail = new Mail(senderEmail, recipient, subject, content, label);
            mailDAO.saveMail(mail, "outbox");

            System.out.println("Mail envoye avec succes");
            return true;
        } catch (MessagingException e) {
            System.err.println("Erreur envoi mail: " + e.getMessage());
            return false;
        }
    }
}
