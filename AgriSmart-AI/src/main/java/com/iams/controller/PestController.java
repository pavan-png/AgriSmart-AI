package com.iams.controller;

import com.iams.entity.PestDetection;
import com.iams.service.PestDetectionService;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/pest")
public class PestController {

    private final PestDetectionService service;

    public PestController(PestDetectionService service) {
        this.service = service;
    }

    @PostMapping(value = "/detect", consumes = {"multipart/form-data"})
    public PestDetection detect(
            @RequestHeader(value = "X-Language", defaultValue = "english") String language,
            @RequestParam("cropName") String cropName,
            @RequestParam("fieldObservation") String fieldObservation,
            @RequestParam("images") List<MultipartFile> images) {
        return service.detect(cropName, fieldObservation, images, language);
    }
}
