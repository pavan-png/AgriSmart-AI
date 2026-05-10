package com.iams.repository;

import com.iams.entity.DiseaseAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiseaseAssessmentRepository extends JpaRepository<DiseaseAssessment, Long> {
}
