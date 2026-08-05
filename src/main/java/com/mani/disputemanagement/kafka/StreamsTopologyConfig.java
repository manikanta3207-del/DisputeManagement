package com.mani.disputemanagement.kafka;

import com.mani.disputemanagement.model.CombinedRecord;
import com.mani.disputemanagement.model.Dispatch;
import com.mani.disputemanagement.model.Incident;
import com.mani.disputemanagement.service.CombinedRecordService;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.Joined;
import org.apache.kafka.streams.kstream.JoinWindows;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.StreamsBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;

import java.time.Duration;

@Configuration
public class StreamsTopologyConfig {
    private static final Logger log = LoggerFactory.getLogger(StreamsTopologyConfig.class);

    @Bean
    public KStream<String, CombinedRecord> kStream(StreamsBuilder builder, CombinedRecordService service) {
        var incidentSerde = Serdes.serdeFrom(new JsonSerde<>(Incident.class).serializer(), new JsonSerde<>(Incident.class).deserializer());
        var dispatchSerde = Serdes.serdeFrom(new JsonSerde<>(Dispatch.class).serializer(), new JsonSerde<>(Dispatch.class).deserializer());
        var combinedSerde = Serdes.serdeFrom(new JsonSerde<>(CombinedRecord.class).serializer(), new JsonSerde<>(CombinedRecord.class).deserializer());

        KStream<String, Incident> incidents = builder.stream("incident_topic", Consumed.with(Serdes.String(), incidentSerde))
                .selectKey((k, v) -> v != null ? v.getIncidentId() : null);

        KStream<String, Dispatch> dispatches = builder.stream("dispatch_topic", Consumed.with(Serdes.String(), dispatchSerde))
                .selectKey((k, v) -> v != null ? v.getIncidentId() : null);

        KStream<String, CombinedRecord> joined = incidents.join(dispatches,
                (inc, disp) -> {
                    CombinedRecord r = new CombinedRecord();
                    r.setIncidentId(inc.getIncidentId());
                    r.setDescription(inc.getDescription());
                    r.setOccurredAt(inc.getOccurredAt());
                    r.setVehicleId(disp.getVehicleId());
                    r.setDispatchedAt(disp.getDispatchedAt());
                    return r;
                },
                JoinWindows.ofTimeDifferenceWithNoGrace(Duration.ofMinutes(5)),
                Joined.with(Serdes.String(), incidentSerde, dispatchSerde)
        );

        joined.peek((k, v) -> log.info("Joined record for key={}: {}", k, v != null ? v.getIncidentId() : "null"));

        // Persist joined results to MongoDB via the service
        joined.foreach((k, v) -> {
            try {
                service.save(v);
            } catch (Exception e) {
                log.error("Failed to save CombinedRecord for key={}", k, e);
            }
        });

        return joined;
    }
}

