package com.example.BackendSilos.Controller;


import com.example.BackendSilos.Service.SiloService;
import com.example.BackendSilos.model.Silo;
import com.example.BackendSilos.repository.SiloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/silos")
public class SiloController {

    @Autowired
    private SiloService siloService;

    @GetMapping
    public List<Silo> getSilos() {
        return siloService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Silo> getSiloById(@PathVariable Long id) {
        return siloService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Silo createSilo(@RequestBody Silo silo) {
        return siloService.save(silo);
    }

    @PutMapping
    public ResponseEntity<Silo> actualizarSilo(@RequestBody Silo silo) {
        Silo siActualizado = siloService.updateSilo(silo);
        return ResponseEntity.ok(siActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSilo(@PathVariable Long id) {
        if (siloService.findById(id).isPresent()) {
            siloService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Optional<Silo>> findByCode(@PathVariable String code){
        Optional<Silo> silos = siloService.findByCode(code);
        if(silos.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(silos);
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Optional<Silo>> findByName(@PathVariable String name){
        Optional<Silo> silos = siloService.findByName(name);
        if(silos.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(silos);
        }
    }

    @GetMapping("/farmName/{farmName}")
    public ResponseEntity<Optional<Silo>> findByFarmName(@PathVariable String farmName){
        Optional<Silo> silos = siloService.findByFarmName(farmName);
        if(silos.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(silos);
        }
    }

    @GetMapping("/grainType/{grainType}")
    public ResponseEntity<Optional<Silo>> findByGrainType(@PathVariable String grainType){
        Optional<Silo> silos = siloService.findByGrainType(grainType);
        if(silos.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(silos);
        }
    }

}
