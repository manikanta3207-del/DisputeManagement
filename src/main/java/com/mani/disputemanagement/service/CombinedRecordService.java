package com.mani.disputemanagement.service;

import com.mani.disputemanagement.model.CombinedRecord;
import com.mani.disputemanagement.repository.uvers.CombinedRecordRepository;
import org.springframework.stereotype.Service;

@Service
public class CombinedRecordService {
    private final CombinedRecordRepository repository;

    public CombinedRecordService(CombinedRecordRepository repository) {
        this.repository = repository;
    }

    public CombinedRecord save(CombinedRecord record) {
        return repository.save(record);
    }
}

