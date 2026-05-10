package com.iams.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class IrrigationRequest {
    @NotBlank
    private String cropName;
    @NotNull
    private Double soilMoisture;
    @NotNull
    private Double forecastRainfall;
    @NotNull
    private Double temperature;

    public String getCropName() { return cropName; }
    public Double getSoilMoisture() { return soilMoisture; }
    public Double getForecastRainfall() { return forecastRainfall; }
    public Double getTemperature() { return temperature; }

    public void setCropName(String cropName) { this.cropName = cropName; }
    public void setSoilMoisture(Double soilMoisture) { this.soilMoisture = soilMoisture; }
    public void setForecastRainfall(Double forecastRainfall) { this.forecastRainfall = forecastRainfall; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
}
