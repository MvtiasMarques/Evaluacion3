# Diagrama de Base de Datos - Sistema de Gestión de Prácticas Profesionales

## Esquema Relacional

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                         DIAGRAMA ENTIDAD-RELACIÓN                            │
└─────────────────────────────────────────────────────────────────────────────┘

┌──────────────────────┐
│    ESTUDIANTES       │
├──────────────────────┤
│ PK id (BIGINT)       │
│    nombre_completo   │
│ UK rut               │
│    carrera           │
│ UK email             │
│    telefono          │
│    direccion         │
└──────────────────────┘
         │
         │ 1
         │
         │ N
         ▼
┌──────────────────────┐          ┌──────────────────────┐
│     PRACTICAS        │   N      │     EMPRESAS         │
├──────────────────────┤◄─────────┤──────────────────────┤
│ PK id (BIGINT)       │     1    │ PK id (BIGINT)       │
│ FK estudiante_id     │          │    nombre            │
│ FK empresa_id        │          │ UK rut               │
│ FK jefe_directo_id   │          │    direccion         │
│ FK profesor_superv.. │          │    telefono          │
│    fecha_inicio      │          │    email             │
│    fecha_termino     │          │    rubro             │
│    descripcion_act.. │          └──────────────────────┘
│    observaciones     │
│    estado            │          ┌──────────────────────┐
│    fecha_creacion    │   N      │   JEFES_DIRECTOS     │
│    fecha_actualiz... │◄─────────┤──────────────────────┤
└──────────────────────┘     1    │ PK id (BIGINT)       │
         ▲                         │    nombre_completo   │
         │                         │    cargo             │
         │ N                       │    email             │
         │                         │    telefono          │
         │ 1                       │    departamento      │
         │                         └──────────────────────┘
┌──────────────────────┐
│  PROFESORES_         │
│  SUPERVISORES        │
├──────────────────────┤
│ PK id (BIGINT)       │
│    nombre_completo   │
│ UK rut               │
│ UK email             │
│    telefono          │
│    especialidad      │
└──────────────────────┘


══════════════════════════════════════════════════════════════════════════════
                              RELACIONES
══════════════════════════════════════════════════════════════════════════════

1. ESTUDIANTES → PRACTICAS (1:N)
   - Un estudiante puede tener múltiples prácticas
   - Cada práctica pertenece a un solo estudiante

2. EMPRESAS → PRACTICAS (1:N)
   - Una empresa puede tener múltiples prácticas
   - Cada práctica se realiza en una sola empresa

3. JEFES_DIRECTOS → PRACTICAS (1:N)
   - Un jefe directo puede supervisar múltiples prácticas
   - Cada práctica tiene un solo jefe directo

4. PROFESORES_SUPERVISORES → PRACTICAS (1:N)
   - Un profesor puede supervisar múltiples prácticas
   - Cada práctica tiene un solo profesor supervisor


══════════════════════════════════════════════════════════════════════════════
                         RESTRICCIONES Y VALIDACIONES
══════════════════════════════════════════════════════════════════════════════

CAMPOS ÚNICOS:
- estudiantes.rut
- estudiantes.email
- empresas.rut
- profesores_supervisores.rut
- profesores_supervisores.email

CAMPOS NO NULOS:
- Todos los campos marcados como obligatorios en las validaciones
- Todas las relaciones (FK) son obligatorias

ESTADOS DE PRÁCTICA (ENUM):
- EN_PROCESO
- COMPLETADA
- CANCELADA
- PENDIENTE_EVALUACION

AUDITORÍA:
- fecha_creacion: Se establece automáticamente al crear
- fecha_actualizacion: Se actualiza automáticamente en cada modificación


══════════════════════════════════════════════════════════════════════════════
                            ÍNDICES RECOMENDADOS
══════════════════════════════════════════════════════════════════════════════

1. idx_estudiantes_rut ON estudiantes(rut)
2. idx_estudiantes_email ON estudiantes(email)
3. idx_empresas_rut ON empresas(rut)
4. idx_profesores_rut ON profesores_supervisores(rut)
5. idx_profesores_email ON profesores_supervisores(email)
6. idx_practicas_estudiante ON practicas(estudiante_id)
7. idx_practicas_empresa ON practicas(empresa_id)
8. idx_practicas_estado ON practicas(estado)
9. idx_practicas_fecha_creacion ON practicas(fecha_creacion)


══════════════════════════════════════════════════════════════════════════════
                        DESCRIPCIÓN DE TABLAS
══════════════════════════════════════════════════════════════════════════════

TABLA: estudiantes
- Almacena información de los estudiantes del colegio
- Campos únicos: RUT y Email
- Relación 1:N con prácticas

TABLA: empresas
- Almacena información de las empresas donde se realizan prácticas
- Campo único: RUT
- Incluye datos de contacto y clasificación por rubro

TABLA: jefes_directos
- Almacena información de los supervisores en las empresas
- Representa al jefe directo que supervisa al estudiante en la empresa
- Incluye cargo y departamento

TABLA: profesores_supervisores
- Almacena información de los profesores del colegio que supervisan prácticas
- Campos únicos: RUT y Email
- Incluye especialidad del profesor

TABLA: practicas
- Entidad central del sistema
- Relaciona estudiante, empresa, jefe directo y profesor supervisor
- Incluye fechas, descripción de actividades y estado
- Implementa auditoría automática (fecha creación/actualización)
- Estado permite seguimiento del ciclo de vida de la práctica


══════════════════════════════════════════════════════════════════════════════
                          INTEGRIDAD REFERENCIAL
══════════════════════════════════════════════════════════════════════════════

CASCADE en practicas:
- Al eliminar un estudiante, se eliminan sus prácticas (orphanRemoval=true)
- Mantiene integridad de datos
- Evita registros huérfanos

FETCH TYPE:
- LAZY: Las relaciones se cargan bajo demanda (mejor rendimiento)
- Usado en todas las relaciones ManyToOne de Practica
```

## Ejemplo de Consultas SQL

### Ver todas las prácticas con información completa
```sql
SELECT 
    p.id AS practica_id,
    e.nombre_completo AS estudiante,
    e.rut AS rut_estudiante,
    e.carrera,
    emp.nombre AS empresa,
    emp.rut AS rut_empresa,
    j.nombre_completo AS jefe_directo,
    j.cargo,
    prof.nombre_completo AS profesor_supervisor,
    p.fecha_inicio,
    p.fecha_termino,
    p.estado,
    p.fecha_creacion
FROM practicas p
INNER JOIN estudiantes e ON p.estudiante_id = e.id
INNER JOIN empresas emp ON p.empresa_id = emp.id
INNER JOIN jefes_directos j ON p.jefe_directo_id = j.id
INNER JOIN profesores_supervisores prof ON p.profesor_supervisor_id = prof.id
ORDER BY p.fecha_creacion DESC;
```

### Contar prácticas por estado
```sql
SELECT 
    estado,
    COUNT(*) AS cantidad
FROM practicas
GROUP BY estado;
```

### Buscar prácticas de un estudiante por RUT
```sql
SELECT 
    p.*,
    e.nombre_completo,
    emp.nombre AS empresa
FROM practicas p
INNER JOIN estudiantes e ON p.estudiante_id = e.id
INNER JOIN empresas emp ON p.empresa_id = emp.id
WHERE e.rut = '19.876.543-2';
```
