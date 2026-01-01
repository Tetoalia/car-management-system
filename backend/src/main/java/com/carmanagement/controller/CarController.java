package com.carmanagement.controller;

import com.carmanagement.model.Car;
import com.carmanagement.model.FuelEntry;
import com.carmanagement.dto.FuelStatsResponse;
import com.carmanagement.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping
    public ResponseEntity<Car> createCar(@RequestBody Map<String, Object> request) {
        String brand = (String) request.get("brand");
        String model = (String) request.get("model");
        Integer year = (Integer) request.get("year");
        
        Car car = carService.createCar(brand, model, year);
        return ResponseEntity.status(HttpStatus.CREATED).body(car);
    }

    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(carService.getAllCars());
    }

    @PostMapping("/{id}/fuel")
    public ResponseEntity<FuelEntry> addFuel(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request) {
        
        Double liters = ((Number) request.get("liters")).doubleValue();
        Double price = ((Number) request.get("price")).doubleValue();
        Integer odometer = (Integer) request.get("odometer");
        
        FuelEntry entry = carService.addFuelEntry(id, liters, price, odometer);
        
        if (entry == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(entry);
    }

    @GetMapping("/{id}/fuel/stats")
    public ResponseEntity<FuelStatsResponse> getFuelStats(@PathVariable Long id) {
        FuelStatsResponse stats = carService.getFuelStats(id);
        
        if (stats == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        
        return ResponseEntity.ok(stats);
    }
}