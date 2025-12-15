package com.colegio.practicas.controller;

import com.colegio.practicas.dto.ProfesorDTO;
import com.colegio.practicas.model.ProfesorSupervisor;
import com.colegio.practicas.repository.ProfesorSupervisorRepository;
import com.colegio.practicas.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/gestion/profesores")
@CrossOrigin(origins = "*")
public class GestionProfesorController {
    
    @Autowired
    private ProfesorSupervisorRepository profesorRepository;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> crearProfesor(@Valid @RequestBody ProfesorDTO dto) {
        if (profesorRepository.existsByRut(dto.getRut())) {
            throw new IllegalArgumentException("Ya existe un profesor con el RUT: " + dto.getRut());
        }
        if (profesorRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Ya existe un profesor con el email: " + dto.getEmail());
        }
        
        ProfesorSupervisor profesor = new ProfesorSupervisor();
        profesor.setNombreCompleto(dto.getNombreCompleto());
        profesor.setRut(dto.getRut());
        profesor.setEmail(dto.getEmail());
        profesor.setTelefono(dto.getTelefono());
        profesor.setEspecialidad(dto.getEspecialidad());
        
        ProfesorSupervisor profesorGuardado = profesorRepository.save(profesor);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Profesor creado exitosamente");
        response.put("profesor", profesorGuardado);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<ProfesorSupervisor>> obtenerTodosLosProfesores() {
        return ResponseEntity.ok(profesorRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProfesorSupervisor> obtenerProfesorPorId(@PathVariable Long id) {
        ProfesorSupervisor profesor = profesorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Profesor", "id", id));
        return ResponseEntity.ok(profesor);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizarProfesor(
            @PathVariable Long id,
            @Valid @RequestBody ProfesorDTO dto) {
        
        ProfesorSupervisor profesor = profesorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Profesor", "id", id));
        
        profesor.setNombreCompleto(dto.getNombreCompleto());
        profesor.setEmail(dto.getEmail());
        profesor.setTelefono(dto.getTelefono());
        profesor.setEspecialidad(dto.getEspecialidad());
        
        ProfesorSupervisor profesorActualizado = profesorRepository.save(profesor);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Profesor actualizado exitosamente");
        response.put("profesor", profesorActualizado);
        
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminarProfesor(@PathVariable Long id) {
        ProfesorSupervisor profesor = profesorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Profesor", "id", id));
        
        profesorRepository.delete(profesor);
        
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Profesor eliminado exitosamente");
        
        return ResponseEntity.ok(response);
    }
}
