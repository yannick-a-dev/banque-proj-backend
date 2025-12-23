package com.banque_projet.banque.service;

import com.banque_projet.banque.domain.ArchiveRecord;
import com.banque_projet.banque.repository.ArchiveRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ArchiveService {

    private final ArchiveRepository archiveRepository;

    public ArchiveService(ArchiveRepository archiveRepository) {
        this.archiveRepository = archiveRepository;
    }

    public ArchiveRecord saveArchive(ArchiveRecord record) {
        // Ici tu peux ajouter la logique de validation ou stockage dans Object Storage
        return archiveRepository.save(record);
    }

    public List<ArchiveRecord> getAllArchives() {
        return archiveRepository.findAll();
    }

    public ArchiveRecord getArchiveById(Long id) {
        return archiveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Archive not found"));
    }
}
