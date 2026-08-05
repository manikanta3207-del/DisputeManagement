package com.mani.disputemanagement.service;

import com.mani.disputemanagement.dto.CombinedResponse;
import com.mani.disputemanagement.model.CombinedRecord;
import com.mani.disputemanagement.model.pds.CombinedRecordPds;
import com.mani.disputemanagement.repository.pds.CombinedRecordPdsRepository;
import com.mani.disputemanagement.repository.uvers.CombinedRecordRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
public class CombinedQueryService {

    private final CombinedRecordRepository uversRepo;
    private final CombinedRecordPdsRepository pdsRepo;

    public CombinedQueryService(CombinedRecordRepository uversRepo, CombinedRecordPdsRepository pdsRepo) {
        this.uversRepo = uversRepo;
        this.pdsRepo = pdsRepo;
    }

    public List<CombinedResponse> getByDispatch(String vehicleId) {
        CompletableFuture<List<CombinedRecord>> uversFuture = CompletableFuture.supplyAsync(() -> uversRepo.findByVehicleId(vehicleId));
        CompletableFuture<List<CombinedRecordPds>> pdsFuture = CompletableFuture.supplyAsync(() -> pdsRepo.findByResponder(vehicleId));

        List<CombinedRecord> uversList;
        List<CombinedRecordPds> pdsList;
        try {
            uversList = Optional.ofNullable(uversFuture.get()).orElse(Collections.emptyList());
            pdsList = Optional.ofNullable(pdsFuture.get()).orElse(Collections.emptyList());
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch data from sources", e);
        }

        return combine(uversList, pdsList);
    }

    public List<CombinedResponse> getByStatus(String status) {
        CompletableFuture<List<CombinedRecord>> uversFuture = CompletableFuture.supplyAsync(() -> uversRepo.findByStatus(status));
        CompletableFuture<List<CombinedRecordPds>> pdsFuture = CompletableFuture.supplyAsync(() -> pdsRepo.findByStatus(status));

        List<CombinedRecord> uversList;
        List<CombinedRecordPds> pdsList;
        try {
            uversList = Optional.ofNullable(uversFuture.get()).orElse(Collections.emptyList());
            pdsList = Optional.ofNullable(pdsFuture.get()).orElse(Collections.emptyList());
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch data from sources by status", e);
        }

        return combine(uversList, pdsList);
    }

    private List<CombinedResponse> combine(List<CombinedRecord> uversList, List<CombinedRecordPds> pdsList) {
        Map<String, CombinedResponse> byIncident = uversList.stream().filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        CombinedRecord::getIncidentId,
                        cr -> {
                            CombinedResponse r = new CombinedResponse();
                            r.setIncidentId(cr.getIncidentId());
                            r.setDescription(cr.getDescription());
                            r.setOccurredAt(cr.getOccurredAt());
                            r.setVehicleId(cr.getVehicleId());
                            r.setDispatchedAt(cr.getDispatchedAt());
                            return r;
                        },
                        (a, b) -> a
                ));

        for (CombinedRecordPds p : pdsList) {
            if (p == null) continue;
            String ref = p.getRefCode();
            if (ref != null && byIncident.containsKey(ref)) {
                CombinedResponse existing = byIncident.get(ref);
                existing.setPdsRefCode(p.getRefCode());
                existing.setPdsSummary(p.getSummary());
                existing.setLatitude(p.getLatitude());
                existing.setLongitude(p.getLongitude());
                existing.setPdsReportedAt(p.getReportedAt());
                existing.setResponder(p.getResponder());
            } else {
                CombinedResponse r = new CombinedResponse();
                r.setPdsRefCode(p.getRefCode());
                r.setPdsSummary(p.getSummary());
                r.setLatitude(p.getLatitude());
                r.setLongitude(p.getLongitude());
                r.setPdsReportedAt(p.getReportedAt());
                r.setResponder(p.getResponder());
                byIncident.put(UUID.randomUUID().toString(), r);
            }
        }

        return new ArrayList<>(byIncident.values());
    }
}

