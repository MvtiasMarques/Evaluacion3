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
public class JefeDirectoDTO {
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100)
    private String nombreCompleto;
    
    @NotBlank(message = "El cargo es obligatorio")
    private String cargo;
    
    @Email(message = "Debe ser un email valido")
    private String email;
    
    @NotBlank(message = "El telefono es obligatorio")
    private String telefono;
    
    private String departamento;
}
