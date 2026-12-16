package com.example.BackendSilos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "threshold_config")
public class AlertThresholdConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double warningThresholdPercent = 35.0; // Double con mayúscula
    private Double criticalThresholdPercent = 20.0; // Double con mayúscula
    private Boolean notificationsEnabled = true;

    public AlertThresholdConfig() {
    }

    public AlertThresholdConfig(Double warningThresholdPercent, Double criticalThresholdPercent, Boolean notificationsEnabled) {
        this.warningThresholdPercent = warningThresholdPercent;
        this.criticalThresholdPercent = criticalThresholdPercent;
        this.notificationsEnabled = notificationsEnabled;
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

    public Boolean getNotificationsEnabled() {
        return notificationsEnabled;
    }

    public void setNotificationsEnabled(Boolean notificationsEnabled) {
        this.notificationsEnabled = notificationsEnabled;
    }
}
