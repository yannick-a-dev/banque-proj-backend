package com.banque_projet.banque.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "legal_metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalMetadata {

   //LegalMetadata stocke les informations légales associées à chaque archive (référence réglementaire, durée de conservation, niveau de sensibilité).

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String regulatoryReference;

    private String retentionPeriod;

    private String sensitivityLevel;
}
