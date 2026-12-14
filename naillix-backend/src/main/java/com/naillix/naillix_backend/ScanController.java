package com.naillix.naillix_backend;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scans")
public class ScanController {

    private final ScanRepository scanRepository;

    public ScanController(ScanRepository scanRepository) {
        this.scanRepository = scanRepository;
    }

    @GetMapping
    public List<Scan> getScans(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return scanRepository.findByUserId(userId);
        }
        return scanRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Scan> getScanById(@PathVariable Long id) {
        return scanRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Scan createScan(@RequestBody Scan scan) {
        return scanRepository.save(scan);
    }
}