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
 * Controlador REST para operaciones de estudiantes
 * Los estudiantes pueden: Agregar y Leer practicas
 */
@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteController {
    
    @Autowired
    private PracticaService practicaService;
    
    /**
     * Endpoint para que un estudiante cree su practica
     * POST /api/estudiantes/practicas
     */
    @PostMapping("/practicas")
    public ResponseEntity<Map<String, Object>> crearPractica(@Valid @RequestBody PracticaDTO practicaDTO) {
        PracticaResponseDTO practica = practicaService.crearPractica(practicaDTO);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Practica creada exitosamente");
        response.put("practica", practica);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    /**
     * Endpoint para que un estudiante vea sus practicas
     * GET /api/estudiantes/{estudianteId}/practicas
     */
    @GetMapping("/{estudianteId}/practicas")
    public ResponseEntity<List<PracticaResponseDTO>> obtenerPracticasDelEstudiante(@PathVariable Long estudianteId) {
        List<PracticaResponseDTO> practicas = practicaService.obtenerPracticasPorEstudiante(estudianteId);
        return ResponseEntity.ok(practicas);
    }
    
    /**
     * Endpoint para que un estudiante vea una practica especifica
     * GET /api/estudiantes/practicas/{id}
     */
    @GetMapping("/practicas/{id}")
    public ResponseEntity<PracticaResponseDTO> obtenerPractica(@PathVariable Long id) {
        PracticaResponseDTO practica = practicaService.obtenerPracticaPorId(id);
        return ResponseEntity.ok(practica);
    }
}
