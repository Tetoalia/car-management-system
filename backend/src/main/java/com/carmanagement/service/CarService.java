package com.carmanagement.service;

import com.carmanagement.model.Car;
import com.carmanagement.model.FuelEntry;
import com.carmanagement.dto.FuelStatsResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CarService {
    private final Map<Long, Car> cars = new ConcurrentHashMap<>();
    private final AtomicLong currentId = new AtomicLong(1);

    public Car createCar(String brand, String model, Integer year) {
        // Check for duplicate car (same brand, model, and year)
        boolean isDuplicate = cars.values().stream()
                .anyMatch(car -> car.getBrand().equalsIgnoreCase(brand)
                        && car.getModel().equalsIgnoreCase(model)
                        && car.getYear().equals(year));

        if (isDuplicate) {
            throw new IllegalArgumentException(
                    "Car with brand '" + brand + "', model '" + model +
                            "', and year " + year + " already exists");
        }

        Car car = new Car(currentId.getAndIncrement(), brand, model, year);
        cars.put(car.getId(), car);
        return car;
    }

    public List<Car> getAllCars() {
        return new ArrayList<>(cars.values());
    }

    public Car getCarById(Long id) {
        return cars.get(id);
    }

    public FuelEntry addFuelEntry(Long carId, Double liters, Double price, Integer odometer) {
        Car car = cars.get(carId);
        if (car == null) {
            return null;
        }

        FuelEntry entry = new FuelEntry(liters, price, odometer);
        car.getFuelEntries().add(entry);
        return entry;
    }

    public FuelStatsResponse getFuelStats(Long carId) {
        Car car = cars.get(carId);
        if (car == null) {
            return null;
        }

        List<FuelEntry> entries = car.getFuelEntries();
        if (entries.isEmpty()) {
            return new FuelStatsResponse(0.0, 0.0, 0.0);
        }

        double totalFuel = entries.stream()
                .mapToDouble(FuelEntry::getLiters)
                .sum();

        double totalCost = entries.stream()
                .mapToDouble(FuelEntry::getPrice)
                .sum();

        double avgConsumption = 0.0;
        if (entries.size() >= 2) {
            int minOdometer = entries.stream()
                    .mapToInt(FuelEntry::getOdometer)
                    .min()
                    .orElse(0);
            int maxOdometer = entries.stream()
                    .mapToInt(FuelEntry::getOdometer)
                    .max()
                    .orElse(0);

            int distanceTraveled = maxOdometer - minOdometer;
            if (distanceTraveled > 0) {
                avgConsumption = (totalFuel / distanceTraveled) * 100;
            }
        }

        return new FuelStatsResponse(totalFuel, totalCost, avgConsumption);
    }
}