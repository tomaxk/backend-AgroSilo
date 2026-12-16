package com.example.BackendSilos.repository;

import com.example.BackendSilos.model.Silo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SiloRepository extends JpaRepository<Silo, Long> {
    Optional<Silo> findByCode(String code);
    Optional<Silo> findByName(String name);
    Optional<Silo> findByFarmName(String FarmName);
    Optional<Silo> findByGrainType(String grainType);

    Optional<Silo> Name(String name);
}
