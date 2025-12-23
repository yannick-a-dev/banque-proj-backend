package com.banque_projet.banque.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// Classe interne pour mapping JSON
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KafkaEvent {
    private String eventType;
    private String content;
    private String recordId;
    private LocalDateTime archivedAt;
}