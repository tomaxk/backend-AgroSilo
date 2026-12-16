package com.example.BackendSilos.repository;

import com.example.BackendSilos.model.AlertThresholdConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThresholdRepository extends JpaRepository<AlertThresholdConfig, Long> {
}
