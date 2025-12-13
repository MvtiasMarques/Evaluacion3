# Información para el Informe - Evaluación 3

## 📌 Datos del Proyecto

**Nombre del Proyecto:** Sistema de Gestión de Prácticas Profesionales  
**Framework:** Spring Boot 3.2.0  
**Lenguaje:** Java 21  
**Base de Datos:** H2 Database (desarrollo) / MySQL (producción)  
**Gestor de Dependencias:** Maven  

---

## 🎯 Resultados de Aprendizaje Evidenciados

### RA 1: Utilización del Framework para Base de Datos

#### 1.1 Análisis de Sistemas de Gestión de BD
- Se seleccionó **H2 Database** para desarrollo por su facilidad de uso y configuración
- Se incluyó soporte para **MySQL** para entornos de producción
- Justificación documentada en `application.properties`

#### 1.2 Configuración de Conexión
- Configuración en `application.properties`:
  - URL de conexión
  - Credenciales
  - Dialecto de Hibernate
  - Estrategia DDL (update)
- Soporte para múltiples bases de datos (H2 y MySQL)

#### 1.3 Diseño del Modelo de Datos
**Entidades Implementadas:**
1. **Estudiante** - Datos del estudiante del colegio
2. **Práctica** - Entidad central con todas las relaciones
3. **Empresa** - Información de empresas receptoras
4. **JefeDirecto** - Supervisor en la empresa
5. **ProfesorSupervisor** - Profesor del colegio a cargo

**Relaciones Implementadas:**
- Estudiante → Práctica (1:N)
- Empresa → Práctica (1:N)
- JefeDirecto → Práctica (1:N)
- ProfesorSupervisor → Práctica (1:N)

**Anotaciones JPA Utilizadas:**
- `@Entity` - Marca clases como entidades JPA
- `@Table` - Especifica nombre de tabla
- `@Id` - Identifica clave primaria
- `@GeneratedValue` - Generación automática de IDs
- `@OneToMany` / `@ManyToOne` - Relaciones entre entidades
- `@JoinColumn` - Especifica columna de unión
- `@Column` - Configuración de columnas

#### 1.4 Validaciones y Auditoría
**Validaciones Implementadas:**
- `@NotBlank` - Campos de texto no vacíos
- `@NotNull` - Campos obligatorios
- `@Email` - Validación de formato email
- `@Size` - Restricciones de longitud
- Unicidad de RUT y email

**Auditoría:**
- `@EntityListeners(AuditingEntityListener.class)`
- `@CreatedDate` - Fecha de creación automática
- `@LastModifiedDate` - Fecha de actualización automática
- Configuración: `@EnableJpaAuditing` en clase principal

---

### RA 2: Implementación de Operaciones CRUD

#### 2.1 Repositorios de Persistencia
**Repositorios Implementados:**
- `EstudianteRepository`
- `PracticaRepository`
- `EmpresaRepository`
- `JefeDirectoRepository`
- `ProfesorSupervisorRepository`

**Características:**
- Extensión de `JpaRepository<Entity, Long>`
- Métodos CRUD automáticos
- Consultas personalizadas (`findByRut`, `findByEmail`, etc.)
- Query methods con @Query

#### 2.2 Servicios con Lógica de Negocio
**Servicios Implementados:**
- `PracticaService` - Lógica principal del sistema
- `EstudianteService` - Gestión de estudiantes

**Separación de Responsabilidades:**
- **Controller:** Recibe peticiones HTTP
- **Service:** Lógica de negocio y validaciones
- **Repository:** Acceso a datos

**Funcionalidades por Perfil:**

**Estudiantes:**
- ✅ Crear práctica
- ✅ Leer sus prácticas
- ❌ Actualizar práctica
- ❌ Eliminar práctica

**Profesores:**
- ✅ Crear práctica
- ✅ Leer todas las prácticas
- ✅ Actualizar práctica
- ✅ Eliminar práctica

#### 2.3 Transacciones
**Configuración de Transacciones:**
- `@Transactional` en servicios
- `@Transactional(readOnly = true)` para consultas
- Gestión automática de commit/rollback
- Garantiza consistencia de datos

---

## 📊 Estructura de Archivos del Proyecto

```
src/main/java/com/colegio/practicas/
│
├── 📁 config/
│   └── DataInitializer.java          # Carga de datos iniciales
│
├── 📁 controller/                     # Capa de Presentación
│   ├── HomeController.java           # Endpoint de información
│   ├── EstudianteController.java     # Endpoints para estudiantes
│   ├── ProfesorController.java       # Endpoints para profesores
│   └── GestionEstudianteController.java
│
├── 📁 dto/                            # Data Transfer Objects
│   ├── EstudianteDTO.java
│   ├── PracticaDTO.java
│   └── PracticaResponseDTO.java
│
├── 📁 exception/                      # Manejo de Excepciones
│   ├── GlobalExceptionHandler.java
│   ├── ResourceNotFoundException.java
│   └── UnauthorizedException.java
│
├── 📁 model/                          # Capa de Dominio
│   ├── Estudiante.java
│   ├── Practica.java                 # Entidad central
│   ├── Empresa.java
│   ├── JefeDirecto.java
│   └── ProfesorSupervisor.java
│
├── 📁 repository/                     # Capa de Persistencia
│   ├── EstudianteRepository.java
│   ├── PracticaRepository.java
│   ├── EmpresaRepository.java
│   ├── JefeDirectoRepository.java
│   └── ProfesorSupervisorRepository.java
│
├── 📁 service/                        # Capa de Lógica de Negocio
│   ├── EstudianteService.java
│   └── PracticaService.java
│
└── GestionPracticasApplication.java   # Clase Principal
```

---

## 🔧 Tecnologías y Dependencias

### Dependencias Maven (pom.xml)

| Dependencia | Propósito |
|------------|-----------|
| spring-boot-starter-web | API REST y controladores |
| spring-boot-starter-data-jpa | Persistencia con JPA |
| spring-boot-starter-validation | Validaciones Jakarta |
| h2database | Base de datos en memoria |
| mysql-connector-j | Conector MySQL |
| lombok | Reducción de código boilerplate |
| spring-boot-devtools | Herramientas de desarrollo |

---

## 📸 Screenshots Sugeridos para el Informe

### 1. Estructura del Proyecto
Captura de la estructura de carpetas en el IDE

### 2. Código de Entidades
Capturas de las clases del modelo con anotaciones JPA:
- `Practica.java` (entidad principal con relaciones)
- `Estudiante.java` (con validaciones)

### 3. Repositorios
Captura de un repositorio mostrando los métodos personalizados

### 4. Servicio con Transacciones
Captura del `PracticaService.java` mostrando:
- Anotación `@Transactional`
- Métodos CRUD
- Validación de permisos

### 5. Controladores REST
Captura de endpoints con anotaciones:
- `@RestController`
- `@RequestMapping`
- `@PostMapping`, `@GetMapping`, etc.

### 6. Base de Datos H2
Captura de la consola H2 mostrando:
- Tablas creadas
- Relaciones (Foreign Keys)
- Datos de ejemplo

### 7. Pruebas con Postman/Thunder Client
Capturas de:
- GET todas las prácticas
- POST crear práctica
- PUT actualizar práctica (profesor)
- DELETE eliminar práctica (profesor)
- Validación de errores

### 8. Logs de la Aplicación
Captura de la consola mostrando:
- Inicio de la aplicación
- Queries SQL generadas
- Datos de ejemplo creados

### 9. Diagrama de Base de Datos
Incluir el diagrama del archivo `DIAGRAMA_BASE_DATOS.md`

---

## 📝 Explicaciones Técnicas para el Informe

### 1. JPA y Hibernate
"Se utilizó JPA (Java Persistence API) con Hibernate como proveedor para el mapeo objeto-relacional. Esto permite trabajar con objetos Java y que el framework se encargue de traducir las operaciones a SQL."

### 2. Spring Data JPA
"Spring Data JPA simplifica el acceso a datos al proporcionar implementaciones automáticas de repositorios. Solo es necesario definir interfaces que extienden JpaRepository."

### 3. Validaciones
"Se implementaron validaciones usando Jakarta Validation (anteriormente Bean Validation) para garantizar la integridad de los datos antes de persistirlos en la base de datos."

### 4. Transacciones
"Las transacciones garantizan la consistencia de los datos. Si ocurre un error durante una operación, todos los cambios se revierten automáticamente (rollback)."

### 5. DTOs (Data Transfer Objects)
"Se utilizan DTOs para transferir datos entre capas, separando el modelo de dominio de las representaciones de entrada/salida de la API REST."

### 6. Manejo de Excepciones
"El GlobalExceptionHandler captura todas las excepciones de la aplicación y devuelve respuestas HTTP apropiadas con mensajes de error claros."

### 7. Auditoría
"La auditoría automática registra cuándo se crean y modifican las entidades sin necesidad de código adicional, mejorando la trazabilidad."

---

## 🎯 Funcionalidades Destacadas

### Diferenciación de Permisos
```java
// En PracticaService.java
public void eliminarPractica(Long id, boolean esProfesor) {
    if (!esProfesor) {
        throw new UnauthorizedException("Solo los profesores pueden eliminar practicas");
    }
    // ... código de eliminación
}
```

### Relaciones Bidireccionales
```java
// En Estudiante.java
@OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL)
private List<Practica> practicas = new ArrayList<>();

// En Practica.java
@ManyToOne
@JoinColumn(name = "estudiante_id")
private Estudiante estudiante;
```

### Consultas Personalizadas
```java
// En PracticaRepository.java
@Query("SELECT p FROM Practica p WHERE p.estudiante.rut = :rut")
List<Practica> findPracticasByEstudianteRut(@Param("rut") String rut);
```

---

## ✅ Checklist para el Informe

- [ ] Portada con datos identificación
- [ ] Índice
- [ ] Introducción
  - [ ] Descripción del problema
  - [ ] Objetivos del sistema
  - [ ] Tecnologías utilizadas
- [ ] Desarrollo
  - [ ] Diagrama de Base de Datos
  - [ ] Explicación de Entidades y Relaciones
  - [ ] Screenshots del código con explicaciones
  - [ ] Descripción de funcionalidades CRUD
  - [ ] Diferenciación de permisos (estudiante/profesor)
  - [ ] Screenshots de pruebas funcionando
- [ ] Funciones por integrante del grupo
- [ ] Conclusión
  - [ ] Resultados obtenidos
  - [ ] Aprendizajes
  - [ ] Dificultades encontradas
- [ ] Bibliografía
  - [ ] Documentación oficial Spring Boot
  - [ ] Documentación JPA/Hibernate
  - [ ] Material del curso
- [ ] Archivo ZIP con el proyecto completo

---

## 📚 Bibliografía Sugerida

1. Spring Boot Documentation: https://spring.io/projects/spring-boot
2. Spring Data JPA Reference: https://spring.io/projects/spring-data-jpa
3. Hibernate ORM Documentation: https://hibernate.org/orm/documentation/
4. Jakarta Validation: https://jakarta.ee/specifications/bean-validation/
5. Baeldung Spring Tutorials: https://www.baeldung.com/spring-tutorial
6. Material del curso: Desarrollo de Software Web II - IPSS

---

## 💡 Tips para la Redacción del Informe

1. **Sea específico:** No diga solo "se usó Spring Boot", explique qué características específicas y por qué.

2. **Use terminología técnica:** Demuestre que entiende los conceptos (JPA, ORM, transacciones, etc.).

3. **Explique decisiones:** Por qué eligió H2, por qué usó DTOs, etc.

4. **Muestre evidencia:** Cada afirmación debe tener un screenshot o código que la respalde.

5. **Relacione con la evaluación:** Mencione explícitamente qué resultado de aprendizaje cumple cada sección.

6. **Sea honesto:** Si encontró dificultades, menciónelas en las conclusiones.

---

**Última actualización:** Diciembre 2024
