package com.iams.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "farms")
public class Farm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String farmerName;
    private String farmName;
    private String location;
    private Double areaAcres;
    private String soilType;
    private String waterSource;

    @OneToMany(mappedBy = "farm", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<FarmRecord> records = new ArrayList<>();

    public Long getId() { return id; }
    public String getFarmerName() { return farmerName; }
    public String getFarmName() { return farmName; }
    public String getLocation() { return location; }
    public Double getAreaAcres() { return areaAcres; }
    public String getSoilType() { return soilType; }
    public String getWaterSource() { return waterSource; }
    public List<FarmRecord> getRecords() { return records; }

    public void setId(Long id) { this.id = id; }
    public void setFarmerName(String farmerName) { this.farmerName = farmerName; }
    public void setFarmName(String farmName) { this.farmName = farmName; }
    public void setLocation(String location) { this.location = location; }
    public void setAreaAcres(Double areaAcres) { this.areaAcres = areaAcres; }
    public void setSoilType(String soilType) { this.soilType = soilType; }
    public void setWaterSource(String waterSource) { this.waterSource = waterSource; }
    public void setRecords(List<FarmRecord> records) { this.records = records; }
}