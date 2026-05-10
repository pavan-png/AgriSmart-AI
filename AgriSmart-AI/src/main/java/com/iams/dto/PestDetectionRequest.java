package com.iams.dto;

import jakarta.validation.constraints.NotBlank;

public class PestDetectionRequest {
    @NotBlank
    private String cropName;
    @NotBlank
    private String fieldObservation;

    public String getCropName() { return cropName; }
    public String getFieldObservation() { return fieldObservation; }

    public void setCropName(String cropName) { this.cropName = cropName; }
    public void setFieldObservation(String fieldObservation) { this.fieldObservation = fieldObservation; }
}
