package com.example.BackendSilos.Service;

import com.example.BackendSilos.model.SiloAlert;
import com.example.BackendSilos.repository.AlertRepository;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlertService {

    @Autowired
    private AlertRepository alertRepository;

    public List<SiloAlert> findAll() {
        return alertRepository.findAll();
    }

    public SiloAlert save(SiloAlert alert) {
        return alertRepository.save(alert);
    }

    public SiloAlert resolveAlert(String id) {
        Optional<SiloAlert> opt = alertRepository.findById(id);
        if(opt.isPresent()) {
            SiloAlert alert = opt.get();
            alert.setIsResolved(true);
            return alertRepository.save(alert);
        }
        return null;
    }

}
