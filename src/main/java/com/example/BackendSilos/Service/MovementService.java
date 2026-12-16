package com.example.BackendSilos.Service;

import com.example.BackendSilos.model.Movement;
import com.example.BackendSilos.model.Silo;
import com.example.BackendSilos.repository.MovementRepository;
import com.example.BackendSilos.repository.SiloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovementService {

    @Autowired
    private MovementRepository movementRepository;

    @Autowired
    private SiloRepository siloRepository;

    public List<Movement> findAll() {
        return movementRepository.findAll();
    }

    public Optional<Movement> findById(Long id) {
        return movementRepository.findById(id);
    }

    public Movement registrarMovimientoYActualizarSilo(Movement movement) {
        // 1. Guardar el movimiento recibido desde Android
        Movement savedMovement = movementRepository.save(movement);

        // 2. Buscar el silo afectado utilizando su CÓDIGO (Ej: "SILO-01") en lugar del ID numérico
        Optional<Silo> siloOpt = siloRepository.findByCode(movement.getSiloCode());
        if (siloOpt.isPresent()) {
            Silo silo = siloOpt.get();
            double nuevoNivel = silo.getCurrentLevelKg() != null ? silo.getCurrentLevelKg() : 0.0;

            // 3. Sumar si es CARGA, restar si es DESCARGA
            if ("CARGA".equalsIgnoreCase(movement.getType())) {
                nuevoNivel += movement.getAmountKg();
            } else {
                nuevoNivel = Math.max(0.0, nuevoNivel - movement.getAmountKg());
            }

            // 4. Actualizar y guardar el nuevo nivel del silo en la base de datos H2
            silo.setCurrentLevelKg(nuevoNivel);
            siloRepository.save(silo);
        }

        return savedMovement;
    }

    public Movement updateMovement(Movement movement) {
        return movementRepository.save(movement);
    }

    public void deleteById(Long id) {
        movementRepository.deleteById(id);
    }

}
