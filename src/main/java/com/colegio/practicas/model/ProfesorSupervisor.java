package com.colegio.practicas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa a un profesor supervisor
 */
@Entity
@Table(name = "profesores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorSupervisor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre del profesor es obligatorio")
    @Size(min = 3, max = 100)
    @Column(nullable = false, length = 100)
    private String nombreCompleto;
    
    @NotBlank(message = "El RUT es obligatorio")
    @Column(nullable = false, unique = true, length = 12)
    private String rut;
    
    @Email(message = "Debe ser un email valido")
    @NotBlank(message = "El email es obligatorio")
    @Column(nullable = false, unique = true)
    private String email;
    
    @NotBlank(message = "El telefono es obligatorio")
    @Column(length = 15)
    private String telefono;
    
    @Column(length = 100)
    private String especialidad;
    
    // Un profesor puede supervisar varias practicas
    @OneToMany(mappedBy = "profesorSupervisor", cascade = CascadeType.ALL)
    private List<Practica> practicasSupervisadas = new ArrayList<>();
    
    public ProfesorSupervisor(String nombreCompleto, String rut, String email, 
                             String telefono, String especialidad) {
        this.nombreCompleto = nombreCompleto;
        this.rut = rut;
        this.email = email;
        this.telefono = telefono;
        this.especialidad = especialidad;
    }
}
