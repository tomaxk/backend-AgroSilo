package com.example.BackendSilos.Service;

import com.example.BackendSilos.model.Silo;
import com.example.BackendSilos.repository.SiloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SiloService {

    @Autowired
    private SiloRepository siloRepository;

    public List<Silo> findAll() {
        return siloRepository.findAll();
    }

    public Optional<Silo> findById(Long id) {
        return siloRepository.findById(id);
    }

    public Silo save(Silo silo) {
        return siloRepository.save(silo);
    }

    public Silo updateSilo(Silo silo) {
        return siloRepository.save(silo);
    }

    public void deleteById(Long id) {
        siloRepository.deleteById(id);
    }

    public Optional<Silo> findByCode(String code) {
        return siloRepository.findByCode(code);
    }
    public Optional<Silo> findByName(String name) {
        return siloRepository.findByName(name);
    }

    public Optional<Silo> findByFarmName(String farmName) {
        return siloRepository.findByFarmName(farmName);
    }

    public Optional<Silo> findByGrainType(String grainType) {
        return siloRepository.findByGrainType(grainType);
    }

}
