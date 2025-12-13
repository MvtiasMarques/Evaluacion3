package com.colegio.practicas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Controlador principal con informacion del sistema
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class HomeController {
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("aplicacion", "Sistema de Gestion de Practicas Profesionales");
        response.put("version", "1.0.0");
        response.put("descripcion", "Sistema para gestionar practicas profesionales de estudiantes");
        response.put("fecha", LocalDateTime.now());
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("estudiantes", "/api/estudiantes");
        endpoints.put("profesores", "/api/profesores");
        endpoints.put("gestion_estudiantes", "/api/gestion/estudiantes");
        endpoints.put("documentacion", "Ver README.md");
        
        response.put("endpoints_principales", endpoints);
        response.put("mensaje", "Sistema funcionando correctamente");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now().toString());
        return ResponseEntity.ok(response);
    }
}
