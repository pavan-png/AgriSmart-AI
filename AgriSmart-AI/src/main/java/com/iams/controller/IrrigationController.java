package com.iams.controller;

import com.iams.dto.IrrigationRequest;
import com.iams.entity.IrrigationPlan;
import com.iams.service.IrrigationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/irrigation")
public class IrrigationController {

    private final IrrigationService service;

    public IrrigationController(IrrigationService service) {
        this.service = service;
    }

    @PostMapping("/plan")
    public IrrigationPlan plan(
            @RequestHeader(value = "X-Language", defaultValue = "english") String language,
            @Valid @RequestBody IrrigationRequest request) {
        return service.generatePlan(request, language);
    }
}
