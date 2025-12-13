package com.colegio.practicas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para crear una nueva practica
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PracticaDTO {
    
    @NotNull(message = "El ID del estudiante es obligatorio")
    private Long estudianteId;
    
    @NotNull(message = "El ID de la empresa es obligatoria")
    private Long empresaId;
    
    @NotNull(message = "El ID del jefe directo es obligatorio")
    private Long jefeDirectoId;
    
    @NotNull(message = "El ID del profesor supervisor es obligatorio")
    private Long profesorSupervisorId;
    
    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;
    
    @NotNull(message = "La fecha de termino es obligatoria")
    private LocalDate fechaTermino;
    
    @NotBlank(message = "La descripcion de actividades es obligatoria")
    private String descripcionActividades;
    
    private String observaciones;
    
    private String estado;
}
