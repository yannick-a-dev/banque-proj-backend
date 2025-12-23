package com.banque_projet.banque.consumer;

import com.banque_projet.banque.domain.ArchiveRecord;
import com.banque_projet.banque.dto.KafkaEvent;
import com.banque_projet.banque.service.ArchiveService;
import com.banque_projet.banque.service.ValidationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class DigitalEuroEventConsumer {

    private final ArchiveService archiveService;
    private final ValidationService validationService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DigitalEuroEventConsumer(ArchiveService archiveService, ValidationService validationService) {
        this.archiveService = archiveService;
        this.validationService = validationService;
    }

    @KafkaListener(topics = "digital-euro-events", groupId = "digital-euro-group")
    public void consume(ConsumerRecord<String, String> record) {
        try {
            System.out.println("Received Kafka message: " + record.value());

            // Conversion JSON -> ArchiveRecord
            ArchiveRecord archive = convertToArchiveRecord(record.value());

            // Validation
            if (validationService.validate(archive)) {
                archiveService.saveArchive(archive);
                System.out.println("Archive saved successfully!");
            } else {
                System.err.println("Invalid archive data: " + record.value());
            }
        } catch (Exception e) {
            System.err.println("Error processing Kafka message: " + e.getMessage());
        }
    }

    private ArchiveRecord convertToArchiveRecord(String message) throws Exception {
        // Suppose que le message JSON ressemble à : {"eventType":"PAYMENT","content":"..."}
        KafkaEvent kafkaEvent = objectMapper.readValue(message, KafkaEvent.class);

        return ArchiveRecord.builder()
                .recordId(kafkaEvent.getEventType())
                .content(kafkaEvent.getContent())
                .archivedAt(LocalDateTime.now())
                .build();
    }
}
