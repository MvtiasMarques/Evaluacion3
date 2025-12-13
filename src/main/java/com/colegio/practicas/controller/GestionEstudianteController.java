package com.colegio.practicas.controller;

import com.colegio.practicas.dto.EstudianteDTO;
import com.colegio.practicas.model.Estudiante;
import com.colegio.practicas.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestionar estudiantes (CRUD completo)
 */
@RestController
@RequestMapping("/api/gestion/estudiantes")
@CrossOrigin(origins = "*")
public class GestionEstudianteController {
    
    @Autowired
    private EstudianteService estudianteService;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> crearEstudiante(@Valid @RequestBody EstudianteDTO estudianteDTO) {
        Estudiante estudiante = estudianteService.crearEstudiante(estudianteDTO);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Estudiante creado exitosamente");
        response.put("estudiante", estudiante);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Estudiante>> obtenerTodosLosEstudiantes() {
        return ResponseEntity.ok(estudianteService.obtenerTodosLosEstudiantes());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerEstudiantePorId(@PathVariable Long id) {
        return ResponseEntity.ok(estudianteService.obtenerEstudiantePorId(id));
    }
    
    @GetMapping("/rut/{rut}")
    public ResponseEntity<Estudiante> obtenerEstudiantePorRut(@PathVariable String rut) {
        return ResponseEntity.ok(estudianteService.obtenerEstudiantePorRut(rut));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizarEstudiante(
            @PathVariable Long id,
            @Valid @RequestBody EstudianteDTO estudianteDTO) {
        
        Estudiante estudiante = estudianteService.actualizarEstudiante(id, estudianteDTO);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Estudiante actualizado exitosamente");
        response.put("estudiante", estudiante);
        
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminarEstudiante(@PathVariable Long id) {
        estudianteService.eliminarEstudiante(id);
        
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Estudiante eliminado exitosamente");
        
        return ResponseEntity.ok(response);
    }
}
