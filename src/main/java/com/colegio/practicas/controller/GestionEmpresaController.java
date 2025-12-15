package com.colegio.practicas.controller;

import com.colegio.practicas.dto.EmpresaDTO;
import com.colegio.practicas.model.Empresa;
import com.colegio.practicas.repository.EmpresaRepository;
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
@RequestMapping("/api/gestion/empresas")
@CrossOrigin(origins = "*")
public class GestionEmpresaController {
    
    @Autowired
    private EmpresaRepository empresaRepository;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> crearEmpresa(@Valid @RequestBody EmpresaDTO dto) {
        if (empresaRepository.existsByRut(dto.getRut())) {
            throw new IllegalArgumentException("Ya existe una empresa con el RUT: " + dto.getRut());
        }
        
        Empresa empresa = new Empresa();
        empresa.setNombre(dto.getNombre());
        empresa.setRut(dto.getRut());
        empresa.setDireccion(dto.getDireccion());
        empresa.setTelefono(dto.getTelefono());
        empresa.setEmail(dto.getEmail());
        empresa.setRubro(dto.getRubro());
        
        Empresa empresaGuardada = empresaRepository.save(empresa);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Empresa creada exitosamente");
        response.put("empresa", empresaGuardada);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Empresa>> obtenerTodasLasEmpresas() {
        return ResponseEntity.ok(empresaRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> obtenerEmpresaPorId(@PathVariable Long id) {
        Empresa empresa = empresaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Empresa", "id", id));
        return ResponseEntity.ok(empresa);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizarEmpresa(
            @PathVariable Long id,
            @Valid @RequestBody EmpresaDTO dto) {
        
        Empresa empresa = empresaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Empresa", "id", id));
        
        empresa.setNombre(dto.getNombre());
        empresa.setDireccion(dto.getDireccion());
        empresa.setTelefono(dto.getTelefono());
        empresa.setEmail(dto.getEmail());
        empresa.setRubro(dto.getRubro());
        
        Empresa empresaActualizada = empresaRepository.save(empresa);
        
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Empresa actualizada exitosamente");
        response.put("empresa", empresaActualizada);
        
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminarEmpresa(@PathVariable Long id) {
        Empresa empresa = empresaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Empresa", "id", id));
        
        empresaRepository.delete(empresa);
        
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Empresa eliminada exitosamente");
        
        return ResponseEntity.ok(response);
    }
}
