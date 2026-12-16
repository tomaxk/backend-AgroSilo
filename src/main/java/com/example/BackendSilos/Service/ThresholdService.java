package com.example.BackendSilos.Service;

import com.example.BackendSilos.model.AlertThresholdConfig;
import com.example.BackendSilos.repository.ThresholdRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ThresholdService {

    @Autowired
    private ThresholdRepository repository;

    public AlertThresholdConfig getConfig() {
        return repository.findById(1L).orElseGet(() -> {
            AlertThresholdConfig defaultConfig = new AlertThresholdConfig();
            return repository.save(defaultConfig);
        });
    }

    public AlertThresholdConfig updateConfig(AlertThresholdConfig newConfig) {
        AlertThresholdConfig config = getConfig();
        config.setWarningThresholdPercent(newConfig.getWarningThresholdPercent());
        config.setCriticalThresholdPercent(newConfig.getCriticalThresholdPercent());
        config.setNotificationsEnabled(newConfig.getNotificationsEnabled());
        return repository.save(config);
    }

}
