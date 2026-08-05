package com.mani.disputemanagement.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "com.mani.disputemanagement.repository.uvers", mongoTemplateRef = "uversMongoTemplate")
@EnableMongoRepositories(basePackages = "com.mani.disputemanagement.repository.pds", mongoTemplateRef = "pdsMongoTemplate")
public class MultiMongoConfig {

    @Value("${spring.data.mongodb.uvers.uri}")
    private String uversUri;

    @Value("${spring.data.mongodb.uvers.database}")
    private String uversDatabase;

    @Value("${spring.data.mongodb.pds.uri}")
    private String pdsUri;

    @Value("${spring.data.mongodb.pds.database}")
    private String pdsDatabase;

    @Bean(name = "uversMongoClient")
    public MongoClient uversMongoClient() {
        return MongoClients.create(uversUri);
    }

    @Bean(name = "uversMongoTemplate")
    public MongoTemplate uversMongoTemplate() {
        return new MongoTemplate(uversMongoClient(), uversDatabase);
    }

    @Bean(name = "pdsMongoClient")
    public MongoClient pdsMongoClient() {
        return MongoClients.create(pdsUri);
    }

    @Bean(name = "pdsMongoTemplate")
    public MongoTemplate pdsMongoTemplate() {
        return new MongoTemplate(pdsMongoClient(), pdsDatabase);
    }
}

