package com.iams.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CropSuggestionRequest {
    @NotNull
    private Double soilPh;
    @NotNull
    private Integer nitrogen;
    @NotNull
    private Integer phosphorus;
    @NotNull
    private Integer potassium;
    @NotNull
    private Double rainfall;
    @NotNull
    private Double temperature;
    @NotBlank
    private String waterAvailability;

    public Double getSoilPh() { return soilPh; }
    public Integer getNitrogen() { return nitrogen; }
    public Integer getPhosphorus() { return phosphorus; }
    public Integer getPotassium() { return potassium; }
    public Double getRainfall() { return rainfall; }
    public Double getTemperature() { return temperature; }
    public String getWaterAvailability() { return waterAvailability; }

    public void setSoilPh(Double soilPh) { this.soilPh = soilPh; }
    public void setNitrogen(Integer nitrogen) { this.nitrogen = nitrogen; }
    public void setPhosphorus(Integer phosphorus) { this.phosphorus = phosphorus; }
    public void setPotassium(Integer potassium) { this.potassium = potassium; }
    public void setRainfall(Double rainfall) { this.rainfall = rainfall; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setWaterAvailability(String waterAvailability) { this.waterAvailability = waterAvailability; }
}
