package com.carmanagement.dto;

public class FuelStatsResponse {
    private Double totalFuel;
    private Double totalCost;
    private Double avgConsumptionPer100Km;

    public FuelStatsResponse(Double totalFuel, Double totalCost, Double avgConsumptionPer100Km) {
        this.totalFuel = totalFuel;
        this.totalCost = totalCost;
        this.avgConsumptionPer100Km = avgConsumptionPer100Km;
    }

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