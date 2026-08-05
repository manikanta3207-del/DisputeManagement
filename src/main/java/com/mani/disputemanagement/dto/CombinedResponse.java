package com.mani.disputemanagement.dto;

import java.time.Instant;

public class CombinedResponse {
    private String incidentId;
    private String description;
    private Instant occurredAt;
    private String vehicleId;
    private Instant dispatchedAt;

    // PDS fields
    private String pdsRefCode;
    private String pdsSummary;
    private Double latitude;
    private Double longitude;
    private Instant pdsReportedAt;
    private String responder;

    public String getIncidentId() { return incidentId; }
    public void setIncidentId(String incidentId) { this.incidentId = incidentId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Instant getOccurredAt() { return occurredAt; }
    public void setOccurredAt(Instant occurredAt) { this.occurredAt = occurredAt; }
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }
    public Instant getDispatchedAt() { return dispatchedAt; }
    public void setDispatchedAt(Instant dispatchedAt) { this.dispatchedAt = dispatchedAt; }
    public String getPdsRefCode() { return pdsRefCode; }
    public void setPdsRefCode(String pdsRefCode) { this.pdsRefCode = pdsRefCode; }
    public String getPdsSummary() { return pdsSummary; }
    public void setPdsSummary(String pdsSummary) { this.pdsSummary = pdsSummary; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public Instant getPdsReportedAt() { return pdsReportedAt; }
    public void setPdsReportedAt(Instant pdsReportedAt) { this.pdsReportedAt = pdsReportedAt; }
    public String getResponder() { return responder; }
    public void setResponder(String responder) { this.responder = responder; }
}

