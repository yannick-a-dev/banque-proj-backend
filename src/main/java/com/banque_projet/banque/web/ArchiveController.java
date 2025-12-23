package com.banque_projet.banque.web;

import com.banque_projet.banque.domain.ArchiveRecord;
import com.banque_projet.banque.service.ArchiveService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/archives")
@RequiredArgsConstructor
public class ArchiveController {

    private final ArchiveService archiveService;

    @PostMapping
    public ResponseEntity<ArchiveRecord> saveArchive(@RequestBody ArchiveRecord record) {
        ArchiveRecord saved = archiveService.saveArchive(record);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<ArchiveRecord>> getAllArchives() {
        List<ArchiveRecord> archives = archiveService.getAllArchives();
        return ResponseEntity.ok(archives);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArchiveRecord> getArchiveById(@PathVariable Long id) {
        ArchiveRecord record = archiveService.getArchiveById(id);
        return ResponseEntity.ok(record);
    }
}
