package site.studybuddy.web.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailServicelmpl implements EmailService {
    private final JavaMailSender mailSender;
    private final String mailAdderss;

    public EmailServicelmpl(
            JavaMailSender mailSender,
            @Value("${spring.mail.username}") String mailAdderss) {
        this.mailSender = mailSender;
        this.mailAdderss = mailAdderss;
    }

    @Override
    public void send(String to, String email) {
        try
        {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, "utf-8");
            helper.setText(email, true);
            helper.setTo(to);
            helper.setSubject("Confirm your email");
            helper.setFrom(mailAdderss);
            mailSender.send(mimeMessage);
        } catch (MessagingException e) {
            throw new IllegalStateException("failed to send e-mail");
        }
    }

}
