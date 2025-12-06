package com.example.courseservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

@Service
public class MailService {
    private final MailSender mailSender;
    private static final Logger logger = LoggerFactory.getLogger(MailService.class);

    public MailService(MailSender mailSender) {
        this.mailSender = mailSender;
    }

    public String sendMail(String to, String subject, String text) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        logger.debug("Sadə mail göndərmə əməliyyatına başlanılır. Alıcı: {}", to);
        try {
            mailMessage.setTo(to);
            mailMessage.setSubject(subject);
            mailMessage.setText(text);
            mailSender.send(mailMessage);
            logger.info("Sadə mail uğurla göndərildi. Alıcı: '{}', Başlıq: '{}'", to, subject);
            return ("Mail uğurla göndərildi!");
        } catch (Exception e) {
            logger.error("Mail göndərilərkən xəta baş verdi. Alıcı: '{}'", to, e);

            return "Mail göndərilmədi: " + e.getMessage();
        }
    }









}


