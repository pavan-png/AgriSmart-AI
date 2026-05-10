package com.iams.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DiseasePredictionRequest {
    @NotBlank
    private String cropName;
    @NotBlank
    private String symptoms;
    @NotNull
    private Double temperature;
    @NotNull
    private Double humidity;

    public String getCropName() { return cropName; }
    public String getSymptoms() { return symptoms; }
    public Double getTemperature() { return temperature; }
    public Double getHumidity() { return humidity; }

    public void setCropName(String cropName) { this.cropName = cropName; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setHumidity(Double humidity) { this.humidity = humidity; }
}
