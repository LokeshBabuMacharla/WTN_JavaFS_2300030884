package com.routepulse.notificationservice.service;

import com.routepulse.notificationservice.model.NotificationLog;
import com.routepulse.notificationservice.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);
    private final NotificationRepository repo;
    private final JavaMailSender mailSender;

    @Value("${mail.enabled:false}")
    private boolean mailEnabled;

    @Value("${spring.mail.username:noreply@routepulse.in}")
    private String fromEmail;

    public EmailNotificationService(NotificationRepository repo, JavaMailSender mailSender) {
        this.repo = repo;
        this.mailSender = mailSender;
    }

    public NotificationLog recordAndSend(String channel, String topic, String recipient, String subject, String body) {
        NotificationLog n = new NotificationLog();
        n.setChannel(channel);
        n.setTopic(topic);
        n.setRecipient(recipient);
        n.setMessage(body);
        NotificationLog saved = repo.save(n);

        if (mailEnabled && recipient != null && recipient.contains("@")) {
            try {
                SimpleMailMessage msg = new SimpleMailMessage();
                msg.setFrom(fromEmail);
                msg.setTo(recipient);
                msg.setSubject(subject);
                msg.setText(body);
                mailSender.send(msg);
                log.info("SMTP email sent to {}", recipient);
            } catch (Exception ex) {
                log.warn("SMTP delivery failed for {}: {}", recipient, ex.getMessage());
            }
        }
        return saved;
    }
}
