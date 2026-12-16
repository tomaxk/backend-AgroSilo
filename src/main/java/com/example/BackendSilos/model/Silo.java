package com.example.BackendSilos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "silos")
public class Silo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String farmId;
    private String farmName;
    private String code;
    private String name;
    private String grainType;
    private Double capacityKg;
    private Double currentLevelKg;
    private Double warningThresholdPercent = 35.0;
    private Double criticalThresholdPercent = 20.0;
    private String lastUpdated;
    private Double dailyConsumptionKg = 850.0;
    private String location;

    public Silo(){}

    public Silo(String farmId, String farmName, String code, String name, String grainType, Double capacityKg, Double currentLevelKg, Double warningThresholdPercent, Double criticalThresholdPercent, String lastUpdated, Double dailyConsumptionKg, String location) {
        this.farmId = farmId;
        this.farmName = farmName;
        this.code = code;
        this.name = name;
        this.grainType = grainType;
        this.capacityKg = capacityKg;
        this.currentLevelKg = currentLevelKg;
        this.warningThresholdPercent = warningThresholdPercent;
        this.criticalThresholdPercent = criticalThresholdPercent;
        this.lastUpdated = lastUpdated;
        this.dailyConsumptionKg = dailyConsumptionKg;
        this.location = location;
    }

    public String getFarmID() {
        return farmId;
    }

    public void setFarmID(String farmID) {
        this.farmId = farmID;
    }

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGrainType() {
        return grainType;
    }

    public void setGrainType(String grainType) {
        this.grainType = grainType;
    }

    public Double getCapacityKg() {
        return capacityKg;
    }

    public void setCapacityKg(Double capacityKg) {
        this.capacityKg = capacityKg;
    }

    public Double getCurrentLevelKg() {
        return currentLevelKg;
    }

    public void setCurrentLevelKg(Double currentLevelKg) {
        this.currentLevelKg = currentLevelKg;
    }

    public Double getWarningThresholdPercent() {
        return warningThresholdPercent;
    }

    public void setWarningThresholdPercent(Double warningThresholdPercent) {
        this.warningThresholdPercent = warningThresholdPercent;
    }

    public Double getCriticalThresholdPercent() {
        return criticalThresholdPercent;
    }

    public void setCriticalThresholdPercent(Double criticalThresholdPercent) {
        this.criticalThresholdPercent = criticalThresholdPercent;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public Double getDailyConsumptionKg() {
        return dailyConsumptionKg;
    }

    public void setDailyConsumptionKg(Double dailyConsumptionKg) {
        this.dailyConsumptionKg = dailyConsumptionKg;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
