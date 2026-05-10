package com.iams.controller;

import com.iams.entity.Farm;
import com.iams.repository.FarmRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/farms")
public class FarmController {

    private final FarmRepository farmRepository;

    public FarmController(FarmRepository farmRepository) {
        this.farmRepository = farmRepository;
    }

    @GetMapping
    public List<Farm> getAll() {
        return farmRepository.findAll();
    }

    @PostMapping
    public Farm create(@RequestBody Farm farm) {
        return farmRepository.save(farm);
    }
}
