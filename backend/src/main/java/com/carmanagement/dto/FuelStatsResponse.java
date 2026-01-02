package com.carmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Fuel consumption statistics")
public class FuelStatsResponse {
    
    @Schema(description = "Total fuel consumed in liters", example = "120.0")
    private Double totalFuel;
    
    @Schema(description = "Total cost spent on fuel", example = "155.00")
    private Double totalCost;
    
    @Schema(description = "Average fuel consumption per 100km", example = "6.4")
    private Double avgConsumptionPer100Km;

    public FuelStatsResponse(Double totalFuel, Double totalCost, Double avgConsumptionPer100Km) {
        this.totalFuel = totalFuel;
        this.totalCost = totalCost;
        this.avgConsumptionPer100Km = avgConsumptionPer100Km;
    }

    // Getters and Setters (keep as is)
    public Double getTotalFuel() {
        return totalFuel;
    }

    public void setTotalFuel(Double totalFuel) {
        this.totalFuel = totalFuel;
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Double totalCost) {
        this.totalCost = totalCost;
    }

    public Double getAvgConsumptionPer100Km() {
        return avgConsumptionPer100Km;
    }

    public void setAvgConsumptionPer100Km(Double avgConsumptionPer100Km) {
        this.avgConsumptionPer100Km = avgConsumptionPer100Km;
    }
}