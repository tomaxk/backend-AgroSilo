package com.example.BackendSilos.Service;

import com.example.BackendSilos.model.Farm;
import com.example.BackendSilos.model.Silo;
import com.example.BackendSilos.repository.FarmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FarmService {

    @Autowired
    private FarmRepository farmRepository;

    public List<Farm> findAll() {
        return farmRepository.findAll();
    }

    public Optional<Farm> findById(Long id) {
        return farmRepository.findById(id);
    }

    public Farm save(Farm farm) {
        return farmRepository.save(farm);
    }

    public Farm updateFarm(Farm farm) {
        return farmRepository.save(farm);
    }

    public void deleteById(Long id) {
        farmRepository.deleteById(id);
    }

}
