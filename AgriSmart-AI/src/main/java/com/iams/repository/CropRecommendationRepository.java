package com.iams.repository;

import com.iams.entity.CropRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CropRecommendationRepository extends JpaRepository<CropRecommendation, Long> {
}
