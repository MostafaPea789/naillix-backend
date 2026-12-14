package com.naillix.naillix_backend;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScanRepository extends JpaRepository<Scan, Long> {
    List<Scan> findByUserId(Long userId);
}