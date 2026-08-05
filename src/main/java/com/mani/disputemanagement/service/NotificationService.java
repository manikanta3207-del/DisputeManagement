package com.mani.disputemanagement.service;

import com.mani.disputemanagement.dto.NotificationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import jakarta.mail.internet.MimeMessage;

@Service
public class NotificationService {
    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;
    private final SmsService smsService;
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public NotificationService(JavaMailSender mailSender, SpringTemplateEngine templateEngine, SmsService smsService) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
        this.smsService = smsService;
    }

    public void send(NotificationRequest req) {
        // build template context
        Context ctx = new Context();
        if (req.getVariables() != null) ctx.setVariables(req.getVariables());

        String body = templateEngine.process(req.getTemplateName(), ctx);

        if (req.getRecipientEmail() != null) {
            try {
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
                helper.setTo(req.getRecipientEmail());
                helper.setSubject("Notification");
                helper.setText(body, true);
                mailSender.send(message);
            } catch (Exception e) {
                log.error("Failed to send email to {}", req.getRecipientEmail(), e);
            }
        }

        if (req.getPhone() != null) {
            // send SMS (stub)
            try {
                smsService.sendSms(req.getPhone(), body);
            } catch (Exception e) {
                log.error("Failed to send SMS to {}", req.getPhone(), e);
            }
        }
    }
}

