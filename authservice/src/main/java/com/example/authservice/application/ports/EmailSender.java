package com.example.authservice.application.ports;

public interface EmailSender {
    void send(String to, String subject, String htmlBody);
}
