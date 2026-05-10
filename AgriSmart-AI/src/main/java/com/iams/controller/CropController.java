package com.iams.controller;

import com.iams.dto.CropSuggestionRequest;
import com.iams.entity.CropRecommendation;
import com.iams.service.CropSuggestionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/crop")
public class CropController {

    private final CropSuggestionService service;

    public CropController(CropSuggestionService service) {
        this.service = service;
    }

    @PostMapping("/suggest")
    public CropRecommendation suggest(
            @RequestHeader(value = "X-Language", defaultValue = "english") String language,
            @Valid @RequestBody CropSuggestionRequest request) {
        return service.suggest(request, language);
    }
}
