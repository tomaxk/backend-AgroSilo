package com.example.BackendSilos.Controller;

import com.example.BackendSilos.Service.MovementService;
import com.example.BackendSilos.model.Movement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
public class MovementController {

    @Autowired
    private MovementService movementService;

    @GetMapping
    public List<Movement> getMovement() {
        return movementService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movement> getMovementById(@PathVariable Long id){
        return movementService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Movement createMovement(@RequestBody Movement movement) {
        return movementService.registrarMovimientoYActualizarSilo(movement);
    }

    @PutMapping
    public ResponseEntity<Movement> actualizarMovement (@RequestBody Movement movement) {
        Movement moActualizado = movementService.updateMovement(movement);
        return ResponseEntity.ok(moActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovement(@PathVariable Long id) {
        if (movementService.findById(id).isPresent()) {
            movementService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
