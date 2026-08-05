# Dispute Management - Kafka Streams + MongoDB

This project demonstrates consuming from two Kafka topics (`incident_topic`, `dispatch_topic`), performing a windowed stream join using Kafka Streams, and persisting combined records into MongoDB.

Quick run (after configuring Kafka and MongoDB):

```bash
mvn spring-boot:run
```

Configure `src/main/resources/application.yml` for Kafka bootstrap servers and MongoDB URI.
