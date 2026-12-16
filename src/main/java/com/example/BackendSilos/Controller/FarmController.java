package com.example.BackendSilos.Controller;

import com.example.BackendSilos.Service.FarmService;
import com.example.BackendSilos.model.Farm;
import com.example.BackendSilos.model.Silo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farms")
public class FarmController {

    @Autowired
    private FarmService farmService;

    @GetMapping
    public List<Farm> getFarms() {
        return farmService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Farm> getFarmById(@PathVariable Long id){
        return farmService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Farm crearFarm(@RequestBody Farm farm) {
        return farmService.save(farm);
    }

    @PutMapping
    public ResponseEntity<Farm> actualizarFarm (@RequestBody Farm farm) {
        Farm farmActualizado = farmService.updateFarm(farm);
        return ResponseEntity.ok(farmActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFarm(@PathVariable Long id) {
        if (farmService.findById(id).isPresent()) {
            farmService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
