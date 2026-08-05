package com.mani.disputemanagement.model.pds;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "pds_records")
public class CombinedRecordPds {
    @Id
    private String pdsId;
    private String status;
    private String refCode;
    private String summary;
    private double latitude;
    private double longitude;
    private Instant reportedAt;
    private String responder;

    public String getPdsId() { return pdsId; }
    public void setPdsId(String pdsId) { this.pdsId = pdsId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRefCode() { return refCode; }
    public void setRefCode(String refCode) { this.refCode = refCode; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public Instant getReportedAt() { return reportedAt; }
    public void setReportedAt(Instant reportedAt) { this.reportedAt = reportedAt; }
    public String getResponder() { return responder; }
    public void setResponder(String responder) { this.responder = responder; }
}

