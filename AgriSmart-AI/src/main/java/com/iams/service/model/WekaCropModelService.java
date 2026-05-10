package com.iams.service.model;

import com.iams.dto.CropSuggestionRequest;
import jakarta.annotation.PostConstruct;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import weka.classifiers.trees.RandomForest;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.SerializationHelper;

@Service
public class WekaCropModelService {

    private static final List<String> CROP_LABELS = Arrays.asList("Rice", "Maize", "Groundnut", "Cotton", "Millets");
    private static final List<String> WATER_LEVELS = Arrays.asList("low", "medium", "high");

    @Value("${app.ml.crop-model-file}")
    private String modelFile;

    private RandomForest model;
    private Instances header;

    @PostConstruct
    public void init() {
        try {
            this.header = createDatasetHeader();
            Path path = Paths.get(modelFile);
            Files.createDirectories(path.getParent());
            if (Files.exists(path)) {
                this.model = (RandomForest) SerializationHelper.read(path.toString());
            } else {
                this.model = trainModel();
                SerializationHelper.write(path.toString(), this.model);
            }
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to initialise crop ML model", ex);
        }
    }

    public String predictCrop(CropSuggestionRequest request) {
        try {
            Instance instance = new DenseInstance(header.numAttributes());
            instance.setDataset(header);
            instance.setValue(0, request.getSoilPh());
            instance.setValue(1, request.getNitrogen());
            instance.setValue(2, request.getPhosphorus());
            instance.setValue(3, request.getPotassium());
            instance.setValue(4, request.getRainfall());
            instance.setValue(5, request.getTemperature());
            instance.setValue(6, normalizeWaterAvailability(request.getWaterAvailability()));
            double prediction = model.classifyInstance(instance);
            return header.classAttribute().value((int) prediction);
        } catch (Exception ex) {
            throw new IllegalStateException("Crop prediction failed", ex);
        }
    }

    private RandomForest trainModel() throws Exception {
        Instances dataset = createDatasetHeader();
        for (double[] row : bootstrapCropRows()) {
            Instance instance = new DenseInstance(dataset.numAttributes());
            instance.setDataset(dataset);
            for (int i = 0; i < 7; i++) {
                if (i == 6) {
                    instance.setValue(i, WATER_LEVELS.get((int) row[i]));
                } else {
                    instance.setValue(i, row[i]);
                }
            }
            instance.setValue(7, CROP_LABELS.get((int) row[7]));
            dataset.add(instance);
        }

        RandomForest forest = new RandomForest();
        forest.setNumIterations(160);
        forest.setMaxDepth(12);
        forest.buildClassifier(dataset);
        return forest;
    }

    private Instances createDatasetHeader() {
        ArrayList<Attribute> attributes = new ArrayList<>();
        attributes.add(new Attribute("soilPh"));
        attributes.add(new Attribute("nitrogen"));
        attributes.add(new Attribute("phosphorus"));
        attributes.add(new Attribute("potassium"));
        attributes.add(new Attribute("rainfall"));
        attributes.add(new Attribute("temperature"));
        attributes.add(new Attribute("waterAvailability", WATER_LEVELS));
        attributes.add(new Attribute("crop", CROP_LABELS));
        Instances dataset = new Instances("crop-recommendation", attributes, 0);
        dataset.setClassIndex(dataset.numAttributes() - 1);
        return dataset;
    }

    private String normalizeWaterAvailability(String value) {
        String normalized = value == null ? "medium" : value.trim().toLowerCase();
        return WATER_LEVELS.contains(normalized) ? normalized : "medium";
    }

    private List<double[]> bootstrapCropRows() {
        List<double[]> rows = new ArrayList<>();
        rows.add(new double[]{6.2, 70, 38, 45, 145, 28, 2, 0});
        rows.add(new double[]{6.5, 82, 41, 48, 162, 29, 2, 0});
        rows.add(new double[]{5.9, 68, 35, 40, 138, 27, 2, 0});
        rows.add(new double[]{6.8, 76, 44, 52, 118, 30, 1, 1});
        rows.add(new double[]{6.7, 80, 42, 46, 95, 31, 1, 1});
        rows.add(new double[]{6.9, 73, 39, 43, 88, 30, 1, 1});
        rows.add(new double[]{6.4, 48, 30, 34, 76, 29, 1, 2});
        rows.add(new double[]{6.6, 46, 28, 32, 72, 30, 1, 2});
        rows.add(new double[]{7.1, 50, 31, 33, 64, 29, 1, 2});
        rows.add(new double[]{7.3, 58, 34, 40, 58, 33, 0, 3});
        rows.add(new double[]{7.0, 61, 36, 42, 65, 34, 0, 3});
        rows.add(new double[]{7.4, 55, 33, 41, 52, 35, 0, 3});
        rows.add(new double[]{6.1, 35, 24, 28, 42, 34, 0, 4});
        rows.add(new double[]{6.0, 32, 22, 26, 37, 33, 0, 4});
        rows.add(new double[]{5.8, 38, 25, 30, 48, 35, 0, 4});
        return rows;
    }
}
