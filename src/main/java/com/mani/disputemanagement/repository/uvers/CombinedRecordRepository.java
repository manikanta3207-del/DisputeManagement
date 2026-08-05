package com.mani.disputemanagement.repository.uvers;

import com.mani.disputemanagement.model.CombinedRecord;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CombinedRecordRepository extends MongoRepository<CombinedRecord, String> {
	java.util.List<CombinedRecord> findByStatus(String status);
}

