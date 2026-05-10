package com.iams.config;

import com.iams.entity.Farm;
import com.iams.entity.FarmRecord;
import com.iams.repository.FarmRecordRepository;
import com.iams.repository.FarmRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FarmRepository farmRepository;
    private final FarmRecordRepository farmRecordRepository;

    public DataSeeder(FarmRepository farmRepository, FarmRecordRepository farmRecordRepository) {
        this.farmRepository = farmRepository;
        this.farmRecordRepository = farmRecordRepository;
    }

    @Override
    public void run(String... args) {
        if (farmRepository.count() == 0) {
            Farm farm = new Farm();
            farm.setFarmerName("Demo Farmer");
            farm.setFarmName("Green Valley Farm");
            farm.setLocation("Guntur");
            farm.setAreaAcres(12.5);
            farm.setSoilType("Loamy");
            farm.setWaterSource("Borewell + Rainwater Harvesting");
            farmRepository.save(farm);

            FarmRecord record = new FarmRecord();
            record.setFarm(farm);
            record.setRecordDate(LocalDate.now());
            record.setSoilPh(6.8);
            record.setNitrogen(75);
            record.setPhosphorus(42);
            record.setPotassium(58);
            record.setSoilMoisture(44.0);
            record.setHumidity(66.0);
            record.setTemperature(29.5);
            record.setRainfall(12.0);
            record.setCropStage("Vegetative");
            record.setHealthScore(82.0);
            farmRecordRepository.save(record);
        }
    }
}
