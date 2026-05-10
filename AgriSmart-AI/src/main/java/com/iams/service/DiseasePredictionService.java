package com.iams.service;

import com.iams.entity.DiseaseAssessment;
import com.iams.repository.DiseaseAssessmentRepository;
import com.iams.service.model.AgricultureNarrativeService;
import com.iams.service.model.Dl4jImageClassifierService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DiseasePredictionService {

    private final DiseaseAssessmentRepository repository;
    private final FileStorageService fileStorageService;
    private final Dl4jImageClassifierService imageClassifierService;
    private final AgricultureNarrativeService narrativeService;

    public DiseasePredictionService(
            DiseaseAssessmentRepository repository,
            FileStorageService fileStorageService,
            Dl4jImageClassifierService imageClassifierService,
            AgricultureNarrativeService narrativeService) {
        this.repository = repository;
        this.fileStorageService = fileStorageService;
        this.imageClassifierService = imageClassifierService;
        this.narrativeService = narrativeService;
    }

    public DiseaseAssessment predict(
            String cropName,
            String symptoms,
            Double temperature,
            Double humidity,
            List<MultipartFile> images,
            String language) {

        FileStorageService.SavedImageBatch batch = fileStorageService.saveRequiredImages("disease", images);
        Dl4jImageClassifierService.ImagePrediction prediction =
                imageClassifierService.predictDisease(batch.getStoredPaths(), cropName, symptoms);

        String riskLevel = resolveRisk(prediction.confidence(), humidity, temperature);
        String recommendation = narrativeService.buildDiseaseNarrative(
                prediction.label(),
                riskLevel,
                prediction.confidence(),
                cropName,
                symptoms,
                temperature,
                humidity,
                language);

        DiseaseAssessment assessment = new DiseaseAssessment();
        assessment.setCropName(cropName);
        assessment.setSymptoms(symptoms);
        assessment.setTemperature(temperature);
        assessment.setHumidity(humidity);
        assessment.setDiseaseName(prediction.label());
        assessment.setRiskLevel(riskLevel + " (confidence: " + String.format("%.2f", prediction.confidence() * 100) + "%)");
        assessment.setRecommendation(recommendation);
        assessment.setImagePaths(batch.getStoredPaths().stream().collect(Collectors.joining(",")));
        assessment.setCreatedAt(LocalDateTime.now());

        return repository.save(assessment);
    }

    private String resolveRisk(double confidence, double humidity, double temperature) {
        double score = confidence;
        if (humidity >= 75) {
            score += 0.10;
        }
        if (temperature >= 32) {
            score += 0.08;
        }
        if (score >= 0.85) {
            return "High";
        }
        if (score >= 0.60) {
            return "Medium";
        }
        return "Low";
    }
}
