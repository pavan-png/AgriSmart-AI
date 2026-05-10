package com.iams.service;

import com.iams.entity.PestDetection;
import com.iams.repository.PestDetectionRepository;
import com.iams.service.model.AgricultureNarrativeService;
import com.iams.service.model.Dl4jImageClassifierService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PestDetectionService {

    private final PestDetectionRepository repository;
    private final FileStorageService fileStorageService;
    private final Dl4jImageClassifierService imageClassifierService;
    private final AgricultureNarrativeService narrativeService;

    public PestDetectionService(
            PestDetectionRepository repository,
            FileStorageService fileStorageService,
            Dl4jImageClassifierService imageClassifierService,
            AgricultureNarrativeService narrativeService) {
        this.repository = repository;
        this.fileStorageService = fileStorageService;
        this.imageClassifierService = imageClassifierService;
        this.narrativeService = narrativeService;
    }

    public PestDetection detect(
            String cropName,
            String fieldObservation,
            List<MultipartFile> images,
            String language) {

        FileStorageService.SavedImageBatch batch = fileStorageService.saveRequiredImages("pest", images);
        Dl4jImageClassifierService.ImagePrediction prediction =
                imageClassifierService.predictPest(batch.getStoredPaths(), cropName, fieldObservation);

        String severity = resolveSeverity(prediction.confidence(), fieldObservation);
        String controlMeasures = narrativeService.buildPestNarrative(
                prediction.label(),
                severity,
                prediction.confidence(),
                cropName,
                fieldObservation,
                language);

        PestDetection detection = new PestDetection();
        detection.setCropName(cropName);
        detection.setFieldObservation(fieldObservation);
        detection.setLikelyPest(prediction.label());
        detection.setSeverity(severity + " (confidence: " + String.format("%.2f", prediction.confidence() * 100) + "%)");
        detection.setControlMeasures(controlMeasures);
        detection.setImagePaths(batch.getStoredPaths().stream().collect(Collectors.joining(",")));
        detection.setCreatedAt(LocalDateTime.now());
        return repository.save(detection);
    }

    private String resolveSeverity(double confidence, String fieldObservation) {
        double score = confidence;
        String normalized = fieldObservation == null ? "" : fieldObservation.toLowerCase();
        if (normalized.contains("spread") || normalized.contains("many") || normalized.contains("severe")) {
            score += 0.10;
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
