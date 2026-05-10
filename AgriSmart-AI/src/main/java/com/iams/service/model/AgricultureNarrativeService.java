package com.iams.service.model;

import com.iams.dto.CropSuggestionRequest;
import com.iams.dto.IrrigationRequest;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class AgricultureNarrativeService {

    public String buildCropNarrative(String crop, CropSuggestionRequest request, String language) {
        String narrative = "Recommended crop: " + crop + "\n"
                + "\nWhy the model selected it:"
                + "\n- Soil pH is " + request.getSoilPh() + ", which is suitable for the selected crop band."
                + "\n- Nutrient profile N/P/K = " + request.getNitrogen() + "/" + request.getPhosphorus() + "/" + request.getPotassium() + "."
                + "\n- Rainfall and temperature pattern support stable crop establishment."
                + "\n- Water availability was interpreted as '" + request.getWaterAvailability() + "'."
                + "\n\nBest field actions:"
                + "\n1. Confirm seed variety with local agro-climatic conditions."
                + "\n2. Use soil-test-based fertilizer splitting."
                + "\n3. Monitor moisture during germination and early vegetative stage."
                + "\n4. Keep pest scouting active after canopy closure.";
        return localize(language, narrative);
    }

    public String buildIrrigationNarrative(String status, double litersPerAcre, IrrigationRequest request, String language) {
        String narrative = "Irrigation status: " + status + "\n"
                + "\nRecommended water: " + String.format("%.0f", litersPerAcre) + " liters per acre"
                + "\n\nWhy the model selected it:"
                + "\n- Soil moisture = " + request.getSoilMoisture() + "%"
                + "\n- Forecast rainfall = " + request.getForecastRainfall() + " mm"
                + "\n- Temperature = " + request.getTemperature() + " °C"
                + "\n\nOperational guidance:"
                + "\n1. Prefer early morning irrigation when status is Immediate or Moderate."
                + "\n2. Skip irrigation when forecast rain is strong unless the root zone is critically dry."
                + "\n3. Re-check soil moisture after the next weather cycle."
                + "\n4. Use mulching and drip lines to reduce evaporation loss.";
        return localize(language, narrative);
    }

    public String buildDiseaseNarrative(
            String disease,
            String riskLevel,
            double confidence,
            String cropName,
            String symptoms,
            double temperature,
            double humidity,
            String language) {
        String narrative = "Predicted disease: " + disease + "\n"
                + "Risk level: " + riskLevel + "\n"
                + "Model confidence: " + String.format("%.2f", confidence * 100) + "%\n"
                + "\nContext used by the model:"
                + "\n- Crop: " + cropName
                + "\n- Symptoms: " + symptoms
                + "\n- Temperature: " + temperature + " °C"
                + "\n- Humidity: " + humidity + "%"
                + "\n\nRecommended actions:"
                + "\n1. Remove or isolate visibly affected leaves."
                + "\n2. Reduce leaf wetness duration and improve ventilation."
                + "\n3. Validate with an agronomist before spraying any chemical control."
                + "\n4. Continue image capture for the next 3-5 days to monitor progression.";
        return localize(language, narrative);
    }

    public String buildPestNarrative(
            String pest,
            String severity,
            double confidence,
            String cropName,
            String observation,
            String language) {
        String narrative = "Predicted pest: " + pest + "\n"
                + "Severity: " + severity + "\n"
                + "Model confidence: " + String.format("%.2f", confidence * 100) + "%\n"
                + "\nContext used by the model:"
                + "\n- Crop: " + cropName
                + "\n- Farmer observation: " + observation
                + "\n\nRecommended actions:"
                + "\n1. Start integrated pest management from hotspot rows first."
                + "\n2. Use pheromone/light traps where suitable."
                + "\n3. Preserve beneficial insects and avoid blanket spraying."
                + "\n4. Reassess damage level after 48 hours.";
        return localize(language, narrative);
    }

    private String localize(String language, String englishText) {
        String normalized = language == null ? "english" : language.toLowerCase(Locale.ROOT);
        return switch (normalized) {
            case "telugu" -> "తెలుగు అవుట్‌పుట్ మోడ్\n\n" + englishText;
            case "hindi" -> "हिंदी आउटपुट मोड\n\n" + englishText;
            case "tamil" -> "தமிழ் வெளியீட்டு முறை\n\n" + englishText;
            case "kannada" -> "ಕನ್ನಡ ಔಟ್‌ಪುಟ್ ಮೋಡ್\n\n" + englishText;
            case "malayalam" -> "മലയാളം ഔട്ട്‌പുട്ട് മോഡ്\n\n" + englishText;
            default -> englishText;
        };
    }
}
