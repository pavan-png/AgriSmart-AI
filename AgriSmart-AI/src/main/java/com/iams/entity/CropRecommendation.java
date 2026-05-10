package com.iams.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "crop_recommendations")
public class CropRecommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double soilPh;
    private Integer nitrogen;
    private Integer phosphorus;
    private Integer potassium;
    private Double rainfall;
    private Double temperature;
    private String waterAvailability;
    private String recommendedCrop;
    @Column(length = 3000)
    private String reasoning;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public Double getSoilPh() { return soilPh; }
    public Integer getNitrogen() { return nitrogen; }
    public Integer getPhosphorus() { return phosphorus; }
    public Integer getPotassium() { return potassium; }
    public Double getRainfall() { return rainfall; }
    public Double getTemperature() { return temperature; }
    public String getWaterAvailability() { return waterAvailability; }
    public String getRecommendedCrop() { return recommendedCrop; }
    public String getReasoning() { return reasoning; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setSoilPh(Double soilPh) { this.soilPh = soilPh; }
    public void setNitrogen(Integer nitrogen) { this.nitrogen = nitrogen; }
    public void setPhosphorus(Integer phosphorus) { this.phosphorus = phosphorus; }
    public void setPotassium(Integer potassium) { this.potassium = potassium; }
    public void setRainfall(Double rainfall) { this.rainfall = rainfall; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public void setWaterAvailability(String waterAvailability) { this.waterAvailability = waterAvailability; }
    public void setRecommendedCrop(String recommendedCrop) { this.recommendedCrop = recommendedCrop; }
    public void setReasoning(String reasoning) { this.reasoning = reasoning; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
