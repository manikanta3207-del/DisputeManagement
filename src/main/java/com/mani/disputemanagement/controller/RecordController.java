package com.mani.disputemanagement.controller;

import com.mani.disputemanagement.dto.CombinedResponse;
import com.mani.disputemanagement.service.CombinedQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class RecordController {

    private final CombinedQueryService queryService;

    public RecordController(CombinedQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<CombinedResponse>> getByStatus(@PathVariable String status) {
        List<CombinedResponse> results = queryService.getByStatus(status);
        return ResponseEntity.ok(results);
    }
}

