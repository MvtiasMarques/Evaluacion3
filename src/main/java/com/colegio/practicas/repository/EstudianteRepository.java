package com.colegio.practicas.repository;

import com.colegio.practicas.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Estudiante
 * Spring Data JPA genera automaticamente las implementaciones
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    
    // Metodos personalizados de busqueda
    Optional<Estudiante> findByRut(String rut);
    
    Optional<Estudiante> findByEmail(String email);
    
    boolean existsByRut(String rut);
    
    boolean existsByEmail(String email);
}
