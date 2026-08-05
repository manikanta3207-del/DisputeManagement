package com.mani.disputemanagement.scheduler;

import com.mani.disputemanagement.dto.NotificationRequest;
import com.mani.disputemanagement.model.CombinedRecord;
import com.mani.disputemanagement.repository.uvers.CombinedRecordRepository;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class NotificationScheduler {
    private static final Logger log = LoggerFactory.getLogger(NotificationScheduler.class);

    private final CombinedRecordRepository uversRepo;
    private final RestTemplate restTemplate;

    @Value("${server.port:8080}")
    private int serverPort;

    public NotificationScheduler(CombinedRecordRepository uversRepo, RestTemplate restTemplate) {
        this.uversRepo = uversRepo;
        this.restTemplate = restTemplate;
    }

    @Scheduled(fixedDelayString = "${notifications.fixedDelay:60000}")
    @SchedulerLock(name = "sendNotificationsJob", lockAtLeastFor = "PT30S", lockAtMostFor = "PT5M")
    public void sendNotifications() {
        log.info("Starting scheduled notification run");

        List<CombinedRecord> pending = uversRepo.findByStatus("PENDING_NOTIFICATION");
        if (pending == null || pending.isEmpty()) {
            log.debug("No pending notifications");
            return;
        }

        String url = "http://localhost:" + serverPort + "/api/notify/send";

        for (CombinedRecord rec : pending) {
            try {
                NotificationRequest req = new NotificationRequest();
                req.setRecipientEmail("no-reply@example.com");
                req.setPhone("+10000000000");
                req.setTemplateName("notification");
                Map<String, Object> vars = new HashMap<>();
                vars.put("incidentId", rec.getIncidentId());
                vars.put("description", rec.getDescription());
                vars.put("vehicleId", rec.getVehicleId());
                vars.put("occurredAt", rec.getOccurredAt());
                req.setVariables(vars);

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                HttpEntity<NotificationRequest> entity = new HttpEntity<>(req, headers);
                restTemplate.postForEntity(url, entity, Void.class);
            } catch (Exception e) {
                log.error("Failed to send notification for incident {}", rec.getIncidentId(), e);
            }
        }

        log.info("Scheduled notification run complete");
    }
}

