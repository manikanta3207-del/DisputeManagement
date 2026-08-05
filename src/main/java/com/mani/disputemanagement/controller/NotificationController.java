package com.mani.disputemanagement.controller;

import com.mani.disputemanagement.dto.NotificationRequest;
import com.mani.disputemanagement.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notify")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public ResponseEntity<Void> send(@RequestBody NotificationRequest req) {
        notificationService.send(req);
        return ResponseEntity.accepted().build();
    }
}

