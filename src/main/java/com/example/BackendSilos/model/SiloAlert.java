package com.example.BackendSilos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "silo_alerts")
public class SiloAlert {

    @Id
    private String id;

    private String siloId;
    private String siloCode;
    private String farmName;
    private String grainType;
    private Double levelPercentage;
    private String status; // "NORMAL", "ADVERTENCIA", "CRITICO"
    private String message;
    private String timestamp;
    private boolean isResolved = false;

    public SiloAlert() {
    }

    public SiloAlert(String siloId, String siloCode, String farmName, String grainType, Double levelPercentage, String status, String message, String timestamp, boolean isResolved) {
        this.siloId = siloId;
        this.siloCode = siloCode;
        this.farmName = farmName;
        this.grainType = grainType;
        this.levelPercentage = levelPercentage;
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
        this.isResolved = isResolved;
    }

    public String getSiloId() {
        return siloId;
    }

    public void setSiloId(String siloId) {
        this.siloId = siloId;
    }

    public String getSiloCode() {
        return siloCode;
    }

    public void setSiloCode(String siloCode) {
        this.siloCode = siloCode;
    }

    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    public String getGrainType() {
        return grainType;
    }

    public void setGrainType(String grainType) {
        this.grainType = grainType;
    }

    public Double getLevelPercentage() {
        return levelPercentage;
    }

    public void setLevelPercentage(Double levelPercentage) {
        this.levelPercentage = levelPercentage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public boolean getIsResolved() {
        return isResolved;
    }

    public void setIsResolved(boolean resolved) {
        isResolved = resolved;
    }
}
