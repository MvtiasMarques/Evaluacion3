package com.colegio.practicas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa a una empresa donde se realizan practicas
 */
@Entity
@Table(name = "empresas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Empresa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(min = 2, max = 150)
    @Column(nullable = false, length = 150)
    private String nombre;
    
    @NotBlank(message = "El RUT de la empresa es obligatorio")
    @Column(nullable = false, unique = true, length = 15)
    private String rut;
    
    @NotBlank(message = "La direccion es obligatoria")
    @Column(nullable = false, length = 200)
    private String direccion;
    
    @NotBlank(message = "El telefono es obligatorio")
    @Column(nullable = false, length = 15)
    private String telefono;
    
    @Column(length = 100)
    private String email;
    
    @Column(length = 50)
    private String rubro; // ej: Tecnologia, Construccion, Salud, etc
    
    // Una empresa puede tener varias practicas
    @OneToMany(mappedBy = "empresa", cascade = CascadeType.ALL)
    private List<Practica> practicas = new ArrayList<>();
    
    public Empresa(String nombre, String rut, String direccion, String telefono, 
                  String email, String rubro) {
        this.nombre = nombre;
        this.rut = rut;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.rubro = rubro;
    }
}
