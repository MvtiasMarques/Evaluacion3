package com.colegio.practicas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorDTO {
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100)
    private String nombreCompleto;
    
    @NotBlank(message = "El RUT es obligatorio")
    private String rut;
    
    @Email(message = "Debe ser un email valido")
    @NotBlank(message = "El email es obligatorio")
    private String email;
    
    @NotBlank(message = "El telefono es obligatorio")
    private String telefono;
    
    private String especialidad;
}
