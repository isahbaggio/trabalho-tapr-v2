package com.example.authservice.infra.web;

import com.example.authservice.application.ports.EmailSender;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/_ops")
public class EmailProbeController {
    private final EmailSender emailSender;

    public EmailProbeController(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @PostMapping("/mailprobe")
    public ResponseEntity<?> probe(@RequestParam String to) {
        emailSender.send(to, "Probe", "<b>Funcionando!</b>");
        return ResponseEntity.ok().build();
    }
}
