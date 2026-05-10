package com.iams.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "irrigation_plans")
public class IrrigationPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cropName;
    private Double soilMoisture;
    private Double forecastRainfall;
    private Double temperature;
    private String irrigationStatus;
    private Double waterLitersPerAcre;
    @Column(length = 3000)
    private String scheduleNote;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public String getCropName() { return cropName; }
    public Double getSoilMoisture() { return soilMoisture; }
    public Double getForecastRainfall() { return forecastRainfall; }
    public Double getTemperature() { return temperature; }
    public String getIrrigationStatus() { return irrigationStatus; }
    public Double getWaterLitersPerAcre() { return waterLitersPerAcre; }
    public String getScheduleNote() { return scheduleNote; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public void setSoilMoisture(Double soilMoisture) { this.soilMoisture = soilMoisture; }
    public void setForecastRainfall(Double forecastRainfall) { this.forecastRainfall = forecastRainfall; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setIrrigationStatus(String irrigationStatus) { this.irrigationStatus = irrigationStatus; }
    public void setWaterLitersPerAcre(Double waterLitersPerAcre) { this.waterLitersPerAcre = waterLitersPerAcre; }
    public void setScheduleNote(String scheduleNote) { this.scheduleNote = scheduleNote; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
