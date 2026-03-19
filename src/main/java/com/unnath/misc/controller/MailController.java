package com.unnath.misc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.unnath.misc.service.MailService;

@RestController
public class MailController {
  private final MailService mailService;

  public MailController(MailService mailService) {
    this.mailService = mailService;
  }

  @GetMapping("/api/sendMail")
  public void sendMail(@RequestParam String to, @RequestParam String subject, @RequestParam String body) {
    mailService.sendMail(to, subject, body);
  }
}
