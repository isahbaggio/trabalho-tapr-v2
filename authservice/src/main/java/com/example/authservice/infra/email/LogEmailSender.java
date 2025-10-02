package com.example.authservice.infra.email;

import com.example.authservice.application.ports.EmailSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"local", "!prod"})
public class LogEmailSender implements EmailSender {
    private static final Logger log = LoggerFactory.getLogger(LogEmailSender.class);

    @Override
    public void send(String to, String subject, String htmlBody) {
        log.info("[EMAIL-LOG] To: {}\nSubject: {}\nBody(HTML):\n{}", to, subject, htmlBody);
    }
}
