package com.colegio.practicas.repository;

import com.colegio.practicas.model.Practica;
import com.colegio.practicas.model.Practica.EstadoPractica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Practica
 */
@Repository
public interface PracticaRepository extends JpaRepository<Practica, Long> {
    
    // Buscar practicas por estudiante
    List<Practica> findByEstudianteId(Long estudianteId);
    
    // Buscar practicas por empresa
    List<Practica> findByEmpresaId(Long empresaId);
    
    // Buscar practicas por profesor supervisor
    List<Practica> findByProfesorSupervisorId(Long profesorId);
    
    // Buscar practicas por estado
    List<Practica> findByEstado(EstadoPractica estado);
    
    // Query personalizada para buscar practicas de un estudiante por su RUT
    @Query("SELECT p FROM Practica p WHERE p.estudiante.rut = :rut")
    List<Practica> findPracticasByEstudianteRut(@Param("rut") String rut);
    
    // Buscar todas las practicas ordenadas por fecha de creacion
    List<Practica> findAllByOrderByFechaCreacionDesc();
}
