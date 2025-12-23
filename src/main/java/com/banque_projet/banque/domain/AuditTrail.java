package com.banque_projet.banque.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_trails")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditTrail {

   //AuditTrail trace toutes les actions effectuées sur les archives (CREATE, UPDATE, DELETE).

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;

    private String performedBy;

    @Column(nullable = false)
    private LocalDateTime performedAt;

    @ManyToOne
    @JoinColumn(name = "archive_record_id")
    private ArchiveRecord archiveRecord;
}
