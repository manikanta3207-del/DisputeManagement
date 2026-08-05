package com.mani.disputemanagement.repository.pds;

import com.mani.disputemanagement.model.pds.CombinedRecordPds;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CombinedRecordPdsRepository extends MongoRepository<CombinedRecordPds, String> {
	java.util.List<CombinedRecordPds> findByStatus(String status);
}

