package com.carmanagement.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Fuel entry with consumption details")
public class FuelEntry {
    
    @Schema(description = "Amount of fuel in liters", example = "40.0", required = true)
    private Double liters;
    
    @Schema(description = "Total price paid", example = "52.5", required = true)
    private Double price;
    
    @Schema(description = "Odometer reading in kilometers", example = "45000", required = true)
    private Integer odometer;

    public FuelEntry() {}

    public FuelEntry(Double liters, Double price, Integer odometer) {
        this.liters = liters;
        this.price = price;
        this.odometer = odometer;
    }

    // Getters and Setters (keep as is)
    public Double getLiters() {
        return liters;
    }

    public void setLiters(Double liters) {
        this.liters = liters;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getOdometer() {
        return odometer;
    }

    public void setOdometer(Integer odometer) {
        this.odometer = odometer;
    }
}