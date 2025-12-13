package com.colegio.practicas.controller;

import com.colegio.practicas.dto.PracticaDTO;
import com.colegio.practicas.dto.PracticaResponseDTO;
import com.colegio.practicas.service.PracticaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para operaciones de profesores
 * Los profesores pueden: Agregar, Leer, Actualizar y Eliminar practicas
 */
@RestController
@RequestMapping("/api/profesores")
@CrossOrigin(origins = "*")
public class ProfesorController {
    
    @Autowired
    private PracticaService practicaService;
    
    /**
     * Endpoint para que un profesor cree una practica
     * POST /api/profesores/practicas
     */
    @PostMapping("/practicas")
    public ResponseEntity<Map<String, Object>> crearPractica(@Valid @RequestBody PracticaDTO practicaDTO) {
        PracticaResponseDTO practica = practicaService.crearPractica(practicaDTO);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Practica creada exitosamente por el profesor");
        response.put("practica", practica);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    /**
     * Endpoint para que un profesor vea todas las practicas
     * GET /api/profesores/practicas
     */
    @GetMapping("/practicas")
    public ResponseEntity<List<PracticaResponseDTO>> obtenerTodasLasPracticas() {
        List<PracticaResponseDTO> practicas = practicaService.obtenerTodasLasPracticas();
        return ResponseEntity.ok(practicas);
    }
    
    /**
     * Endpoint para que un profesor vea una practica especifica
     * GET /api/profesores/practicas/{id}
     */
    @GetMapping("/practicas/{id}")
    public ResponseEntity<PracticaResponseDTO> obtenerPractica(@PathVariable Long id) {
        PracticaResponseDTO practica = practicaService.obtenerPracticaPorId(id);
        return ResponseEntity.ok(practica);
    }
    
    /**
     * Endpoint para que un profesor actualice una practica
     * PUT /api/profesores/practicas/{id}
     */
    @PutMapping("/practicas/{id}")
    public ResponseEntity<Map<String, Object>> actualizarPractica(
            @PathVariable Long id,
            @Valid @RequestBody PracticaDTO practicaDTO) {
        
        // El parametro 'true' indica que es un profesor
        PracticaResponseDTO practica = practicaService.actualizarPractica(id, practicaDTO, true);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Practica actualizada exitosamente");
        response.put("practica", practica);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Endpoint para que un profesor elimine una practica
     * DELETE /api/profesores/practicas/{id}
     */
    @DeleteMapping("/practicas/{id}")
    public ResponseEntity<Map<String, String>> eliminarPractica(@PathVariable Long id) {
        // El parametro 'true' indica que es un profesor
        practicaService.eliminarPractica(id, true);
        
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Practica eliminada exitosamente");
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Endpoint para obtener practicas de un estudiante especifico
     * GET /api/profesores/estudiantes/{estudianteId}/practicas
     */
    @GetMapping("/estudiantes/{estudianteId}/practicas")
    public ResponseEntity<List<PracticaResponseDTO>> obtenerPracticasDeEstudiante(@PathVariable Long estudianteId) {
        List<PracticaResponseDTO> practicas = practicaService.obtenerPracticasPorEstudiante(estudianteId);
        return ResponseEntity.ok(practicas);
    }
}
