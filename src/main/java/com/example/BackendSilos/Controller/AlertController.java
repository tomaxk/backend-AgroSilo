package com.example.BackendSilos.Controller;

import com.example.BackendSilos.Service.AlertService;
import com.example.BackendSilos.model.SiloAlert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    @Autowired
    private AlertService alertService;

    @GetMapping
    public List<SiloAlert> listar() {
        return alertService.findAll();
    }

    @PostMapping
    public SiloAlert crear(@RequestBody SiloAlert alert) {
        return alertService.save(alert);
    }

    @PutMapping("/{id}/resolve")
    public SiloAlert resolver(@PathVariable String id) {
        return alertService.resolveAlert(id);
    }

}
