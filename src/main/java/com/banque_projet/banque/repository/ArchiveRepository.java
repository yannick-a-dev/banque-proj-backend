package com.banque_projet.banque.repository;
;
import com.banque_projet.banque.domain.ArchiveRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArchiveRepository extends JpaRepository<ArchiveRecord, Long> {
    // Tu peux ajouter des méthodes spécifiques si nécessaire
}
