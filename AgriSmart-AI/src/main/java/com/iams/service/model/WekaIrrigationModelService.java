package com.iams.service.model;

import com.iams.dto.IrrigationRequest;
import jakarta.annotation.PostConstruct;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import weka.classifiers.functions.LinearRegression;
import weka.classifiers.trees.RandomForest;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.SerializationHelper;

@Service
public class WekaIrrigationModelService {

    private static final List<String> CROPS = Arrays.asList("rice", "maize", "groundnut", "cotton", "millets", "generic");
    private static final List<String> STATUS = Arrays.asList("No Irrigation Needed", "Moderate Irrigation", "Immediate Irrigation", "Delay Irrigation");

    @Value("${app.ml.irrigation-status-model-file}")
    private String statusModelFile;

    @Value("${app.ml.irrigation-water-model-file}")
    private String waterModelFile;

    private RandomForest statusModel;
    private LinearRegression waterModel;
    private Instances statusHeader;
    private Instances waterHeader;

    @PostConstruct
    public void init() {
        try {
            statusHeader = createStatusHeader();
            waterHeader = createWaterHeader();

            Path statusPath = Paths.get(statusModelFile);
            Path waterPath = Paths.get(waterModelFile);
            Files.createDirectories(statusPath.getParent());
            Files.createDirectories(waterPath.getParent());

            if (Files.exists(statusPath)) {
                statusModel = (RandomForest) SerializationHelper.read(statusPath.toString());
            } else {
                statusModel = trainStatusModel();
                SerializationHelper.write(statusPath.toString(), statusModel);
            }

            if (Files.exists(waterPath)) {
                waterModel = (LinearRegression) SerializationHelper.read(waterPath.toString());
            } else {
                waterModel = trainWaterModel();
                SerializationHelper.write(waterPath.toString(), waterModel);
            }
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to initialise irrigation models", ex);
        }
    }

    public String predictStatus(IrrigationRequest request) {
        try {
            Instance instance = buildSharedInstance(statusHeader, request);
            double prediction = statusModel.classifyInstance(instance);
            return statusHeader.classAttribute().value((int) prediction);
        } catch (Exception ex) {
            throw new IllegalStateException("Irrigation status prediction failed", ex);
        }
    }

    public double predictWaterLiters(IrrigationRequest request) {
        try {
            Instance instance = buildSharedInstance(waterHeader, request);
            double liters = waterModel.classifyInstance(instance);
            return Math.max(0, Math.round(liters));
        } catch (Exception ex) {
            throw new IllegalStateException("Irrigation water prediction failed", ex);
        }
    }

    private Instance buildSharedInstance(Instances dataset, IrrigationRequest request) {
        Instance instance = new DenseInstance(dataset.numAttributes());
        instance.setDataset(dataset);
        instance.setValue(0, normalizeCrop(request.getCropName()));
        instance.setValue(1, request.getSoilMoisture());
        instance.setValue(2, request.getForecastRainfall());
        instance.setValue(3, request.getTemperature());
        return instance;
    }

    private RandomForest trainStatusModel() throws Exception {
        Instances dataset = createStatusHeader();
        for (Object[] row : bootstrapRows()) {
            Instance instance = new DenseInstance(dataset.numAttributes());
            instance.setDataset(dataset);
            instance.setValue(0, row[0].toString());
            instance.setValue(1, (Double) row[1]);
            instance.setValue(2, (Double) row[2]);
            instance.setValue(3, (Double) row[3]);
            instance.setValue(4, row[4].toString());
            dataset.add(instance);
        }
        RandomForest forest = new RandomForest();
        forest.setNumIterations(140);
        forest.setMaxDepth(10);
        forest.buildClassifier(dataset);
        return forest;
    }

    private LinearRegression trainWaterModel() throws Exception {
        Instances dataset = createWaterHeader();
        for (Object[] row : bootstrapRows()) {
            Instance instance = new DenseInstance(dataset.numAttributes());
            instance.setDataset(dataset);
            instance.setValue(0, row[0].toString());
            instance.setValue(1, (Double) row[1]);
            instance.setValue(2, (Double) row[2]);
            instance.setValue(3, (Double) row[3]);
            instance.setValue(4, (Double) row[5]);
            dataset.add(instance);
        }
        LinearRegression regression = new LinearRegression();
        regression.buildClassifier(dataset);
        return regression;
    }

    private Instances createStatusHeader() {
        ArrayList<Attribute> attributes = new ArrayList<>();
        attributes.add(new Attribute("cropName", CROPS));
        attributes.add(new Attribute("soilMoisture"));
        attributes.add(new Attribute("forecastRainfall"));
        attributes.add(new Attribute("temperature"));
        attributes.add(new Attribute("status", STATUS));
        Instances dataset = new Instances("irrigation-status", attributes, 0);
        dataset.setClassIndex(dataset.numAttributes() - 1);
        return dataset;
    }

    private Instances createWaterHeader() {
        ArrayList<Attribute> attributes = new ArrayList<>();
        attributes.add(new Attribute("cropName", CROPS));
        attributes.add(new Attribute("soilMoisture"));
        attributes.add(new Attribute("forecastRainfall"));
        attributes.add(new Attribute("temperature"));
        attributes.add(new Attribute("waterLiters"));
        Instances dataset = new Instances("irrigation-water", attributes, 0);
        dataset.setClassIndex(dataset.numAttributes() - 1);
        return dataset;
    }

    private String normalizeCrop(String cropName) {
        String normalized = cropName == null ? "generic" : cropName.trim().toLowerCase();
        return CROPS.contains(normalized) ? normalized : "generic";
    }

    private List<Object[]> bootstrapRows() {
        return List.of(
                new Object[]{"rice", 25.0, 3.0, 31.0, "Immediate Irrigation", 1900.0},
                new Object[]{"rice", 34.0, 8.0, 30.0, "Moderate Irrigation", 1200.0},
                new Object[]{"rice", 49.0, 25.0, 29.0, "Delay Irrigation", 0.0},
                new Object[]{"maize", 22.0, 2.0, 33.0, "Immediate Irrigation", 1650.0},
                new Object[]{"maize", 38.0, 6.0, 32.0, "Moderate Irrigation", 950.0},
                new Object[]{"maize", 52.0, 18.0, 30.0, "No Irrigation Needed", 0.0},
                new Object[]{"groundnut", 20.0, 4.0, 30.0, "Immediate Irrigation", 1400.0},
                new Object[]{"groundnut", 35.0, 7.0, 29.0, "Moderate Irrigation", 850.0},
                new Object[]{"groundnut", 55.0, 20.0, 28.0, "No Irrigation Needed", 0.0},
                new Object[]{"cotton", 18.0, 0.0, 35.0, "Immediate Irrigation", 1750.0},
                new Object[]{"cotton", 33.0, 5.0, 34.0, "Moderate Irrigation", 1100.0},
                new Object[]{"cotton", 46.0, 22.0, 32.0, "Delay Irrigation", 0.0},
                new Object[]{"millets", 24.0, 1.0, 34.0, "Immediate Irrigation", 900.0},
                new Object[]{"millets", 37.0, 3.0, 33.0, "Moderate Irrigation", 500.0},
                new Object[]{"millets", 50.0, 12.0, 31.0, "No Irrigation Needed", 0.0},
                new Object[]{"generic", 28.0, 2.0, 32.0, "Immediate Irrigation", 1200.0},
                new Object[]{"generic", 40.0, 5.0, 30.0, "Moderate Irrigation", 700.0},
                new Object[]{"generic", 54.0, 16.0, 28.0, "No Irrigation Needed", 0.0}
        );
    }
}
