package com.colegio.practicas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Clase principal de la aplicacion
 * Sistema de gestion de practicas profesionales
 */
@SpringBootApplication
@EnableJpaAuditing
public class GestionPracticasApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionPracticasApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("Sistema de Gestion de Practicas Profesionales");
        System.out.println("Aplicacion iniciada correctamente!");
        System.out.println("Accede a: http://localhost:8080");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("==============================================\n");
    }
}
