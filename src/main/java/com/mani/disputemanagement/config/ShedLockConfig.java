package com.mani.disputemanagement.config;

import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.provider.mongo.MongoLockProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import com.mongodb.client.MongoCollection;
import org.bson.Document;

@Configuration
public class ShedLockConfig {

    @Value("${spring.data.mongodb.shedlock.collection:uvers_locks}")
    private String lockCollectionName;

    @Bean
    public LockProvider lockProvider(MongoTemplate uversMongoTemplate) {
        MongoCollection<Document> collection = uversMongoTemplate.getCollection(lockCollectionName);
        return new MongoLockProvider(collection);
    }
}

