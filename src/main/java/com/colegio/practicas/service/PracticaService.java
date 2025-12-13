package com.colegio.practicas.service;

import com.colegio.practicas.dto.PracticaDTO;
import com.colegio.practicas.dto.PracticaResponseDTO;
import com.colegio.practicas.exception.ResourceNotFoundException;
import com.colegio.practicas.exception.UnauthorizedException;
import com.colegio.practicas.model.*;
import com.colegio.practicas.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestionar las practicas profesionales
 * Contiene la logica de negocio y manejo de transacciones
 */
@Service
@Transactional
public class PracticaService {
    
    @Autowired
    private PracticaRepository practicaRepository;
    
    @Autowired
    private EstudianteRepository estudianteRepository;
    
    @Autowired
    private EmpresaRepository empresaRepository;
    
    @Autowired
    private JefeDirectoRepository jefeDirectoRepository;
    
    @Autowired
    private ProfesorSupervisorRepository profesorRepository;
    
    /**
     * Crear una nueva practica (disponible para estudiantes y profesores)
     */
    public PracticaResponseDTO crearPractica(PracticaDTO practicaDTO) {
        // Validar que todas las entidades relacionadas existen
        Estudiante estudiante = estudianteRepository.findById(practicaDTO.getEstudianteId())
            .orElseThrow(() -> new ResourceNotFoundException("Estudiante", "id", practicaDTO.getEstudianteId()));
        
        Empresa empresa = empresaRepository.findById(practicaDTO.getEmpresaId())
            .orElseThrow(() -> new ResourceNotFoundException("Empresa", "id", practicaDTO.getEmpresaId()));
        
        JefeDirecto jefeDirecto = jefeDirectoRepository.findById(practicaDTO.getJefeDirectoId())
            .orElseThrow(() -> new ResourceNotFoundException("Jefe Directo", "id", practicaDTO.getJefeDirectoId()));
        
        ProfesorSupervisor profesor = profesorRepository.findById(practicaDTO.getProfesorSupervisorId())
            .orElseThrow(() -> new ResourceNotFoundException("Profesor Supervisor", "id", practicaDTO.getProfesorSupervisorId()));
        
        // Crear la practica
        Practica practica = new Practica();
        practica.setEstudiante(estudiante);
        practica.setEmpresa(empresa);
        practica.setJefeDirecto(jefeDirecto);
        practica.setProfesorSupervisor(profesor);
        practica.setFechaInicio(practicaDTO.getFechaInicio());
        practica.setFechaTermino(practicaDTO.getFechaTermino());
        practica.setDescripcionActividades(practicaDTO.getDescripcionActividades());
        practica.setObservaciones(practicaDTO.getObservaciones());
        
        // Establecer el estado si se proporciona
        if (practicaDTO.getEstado() != null && !practicaDTO.getEstado().isEmpty()) {
            practica.setEstado(Practica.EstadoPractica.valueOf(practicaDTO.getEstado()));
        } else {
            practica.setEstado(Practica.EstadoPractica.EN_PROCESO);
        }
        
        Practica practicaGuardada = practicaRepository.save(practica);
        return convertirAResponseDTO(practicaGuardada);
    }
    
    /**
     * Obtener todas las practicas (disponible para profesores)
     */
    @Transactional(readOnly = true)
    public List<PracticaResponseDTO> obtenerTodasLasPracticas() {
        return practicaRepository.findAllByOrderByFechaCreacionDesc()
            .stream()
            .map(this::convertirAResponseDTO)
            .collect(Collectors.toList());
    }
    
    /**
     * Obtener una practica por ID
     */
    @Transactional(readOnly = true)
    public PracticaResponseDTO obtenerPracticaPorId(Long id) {
        Practica practica = practicaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Practica", "id", id));
        return convertirAResponseDTO(practica);
    }
    
    /**
     * Obtener practicas de un estudiante especifico
     */
    @Transactional(readOnly = true)
    public List<PracticaResponseDTO> obtenerPracticasPorEstudiante(Long estudianteId) {
        return practicaRepository.findByEstudianteId(estudianteId)
            .stream()
            .map(this::convertirAResponseDTO)
            .collect(Collectors.toList());
    }
    
    /**
     * Actualizar una practica (solo profesores)
     */
    public PracticaResponseDTO actualizarPractica(Long id, PracticaDTO practicaDTO, boolean esProfesor) {
        if (!esProfesor) {
            throw new UnauthorizedException("Solo los profesores pueden actualizar practicas");
        }
        
        Practica practica = practicaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Practica", "id", id));
        
        // Actualizar campos
        if (practicaDTO.getEstudianteId() != null) {
            Estudiante estudiante = estudianteRepository.findById(practicaDTO.getEstudianteId())
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante", "id", practicaDTO.getEstudianteId()));
            practica.setEstudiante(estudiante);
        }
        
        if (practicaDTO.getEmpresaId() != null) {
            Empresa empresa = empresaRepository.findById(practicaDTO.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa", "id", practicaDTO.getEmpresaId()));
            practica.setEmpresa(empresa);
        }
        
        if (practicaDTO.getJefeDirectoId() != null) {
            JefeDirecto jefeDirecto = jefeDirectoRepository.findById(practicaDTO.getJefeDirectoId())
                .orElseThrow(() -> new ResourceNotFoundException("Jefe Directo", "id", practicaDTO.getJefeDirectoId()));
            practica.setJefeDirecto(jefeDirecto);
        }
        
        if (practicaDTO.getProfesorSupervisorId() != null) {
            ProfesorSupervisor profesor = profesorRepository.findById(practicaDTO.getProfesorSupervisorId())
                .orElseThrow(() -> new ResourceNotFoundException("Profesor Supervisor", "id", practicaDTO.getProfesorSupervisorId()));
            practica.setProfesorSupervisor(profesor);
        }
        
        if (practicaDTO.getFechaInicio() != null) {
            practica.setFechaInicio(practicaDTO.getFechaInicio());
        }
        
        if (practicaDTO.getFechaTermino() != null) {
            practica.setFechaTermino(practicaDTO.getFechaTermino());
        }
        
        if (practicaDTO.getDescripcionActividades() != null) {
            practica.setDescripcionActividades(practicaDTO.getDescripcionActividades());
        }
        
        if (practicaDTO.getObservaciones() != null) {
            practica.setObservaciones(practicaDTO.getObservaciones());
        }
        
        if (practicaDTO.getEstado() != null && !practicaDTO.getEstado().isEmpty()) {
            practica.setEstado(Practica.EstadoPractica.valueOf(practicaDTO.getEstado()));
        }
        
        Practica practicaActualizada = practicaRepository.save(practica);
        return convertirAResponseDTO(practicaActualizada);
    }
    
    /**
     * Eliminar una practica (solo profesores)
     */
    public void eliminarPractica(Long id, boolean esProfesor) {
        if (!esProfesor) {
            throw new UnauthorizedException("Solo los profesores pueden eliminar practicas");
        }
        
        Practica practica = practicaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Practica", "id", id));
        
        practicaRepository.delete(practica);
    }
    
    /**
     * Metodo helper para convertir Practica a PracticaResponseDTO
     */
    private PracticaResponseDTO convertirAResponseDTO(Practica practica) {
        PracticaResponseDTO dto = new PracticaResponseDTO();
        dto.setId(practica.getId());
        dto.setNombreEstudiante(practica.getEstudiante().getNombreCompleto());
        dto.setRutEstudiante(practica.getEstudiante().getRut());
        dto.setCarreraEstudiante(practica.getEstudiante().getCarrera());
        dto.setNombreEmpresa(practica.getEmpresa().getNombre());
        dto.setRutEmpresa(practica.getEmpresa().getRut());
        dto.setNombreJefeDirecto(practica.getJefeDirecto().getNombreCompleto());
        dto.setCargoJefeDirecto(practica.getJefeDirecto().getCargo());
        dto.setTelefonoJefeDirecto(practica.getJefeDirecto().getTelefono());
        dto.setNombreProfesor(practica.getProfesorSupervisor().getNombreCompleto());
        dto.setEmailProfesor(practica.getProfesorSupervisor().getEmail());
        dto.setFechaInicio(practica.getFechaInicio());
        dto.setFechaTermino(practica.getFechaTermino());
        dto.setDescripcionActividades(practica.getDescripcionActividades());
        dto.setObservaciones(practica.getObservaciones());
        dto.setEstado(practica.getEstado().toString());
        dto.setFechaCreacion(practica.getFechaCreacion());
        dto.setFechaActualizacion(practica.getFechaActualizacion());
        return dto;
    }
}
