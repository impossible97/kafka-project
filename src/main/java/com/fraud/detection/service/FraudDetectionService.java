package com.fraud.detection.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fraud.detection.model.Transaction;
import org.apache.kafka.common.serialization.Serde;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.Topology;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Produced;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;

public class FraudDetectionService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public Topology createTopology() {
        StreamsBuilder builder = new StreamsBuilder();

        Serde<Transaction> transactionSerde = Serdes.serdeFrom(
                new JsonSerializer<>(objectMapper),
                new JsonDeserializer<>(Transaction.class, objectMapper)
        );

        KStream<String, Transaction> transactions = builder.stream(
                "transactions",
                Consumed.with(Serdes.String(), transactionSerde)
        );

        KStream<String, Transaction> suspicious = transactions
                .filter((key, tx) -> tx.getStatus() == Transaction.Status.NEW && tx.getAmount() > 10000)
                .selectKey((key, tx) -> tx.getUserId().toString());

        suspicious.to("suspicious-transactions", Produced.with(Serdes.String(), transactionSerde));

        return builder.build();
    }
}

