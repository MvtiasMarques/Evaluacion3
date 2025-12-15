package com.colegio.practicas.controller;

import com.colegio.practicas.dto.JefeDirectoDTO;
import com.colegio.practicas.model.JefeDirecto;
import com.colegio.practicas.repository.JefeDirectoRepository;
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
@RequestMapping("/api/gestion/jefes")
@CrossOrigin(origins = "*")
public class GestionJefeDirectoController {
    
    @Autowired
    private JefeDirectoRepository jefeRepository;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> crearJefeDirecto(@Valid @RequestBody JefeDirectoDTO dto) {
        JefeDirecto jefe = new JefeDirecto();
        jefe.setNombreCompleto(dto.getNombreCompleto());
        jefe.setCargo(dto.getCargo());
        jefe.setEmail(dto.getEmail());
        jefe.setTelefono(dto.getTelefono());
        jefe.setDepartamento(dto.getDepartamento());
        
        JefeDirecto jefeGuardado = jefeRepository.save(jefe);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Jefe Directo creado exitosamente");
        response.put("jefe", jefeGuardado);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<JefeDirecto>> obtenerTodosLosJefes() {
        return ResponseEntity.ok(jefeRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<JefeDirecto> obtenerJefePorId(@PathVariable Long id) {
        JefeDirecto jefe = jefeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Jefe Directo", "id", id));
        return ResponseEntity.ok(jefe);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizarJefeDirecto(
            @PathVariable Long id,
            @Valid @RequestBody JefeDirectoDTO dto) {
        
        JefeDirecto jefe = jefeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Jefe Directo", "id", id));
        
        jefe.setNombreCompleto(dto.getNombreCompleto());
        jefe.setCargo(dto.getCargo());
        jefe.setEmail(dto.getEmail());
        jefe.setTelefono(dto.getTelefono());
        jefe.setDepartamento(dto.getDepartamento());
        
        JefeDirecto jefeActualizado = jefeRepository.save(jefe);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Jefe Directo actualizado exitosamente");
        response.put("jefe", jefeActualizado);
        
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminarJefeDirecto(@PathVariable Long id) {
        JefeDirecto jefe = jefeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Jefe Directo", "id", id));
        
        jefeRepository.delete(jefe);
        
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Jefe Directo eliminado exitosamente");
        
        return ResponseEntity.ok(response);
    }
}
