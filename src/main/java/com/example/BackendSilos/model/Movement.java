package com.example.BackendSilos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "movements")
public class Movement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String siloId;
    private String siloCode;
    private String type; //carga - descarga
    private Double amountKg;
    private Double previusLevelKg;
    private Double newLevelKg;
    private String timestamp;
    private String registeredBy;
    private String notes;

    public Movement() {}

    public Movement(String siloId, String siloCode, Double amountKg, String type, Double previusLevelKg, Double newLevelKg, String timestamp, String registeredBy, String notes) {
        this.siloId = siloId;
        this.siloCode = siloCode;
        this.amountKg = amountKg;
        this.type = type;
        this.previusLevelKg = previusLevelKg;
        this.newLevelKg = newLevelKg;
        this.timestamp = timestamp;
        this.registeredBy = registeredBy;
        this.notes = notes;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getAmountKg() {
        return amountKg;
    }

    public void setAmountKg(Double amountKg) {
        this.amountKg = amountKg;
    }

    public Double getPreviusLevelKg() {
        return previusLevelKg;
    }

    public void setPreviusLevelKg(Double previusLevelKg) {
        this.previusLevelKg = previusLevelKg;
    }

    public Double getNewLevelKg() {
        return newLevelKg;
    }

    public void setNewLevelKg(Double newLevelKg) {
        this.newLevelKg = newLevelKg;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getRegisteredBy() {
        return registeredBy;
    }

    public void setRegisteredBy(String registeredBy) {
        this.registeredBy = registeredBy;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
