package com.iams.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pest_detections")
public class PestDetection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cropName;

    @Column(length = 2000)
    private String fieldObservation;

    private String likelyPest;
    private String severity;

    @Column(length = 5000)
    private String controlMeasures;

    @Column(length = 5000)
    private String imagePaths;

    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public String getCropName() {
        return cropName;
    }

    public String getFieldObservation() {
        return fieldObservation;
    }

    public String getLikelyPest() {
        return likelyPest;
    }

    public String getSeverity() {
        return severity;
    }

    public String getControlMeasures() {
        return controlMeasures;
    }

    public String getImagePaths() {
        return imagePaths;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public void setFieldObservation(String fieldObservation) {
        this.fieldObservation = fieldObservation;
    }

    public void setLikelyPest(String likelyPest) {
        this.likelyPest = likelyPest;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setControlMeasures(String controlMeasures) {
        this.controlMeasures = controlMeasures;
    }

    public void setImagePaths(String imagePaths) {
        this.imagePaths = imagePaths;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}