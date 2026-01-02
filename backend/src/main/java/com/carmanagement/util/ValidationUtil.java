package com.carmanagement.util;

import com.carmanagement.model.Car;
import com.carmanagement.model.FuelEntry;

import java.util.ArrayList;
import java.util.List;

public class ValidationUtil {
    
    private static final int MIN_YEAR = 1900;
    private static final int MAX_YEAR = 2100;

    /**
     * Validate car creation inputs
     * @return List of error messages, empty if valid
     */
    public static List<String> validateCarInput(String brand, String model, Integer year) {
        List<String> errors = new ArrayList<>();
        
        if (brand == null || brand.trim().isEmpty()) {
            errors.add("Brand is required and cannot be empty");
        }
        
        if (model == null || model.trim().isEmpty()) {
            errors.add("Model is required and cannot be empty");
        }
        
        if (year == null) {
            errors.add("Year is required");
        } else if (year < MIN_YEAR || year > MAX_YEAR) {
            errors.add("Year must be between " + MIN_YEAR + " and " + MAX_YEAR);
        }
        
        return errors;
    }

    /**
     * Validate fuel entry inputs
     * @return List of error messages, empty if valid
     */
    public static List<String> validateFuelEntryInput(Double liters, Double price, Integer odometer) {
        List<String> errors = new ArrayList<>();
        
        if (liters == null) {
            errors.add("Liters is required");
        } else if (liters <= 0) {
            errors.add("Liters must be greater than 0");
        }
        
        if (price == null) {
            errors.add("Price is required");
        } else if (price <= 0) {
            errors.add("Price must be greater than 0");
        }
        
        if (odometer == null) {
            errors.add("Odometer is required");
        } else if (odometer <= 0) {
            errors.add("Odometer must be greater than 0");
        }
        
        return errors;
    }

    /**
     * Validate odometer sequence (new reading must be greater than previous)
     * @return Error message if invalid, null if valid
     */
    public static String validateOdometerSequence(Car car, Integer newOdometer) {
        if (car.getFuelEntries().isEmpty()) {
            return null; // First entry, no validation needed
        }
        
        int maxOdometer = car.getFuelEntries().stream()
                .mapToInt(FuelEntry::getOdometer)
                .max()
                .orElse(0);
        
        if (newOdometer <= maxOdometer) {
            return "Odometer reading (" + newOdometer + 
                   ") must be greater than the last reading (" + maxOdometer + ")";
        }
        
        return null;
    }
}