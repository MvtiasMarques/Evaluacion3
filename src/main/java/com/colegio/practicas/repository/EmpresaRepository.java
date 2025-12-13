package com.colegio.practicas.repository;

import com.colegio.practicas.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Empresa
 */
@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    
    Optional<Empresa> findByRut(String rut);
    
    Optional<Empresa> findByNombre(String nombre);
    
    boolean existsByRut(String rut);
}
