package com.unnath.misc.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {
  private static final Logger log = LoggerFactory.getLogger(MailService.class);

  private final JavaMailSender mailSender;

  public MailService(JavaMailSender mailSender) {
    this.mailSender = mailSender;
  }

  public void sendMail(String to, String subject, String body) {
    SimpleMailMessage message = new SimpleMailMessage();

    message.setFrom("misc <noreply@misc.com>");
    message.setTo(to);
    message.setSubject(subject);
    message.setText(body);

    mailSender.send(message);

    log.info("Mail sent successfully");
  }
}
