package com.example.BackendSilos;

import com.example.BackendSilos.model.Farm;
import com.example.BackendSilos.model.Silo;
import com.example.BackendSilos.repository.FarmRepository;
import com.example.BackendSilos.repository.SiloRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BackendSilosApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendSilosApplication.class, args);
	}

	//datos de prueba

	@Bean
	public CommandLineRunner initData(FarmRepository farmRepository, SiloRepository siloRepository) {
		return args -> {
			// 1. Cargar las 3 granjas originales
			if (farmRepository.count() == 0) {
				farmRepository.save(new Farm("Granja Don Pedro", "Melipilla, Región Metropolitana", "Carlos Mendoza", 3));
				farmRepository.save(new Farm("Granja Santa Rosa", "Rancagua, Región de O'Higgins", "María José Silva", 3));
				farmRepository.save(new Farm("Granja El Roble", "Curicó, Región del Maule", "Roberto Gómez", 2));
			}

			// 2. Cargar los 8 silos originales
			if (siloRepository.count() == 0) {
				siloRepository.save(new Silo("F-101", "Granja Don Pedro", "SILO-01", "Silo Norte #1", "Maíz Concentrado", 50000.0, 42000.0, 35.0, 20.0, "2025-05-20", 1200.0, "Zona A"));
				siloRepository.save(new Silo("F-101", "Granja Don Pedro", "SILO-02", "Silo Norte #2", "Alimento Crecimiento", 40000.0, 11000.0, 35.0, 20.0, "2025-05-20", 950.0, "Zona B"));
				siloRepository.save(new Silo("F-101", "Granja Don Pedro", "SILO-03", "Silo Sur #1", "Soya Harina", 35000.0, 5200.0, 35.0, 20.0, "2025-05-20", 800.0, "Zona C"));

				siloRepository.save(new Silo("F-102", "Granja Santa Rosa", "SILO-04", "Silo Central A", "Feed Multivitamínico", 60000.0, 51000.0, 35.0, 20.0, "2025-05-20", 1500.0, "Zona D"));
				siloRepository.save(new Silo("F-102", "Granja Santa Rosa", "SILO-05", "Silo Central B", "Alimento Iniciación", 45000.0, 14500.0, 35.0, 20.0, "2025-05-20", 1100.0, "Zona E"));
				siloRepository.save(new Silo("F-102", "Granja Santa Rosa", "SILO-06", "Silo Reserva", "Maíz Partidazo", 30000.0, 4500.0, 35.0, 20.0, "2025-05-20", 700.0, "Zona F"));

				siloRepository.save(new Silo("F-103", "Granja El Roble", "SILO-07", "Silo Cordillera 1", "Alimento Engorda", 55000.0, 48000.0, 35.0, 20.0, "2025-05-20", 1300.0, "Zona G"));
				siloRepository.save(new Silo("F-103", "Granja El Roble", "SILO-08", "Silo Cordillera 2", "Núcleo Proteico", 25000.0, 21000.0, 35.0, 20.0, "2025-05-20", 600.0, "Zona H"));
			}
		};
	}

}
