package com.mani.disputemanagement.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SmsService {
    private static final Logger log = LoggerFactory.getLogger(SmsService.class);

    public void sendSms(String phone, String message) {
        // stub - integrate with real SMS provider here
        log.info("Sending SMS to {}: {}", phone, message);
    }
}

