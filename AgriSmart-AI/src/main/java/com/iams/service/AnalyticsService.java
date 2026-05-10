package com.iams.service;

import com.iams.dto.DashboardResponse;
import com.iams.entity.FarmRecord;
import com.iams.repository.*;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    private final FarmRepository farmRepository;
    private final FarmRecordRepository farmRecordRepository;
    private final DiseaseAssessmentRepository diseaseAssessmentRepository;
    private final CropRecommendationRepository cropRecommendationRepository;
    private final IrrigationPlanRepository irrigationPlanRepository;
    private final PestDetectionRepository pestDetectionRepository;

    public AnalyticsService(
            FarmRepository farmRepository,
            FarmRecordRepository farmRecordRepository,
            DiseaseAssessmentRepository diseaseAssessmentRepository,
            CropRecommendationRepository cropRecommendationRepository,
            IrrigationPlanRepository irrigationPlanRepository,
            PestDetectionRepository pestDetectionRepository) {
        this.farmRepository = farmRepository;
        this.farmRecordRepository = farmRecordRepository;
        this.diseaseAssessmentRepository = diseaseAssessmentRepository;
        this.cropRecommendationRepository = cropRecommendationRepository;
        this.irrigationPlanRepository = irrigationPlanRepository;
        this.pestDetectionRepository = pestDetectionRepository;
    }

    public DashboardResponse getDashboard() {
        DashboardResponse response = new DashboardResponse();
        response.setTotalFarms(farmRepository.count());
        response.setTotalDiseaseAssessments(diseaseAssessmentRepository.count());
        response.setTotalCropRecommendations(cropRecommendationRepository.count());
        response.setTotalIrrigationPlans(irrigationPlanRepository.count());
        response.setTotalPestDetections(pestDetectionRepository.count());

        List<FarmRecord> records = farmRecordRepository.findAll();
        double avg = records.stream()
                .map(FarmRecord::getHealthScore)
                .filter(v -> v != null)
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        response.setAverageHealthScore(avg);
        response.setSustainabilityTips(Arrays.asList(
                "Use soil-test-driven fertilizer application to reduce nutrient loss.",
                "Adopt drip irrigation wherever possible to save water.",
                "Track humidity and crop canopy conditions to prevent fungal spread.",
                "Rotate crops seasonally to improve soil health and pest resistance.",
                "Use AI recommendations as support, then validate with field inspection."
        ));
        return response;
    }
}
