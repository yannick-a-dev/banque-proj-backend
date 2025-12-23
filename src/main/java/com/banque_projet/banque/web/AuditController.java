package com.banque_projet.banque.web;

import com.banque_projet.banque.domain.AuditTrail;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

    // Ici on pourrait injecter un AuditService si nécessaire
    @GetMapping("/trails")
    public ResponseEntity<List<AuditTrail>> getAllAuditTrails() {
        // Pour l'instant, on retourne une liste vide
        return ResponseEntity.ok(List.of());
    }
}
