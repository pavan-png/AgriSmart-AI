package com.iams.repository;

import com.iams.entity.PestDetection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PestDetectionRepository extends JpaRepository<PestDetection, Long> {
}
