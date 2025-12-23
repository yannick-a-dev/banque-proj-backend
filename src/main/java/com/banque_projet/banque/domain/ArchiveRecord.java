package com.banque_projet.banque.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "archive_records")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ArchiveRecord {
    // ArchiveRecord représente chaque document ou donnée archivée.
    //Relation ManyToOne vers LegalMetadata pour stocker les informations légales associées.

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recordId;

    @Column(length = 1000)
    private String content;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "metadata_id")
    private LegalMetadata metadata;

    @Column(nullable = false)
    private LocalDateTime archivedAt;

    @Version
    private Long version;
}