package com.colegio.practicas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para crear/actualizar un estudiante
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteDTO {
    
    @NotBlank(message = "El nombre completo es obligatorio")
    @Size(min = 3, max = 100)
    private String nombreCompleto;
    
    @NotBlank(message = "El RUT es obligatorio")
    private String rut;
    
    @NotBlank(message = "La carrera es obligatoria")
    private String carrera;
    
    @Email(message = "Debe ser un email valido")
    @NotBlank(message = "El email es obligatorio")
    private String email;
    
    @NotBlank(message = "El telefono es obligatorio")
    private String telefono;
    
    private String direccion;
}
