package com.example.BackendSilos.Controller;

import com.example.BackendSilos.Service.ThresholdService;
import com.example.BackendSilos.model.AlertThresholdConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/thresholds")
public class ThresholdController {

    @Autowired
    private ThresholdService thresholdService;

    @GetMapping
    public AlertThresholdConfig getConfig() {
        return thresholdService.getConfig();
    }

    @PutMapping
    public AlertThresholdConfig updateConfig(@RequestBody AlertThresholdConfig config) {
        return thresholdService.updateConfig(config);
    }

}
