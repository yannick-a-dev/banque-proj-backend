package com.banque_projet.banque.service;

import com.banque_projet.banque.domain.ArchiveRecord;
import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    public boolean validate(ArchiveRecord record) {
        // Exemple de validation simple
        return record.getContent() != null && !record.getContent().isEmpty();
    }
}
