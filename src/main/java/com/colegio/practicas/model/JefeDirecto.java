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
 * Entidad que representa al jefe directo en la empresa
 */
@Entity
@Table(name = "jefes_directos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JefeDirecto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre del jefe directo es obligatorio")
    @Size(min = 3, max = 100)
    @Column(nullable = false, length = 100)
    private String nombreCompleto;
    
    @NotBlank(message = "El cargo es obligatorio")
    @Column(nullable = false, length = 100)
    private String cargo;
    
    @Email(message = "Debe ser un email valido")
    @Column(length = 100)
    private String email;
    
    @NotBlank(message = "El telefono es obligatorio")
    @Column(nullable = false, length = 15)
    private String telefono;
    
    @Column(length = 100)
    private String departamento;
    
    // Un jefe puede supervisar varias practicas
    @OneToMany(mappedBy = "jefeDirecto", cascade = CascadeType.ALL)
    private List<Practica> practicasSupervisadas = new ArrayList<>();
    
    public JefeDirecto(String nombreCompleto, String cargo, String email, 
                      String telefono, String departamento) {
        this.nombreCompleto = nombreCompleto;
        this.cargo = cargo;
        this.email = email;
        this.telefono = telefono;
        this.departamento = departamento;
    }
}
