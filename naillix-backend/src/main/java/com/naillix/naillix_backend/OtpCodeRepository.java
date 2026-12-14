package com.naillix.naillix_backend;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpCodeRepository extends JpaRepository<OtpCode, Long> {
    Optional<OtpCode> findTopByContactAndVerifiedFalseOrderByIdDesc(String contact);
}