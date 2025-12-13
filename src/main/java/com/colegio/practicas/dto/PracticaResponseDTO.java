package com.colegio.practicas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO para la respuesta con los datos completos de una practica
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PracticaResponseDTO {
    
    private Long id;
    private String nombreEstudiante;
    private String rutEstudiante;
    private String carreraEstudiante;
    private String nombreEmpresa;
    private String rutEmpresa;
    private String nombreJefeDirecto;
    private String cargoJefeDirecto;
    private String telefonoJefeDirecto;
    private String nombreProfesor;
    private String emailProfesor;
    private LocalDate fechaInicio;
    private LocalDate fechaTermino;
    private String descripcionActividades;
    private String observaciones;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}
