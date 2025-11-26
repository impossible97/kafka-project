package com.fraud.detection.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    // Топик для входящих транзакций
    @Bean
    public NewTopic transactionsTopic() {
        return TopicBuilder.name("transactions") // совпадает с FraudDetectionService
                .partitions(3)
                .replicas(1)
                .build();
    }

    // Топик для подозрительных транзакций
    @Bean
    public NewTopic suspiciousTransactionsTopic() {
        return TopicBuilder.name("suspicious-transactions")
                .partitions(3)
                .replicas(1)
                .build();
    }

    // Топик для алертов о мошенничестве
    @Bean
    public NewTopic fraudAlertsTopic() {
        return TopicBuilder.name("fraud-alerts")
                .partitions(3)
                .replicas(1)
                .config(TopicConfig.RETENTION_MS_CONFIG, "604800000") // 7 дней
                .build();
    }
}
