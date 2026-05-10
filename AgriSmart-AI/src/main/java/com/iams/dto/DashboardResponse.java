package com.iams.dto;

import java.util.List;

public class DashboardResponse {
    private long totalFarms;
    private long totalDiseaseAssessments;
    private long totalCropRecommendations;
    private long totalIrrigationPlans;
    private long totalPestDetections;
    private double averageHealthScore;
    private List<String> sustainabilityTips;

    public long getTotalFarms() { return totalFarms; }
    public long getTotalDiseaseAssessments() { return totalDiseaseAssessments; }
    public long getTotalCropRecommendations() { return totalCropRecommendations; }
    public long getTotalIrrigationPlans() { return totalIrrigationPlans; }
    public long getTotalPestDetections() { return totalPestDetections; }
    public double getAverageHealthScore() { return averageHealthScore; }
    public List<String> getSustainabilityTips() { return sustainabilityTips; }

    public void setTotalFarms(long totalFarms) { this.totalFarms = totalFarms; }
    public void setTotalDiseaseAssessments(long totalDiseaseAssessments) { this.totalDiseaseAssessments = totalDiseaseAssessments; }
    public void setTotalCropRecommendations(long totalCropRecommendations) { this.totalCropRecommendations = totalCropRecommendations; }
    public void setTotalIrrigationPlans(long totalIrrigationPlans) { this.totalIrrigationPlans = totalIrrigationPlans; }
    public void setTotalPestDetections(long totalPestDetections) { this.totalPestDetections = totalPestDetections; }
    public void setAverageHealthScore(double averageHealthScore) { this.averageHealthScore = averageHealthScore; }
    public void setSustainabilityTips(List<String> sustainabilityTips) { this.sustainabilityTips = sustainabilityTips; }
}
