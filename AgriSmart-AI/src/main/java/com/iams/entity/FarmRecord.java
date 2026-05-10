package com.iams.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "farm_records")
public class FarmRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate recordDate;
    private Double soilPh;
    private Integer nitrogen;
    private Integer phosphorus;
    private Integer potassium;
    private Double soilMoisture;
    private Double temperature;
    private Double humidity;
    private Double rainfall;
    private String cropStage;
    private Double healthScore;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farm_id")
    @JsonIgnore
    private Farm farm;

    public Long getId() { return id; }
    public LocalDate getRecordDate() { return recordDate; }
    public Double getSoilPh() { return soilPh; }
    public Integer getNitrogen() { return nitrogen; }
    public Integer getPhosphorus() { return phosphorus; }
    public Integer getPotassium() { return potassium; }
    public Double getSoilMoisture() { return soilMoisture; }
    public Double getTemperature() { return temperature; }
    public Double getHumidity() { return humidity; }
    public Double getRainfall() { return rainfall; }
    public String getCropStage() { return cropStage; }
    public Double getHealthScore() { return healthScore; }
    public Farm getFarm() { return farm; }

    public void setId(Long id) { this.id = id; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
    public void setSoilPh(Double soilPh) { this.soilPh = soilPh; }
    public void setNitrogen(Integer nitrogen) { this.nitrogen = nitrogen; }
    public void setPhosphorus(Integer phosphorus) { this.phosphorus = phosphorus; }
    public void setPotassium(Integer potassium) { this.potassium = potassium; }
    public void setSoilMoisture(Double soilMoisture) { this.soilMoisture = soilMoisture; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setHumidity(Double humidity) { this.humidity = humidity; }
    public void setRainfall(Double rainfall) { this.rainfall = rainfall; }
    public void setCropStage(String cropStage) { this.cropStage = cropStage; }
    public void setHealthScore(Double healthScore) { this.healthScore = healthScore; }
    public void setFarm(Farm farm) { this.farm = farm; }
}
