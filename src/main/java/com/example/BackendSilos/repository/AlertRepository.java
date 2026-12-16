package com.example.BackendSilos.repository;

import com.example.BackendSilos.model.SiloAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertRepository extends JpaRepository<SiloAlert, String> {
}
