package com.iams.service;

import com.iams.dto.IrrigationRequest;
import com.iams.entity.IrrigationPlan;
import com.iams.repository.IrrigationPlanRepository;
import com.iams.service.model.AgricultureNarrativeService;
import com.iams.service.model.WekaIrrigationModelService;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class IrrigationService {

    private final IrrigationPlanRepository repository;
    private final WekaIrrigationModelService irrigationModelService;
    private final AgricultureNarrativeService narrativeService;

    public IrrigationService(
            IrrigationPlanRepository repository,
            WekaIrrigationModelService irrigationModelService,
            AgricultureNarrativeService narrativeService) {
        this.repository = repository;
        this.irrigationModelService = irrigationModelService;
        this.narrativeService = narrativeService;
    }

    public IrrigationPlan generatePlan(IrrigationRequest request, String language) {
        String status = irrigationModelService.predictStatus(request);
        double litersPerAcre = irrigationModelService.predictWaterLiters(request);
        String note = narrativeService.buildIrrigationNarrative(status, litersPerAcre, request, language);

        IrrigationPlan plan = new IrrigationPlan();
        plan.setCropName(request.getCropName());
        plan.setSoilMoisture(request.getSoilMoisture());
        plan.setForecastRainfall(request.getForecastRainfall());
        plan.setTemperature(request.getTemperature());
        plan.setIrrigationStatus(status);
        plan.setWaterLitersPerAcre(litersPerAcre);
        plan.setScheduleNote(note);
        plan.setCreatedAt(LocalDateTime.now());

        return repository.save(plan);
    }
}
