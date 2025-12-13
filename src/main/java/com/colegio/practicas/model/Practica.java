package com.colegio.practicas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad principal que representa una practica profesional
 * Esta es la entidad central del sistema
 */
@Entity
@Table(name = "practicas")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Practica {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Relaciones con otras entidades
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id", nullable = false)
    @NotNull(message = "El estudiante es obligatorio")
    private Estudiante estudiante;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    @NotNull(message = "La empresa es obligatoria")
    private Empresa empresa;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jefe_directo_id", nullable = false)
    @NotNull(message = "El jefe directo es obligatorio")
    private JefeDirecto jefeDirecto;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_supervisor_id", nullable = false)
    @NotNull(message = "El profesor supervisor es obligatorio")
    private ProfesorSupervisor profesorSupervisor;
    
    // Datos de la practica
    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaInicio;
    
    @NotNull(message = "La fecha de termino es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaTermino;
    
    @NotBlank(message = "La descripcion de actividades es obligatoria")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcionActividades;
    
    @Column(columnDefinition = "TEXT")
    private String observaciones;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPractica estado = EstadoPractica.EN_PROCESO;
    
    // Auditoria - estos campos se llenan automaticamente
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;
    
    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime fechaActualizacion;
    
    /**
     * Enum para los estados posibles de una practica
     */
    public enum EstadoPractica {
        EN_PROCESO,
        COMPLETADA,
        CANCELADA,
        PENDIENTE_EVALUACION
    }
    
    // Constructor personalizado
    public Practica(Estudiante estudiante, Empresa empresa, JefeDirecto jefeDirecto,
                   ProfesorSupervisor profesorSupervisor, LocalDate fechaInicio,
                   LocalDate fechaTermino, String descripcionActividades) {
        this.estudiante = estudiante;
        this.empresa = empresa;
        this.jefeDirecto = jefeDirecto;
        this.profesorSupervisor = profesorSupervisor;
        this.fechaInicio = fechaInicio;
        this.fechaTermino = fechaTermino;
        this.descripcionActividades = descripcionActividades;
        this.estado = EstadoPractica.EN_PROCESO;
    }
}
