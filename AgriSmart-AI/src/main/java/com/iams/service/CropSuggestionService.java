package com.iams.service;

import com.iams.dto.CropSuggestionRequest;
import com.iams.entity.CropRecommendation;
import com.iams.repository.CropRecommendationRepository;
import com.iams.service.model.AgricultureNarrativeService;
import com.iams.service.model.WekaCropModelService;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class CropSuggestionService {

    private final CropRecommendationRepository repository;
    private final WekaCropModelService cropModelService;
    private final AgricultureNarrativeService narrativeService;

    public CropSuggestionService(
            CropRecommendationRepository repository,
            WekaCropModelService cropModelService,
            AgricultureNarrativeService narrativeService) {
        this.repository = repository;
        this.cropModelService = cropModelService;
        this.narrativeService = narrativeService;
    }

    public CropRecommendation suggest(CropSuggestionRequest request, String language) {
        String crop = cropModelService.predictCrop(request);
        String reasoning = narrativeService.buildCropNarrative(crop, request, language);

        CropRecommendation saved = new CropRecommendation();
        saved.setSoilPh(request.getSoilPh());
        saved.setNitrogen(request.getNitrogen());
        saved.setPhosphorus(request.getPhosphorus());
        saved.setPotassium(request.getPotassium());
        saved.setRainfall(request.getRainfall());
        saved.setTemperature(request.getTemperature());
        saved.setWaterAvailability(request.getWaterAvailability());
        saved.setRecommendedCrop(crop);
        saved.setReasoning(reasoning);
        saved.setCreatedAt(LocalDateTime.now());
        return repository.save(saved);
    }
}
