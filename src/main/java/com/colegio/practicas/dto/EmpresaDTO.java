package com.colegio.practicas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaDTO {
    
    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(min = 2, max = 150)
    private String nombre;
    
    @NotBlank(message = "El RUT es obligatorio")
    private String rut;
    
    @NotBlank(message = "La direccion es obligatoria")
    private String direccion;
    
    @NotBlank(message = "El telefono es obligatorio")
    private String telefono;
    
    private String email;
    
    private String rubro;
}
