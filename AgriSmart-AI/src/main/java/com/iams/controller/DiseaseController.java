package com.iams.controller;

import com.iams.entity.DiseaseAssessment;
import com.iams.service.DiseasePredictionService;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/disease")
public class DiseaseController {

    private final DiseasePredictionService service;

    public DiseaseController(DiseasePredictionService service) {
        this.service = service;
    }

    @PostMapping(value = "/predict", consumes = {"multipart/form-data"})
    public DiseaseAssessment predict(
            @RequestHeader(value = "X-Language", defaultValue = "english") String language,
            @RequestParam("cropName") String cropName,
            @RequestParam("symptoms") String symptoms,
            @RequestParam("temperature") Double temperature,
            @RequestParam("humidity") Double humidity,
            @RequestParam("images") List<MultipartFile> images) {
        return service.predict(cropName, symptoms, temperature, humidity, images, language);
    }
}
