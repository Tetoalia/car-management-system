package com.carmanagement.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Schema(description = "Car entity with fuel entries")
public class Car {
    
    @Schema(description = "Unique identifier of the car", example = "1")
    private Long id;
    
    @Schema(description = "Car brand/manufacturer", example = "Toyota", required = true)
    private String brand;
    
    @Schema(description = "Car model", example = "Corolla", required = true)
    private String model;
    
    @Schema(description = "Manufacturing year", example = "2018", required = true)
    private Integer year;
    
    @Schema(description = "List of fuel entries for this car")
    private List<FuelEntry> fuelEntries;

    public Car() {
        this.fuelEntries = Collections.synchronizedList(new ArrayList<>());
    }

    public Car(Long id, String brand, String model, Integer year) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.fuelEntries = Collections.synchronizedList(new ArrayList<>());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public List<FuelEntry> getFuelEntries() {
        return fuelEntries;
    }

    public void setFuelEntries(List<FuelEntry> fuelEntries) {
        this.fuelEntries = fuelEntries;
    }
}