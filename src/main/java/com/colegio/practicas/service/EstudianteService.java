package com.colegio.practicas.service;

import com.colegio.practicas.dto.EstudianteDTO;
import com.colegio.practicas.exception.ResourceNotFoundException;
import com.colegio.practicas.model.Estudiante;
import com.colegio.practicas.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para gestionar estudiantes
 */
@Service
@Transactional
public class EstudianteService {
    
    @Autowired
    private EstudianteRepository estudianteRepository;
    
    public Estudiante crearEstudiante(EstudianteDTO dto) {
        // Verificar si ya existe un estudiante con ese RUT o email
        if (estudianteRepository.existsByRut(dto.getRut())) {
            throw new IllegalArgumentException("Ya existe un estudiante con el RUT: " + dto.getRut());
        }
        if (estudianteRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Ya existe un estudiante con el email: " + dto.getEmail());
        }
        
        Estudiante estudiante = new Estudiante();
        estudiante.setNombreCompleto(dto.getNombreCompleto());
        estudiante.setRut(dto.getRut());
        estudiante.setCarrera(dto.getCarrera());
        estudiante.setEmail(dto.getEmail());
        estudiante.setTelefono(dto.getTelefono());
        estudiante.setDireccion(dto.getDireccion());
        
        return estudianteRepository.save(estudiante);
    }
    
    @Transactional(readOnly = true)
    public List<Estudiante> obtenerTodosLosEstudiantes() {
        return estudianteRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Estudiante obtenerEstudiantePorId(Long id) {
        return estudianteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Estudiante", "id", id));
    }
    
    @Transactional(readOnly = true)
    public Estudiante obtenerEstudiantePorRut(String rut) {
        return estudianteRepository.findByRut(rut)
            .orElseThrow(() -> new ResourceNotFoundException("Estudiante", "rut", rut));
    }
    
    public Estudiante actualizarEstudiante(Long id, EstudianteDTO dto) {
        Estudiante estudiante = obtenerEstudiantePorId(id);
        
        estudiante.setNombreCompleto(dto.getNombreCompleto());
        estudiante.setCarrera(dto.getCarrera());
        estudiante.setEmail(dto.getEmail());
        estudiante.setTelefono(dto.getTelefono());
        estudiante.setDireccion(dto.getDireccion());
        
        return estudianteRepository.save(estudiante);
    }
    
    public void eliminarEstudiante(Long id) {
        Estudiante estudiante = obtenerEstudiantePorId(id);
        estudianteRepository.delete(estudiante);
    }
}
