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
 * Entidad que representa a un estudiante del colegio
 */
@Entity
@Table(name = "estudiantes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre completo es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombreCompleto;
    
    @NotBlank(message = "El RUT es obligatorio")
    @Column(nullable = false, unique = true, length = 12)
    private String rut;
    
    @NotBlank(message = "La carrera es obligatoria")
    @Column(nullable = false, length = 100)
    private String carrera;
    
    @Email(message = "Debe ser un email valido")
    @NotBlank(message = "El email es obligatorio")
    @Column(nullable = false, unique = true)
    private String email;
    
    @NotBlank(message = "El telefono es obligatorio")
    @Column(length = 15)
    private String telefono;
    
    @Column(length = 200)
    private String direccion;
    
    // Relacion con practicas (un estudiante puede tener varias practicas)
    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Practica> practicas = new ArrayList<>();
    
    // Constructor sin el id para facilitar la creacion
    public Estudiante(String nombreCompleto, String rut, String carrera, String email, 
                     String telefono, String direccion) {
        this.nombreCompleto = nombreCompleto;
        this.rut = rut;
        this.carrera = carrera;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }
}
