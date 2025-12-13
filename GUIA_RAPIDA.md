# 🚀 Guía Rápida de Inicio

## Pasos para Ejecutar el Proyecto

### 1. Verificar Requisitos
```bash
# Verificar Java (debe ser JDK 21)
java -version

# Verificar Maven
mvn -version
```

### 2. Compilar el Proyecto
Abre una terminal en la carpeta del proyecto y ejecuta:
```bash
mvn clean install
```

### 3. Ejecutar la Aplicación
```bash
mvn spring-boot:run
```

O también puedes ejecutar directamente desde tu IDE (IntelliJ IDEA, Eclipse, VS Code):
- Busca la clase `GestionPracticasApplication.java`
- Click derecho → Run

### 4. Verificar que Funciona
- Abre tu navegador en: `http://localhost:8080`
- Consola H2: `http://localhost:8080/h2-console`

### 5. Probar los Endpoints

#### Usando Thunder Client (VS Code) o Postman:

**Paso 1: Ver estudiantes creados automáticamente**
```
GET http://localhost:8080/api/gestion/estudiantes
```

**Paso 2: Ver todas las prácticas (como profesor)**
```
GET http://localhost:8080/api/profesores/practicas
```

**Paso 3: Crear una nueva práctica (como estudiante)**
```
POST http://localhost:8080/api/estudiantes/practicas
Content-Type: application/json

{
  "estudianteId": 1,
  "empresaId": 1,
  "jefeDirectoId": 1,
  "profesorSupervisorId": 1,
  "fechaInicio": "2024-03-01",
  "fechaTermino": "2024-06-30",
  "descripcionActividades": "Desarrollo de aplicaciones web",
  "estado": "EN_PROCESO"
}
```

## 📋 Estructura del Proyecto Entregada

```
Evaluacion3/
├── src/
│   ├── main/
│   │   ├── java/com/colegio/practicas/
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java
│   │   │   ├── controller/
│   │   │   │   ├── EstudianteController.java
│   │   │   │   ├── ProfesorController.java
│   │   │   │   └── GestionEstudianteController.java
│   │   │   ├── dto/
│   │   │   │   ├── EstudianteDTO.java
│   │   │   │   ├── PracticaDTO.java
│   │   │   │   └── PracticaResponseDTO.java
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   └── UnauthorizedException.java
│   │   │   ├── model/
│   │   │   │   ├── Estudiante.java
│   │   │   │   ├── Practica.java
│   │   │   │   ├── Empresa.java
│   │   │   │   ├── JefeDirecto.java
│   │   │   │   └── ProfesorSupervisor.java
│   │   │   ├── repository/
│   │   │   │   ├── EstudianteRepository.java
│   │   │   │   ├── PracticaRepository.java
│   │   │   │   ├── EmpresaRepository.java
│   │   │   │   ├── JefeDirectoRepository.java
│   │   │   │   └── ProfesorSupervisorRepository.java
│   │   │   ├── service/
│   │   │   │   ├── EstudianteService.java
│   │   │   │   └── PracticaService.java
│   │   │   └── GestionPracticasApplication.java
│   │   └── resources/
│   │       └── application.properties
├── .gitignore
├── pom.xml
├── README.md
├── EJEMPLOS_PRUEBAS.md
├── DIAGRAMA_BASE_DATOS.md
└── GUIA_RAPIDA.md
```

## ✅ Checklist de Funcionalidades

### Requerimientos Cumplidos:

**1. Modelo de Datos ✓**
- [x] Entidad Estudiante con todos los campos
- [x] Entidad Práctica con relaciones
- [x] Entidad Empresa
- [x] Entidad Jefe Directo
- [x] Entidad Profesor Supervisor
- [x] Relaciones entre entidades correctamente mapeadas

**2. Validaciones ✓**
- [x] Validación de campos obligatorios
- [x] Validación de emails
- [x] Validación de unicidad (RUT, Email)
- [x] Manejo de excepciones personalizado

**3. Operaciones CRUD ✓**
- [x] Estudiantes pueden CREAR prácticas
- [x] Estudiantes pueden LEER sus prácticas
- [x] Profesores pueden CREAR prácticas
- [x] Profesores pueden LEER todas las prácticas
- [x] Profesores pueden ACTUALIZAR prácticas
- [x] Profesores pueden ELIMINAR prácticas

**4. Spring Boot Features ✓**
- [x] Spring Data JPA
- [x] Repositorios
- [x] Servicios con @Transactional
- [x] Controladores REST
- [x] DTOs para transferencia de datos
- [x] Auditoría de entidades
- [x] Configuración de base de datos H2
- [x] Datos de ejemplo precargados

**5. Documentación ✓**
- [x] README completo con instrucciones
- [x] Ejemplos de uso de la API
- [x] Diagrama de base de datos
- [x] Guía rápida de inicio

## 🎯 Puntos Importantes para la Evaluación

### 1. Framework de Persistencia (RA 1.3)
- ✅ JPA/Hibernate configurado correctamente
- ✅ Anotaciones @Entity, @Table, @Id, @GeneratedValue
- ✅ Relaciones @OneToMany, @ManyToOne
- ✅ Estrategias de fetch (LAZY)
- ✅ Cascade types configurados

### 2. Validaciones e Integridad (RA 1.4)
- ✅ Jakarta Validation (@NotBlank, @Email, @Size, etc.)
- ✅ Auditoría con @EntityListeners
- ✅ Campos @CreatedDate y @LastModifiedDate

### 3. Repositorios CRUD (RA 2.1)
- ✅ Interfaces extendiendo JpaRepository
- ✅ Métodos personalizados de búsqueda
- ✅ Queries con @Query

### 4. Servicios (RA 2.2)
- ✅ Capa de servicio separada
- ✅ Lógica de negocio implementada
- ✅ Separación de responsabilidades

### 5. Transacciones (RA 2.3)
- ✅ @Transactional en servicios
- ✅ Configuración de readOnly para consultas
- ✅ Manejo de consistencia de datos

## 🐛 Solución de Problemas Comunes

### Problema: "Port 8080 already in use"
**Solución:** Cambiar el puerto en `application.properties`:
```properties
server.port=8081
```

### Problema: No se crean los datos de ejemplo
**Solución:** Verificar los logs de la consola para ver si hay errores

### Problema: Error al compilar
**Solución:** 
1. Verificar que tienes JDK 21
2. Limpiar y recompilar: `mvn clean install`

### Problema: Cannot find main class
**Solución:** Asegúrate de estar en la carpeta raíz del proyecto

## 📸 Screenshots Recomendados para el Informe

1. **Consola H2** mostrando las tablas creadas
2. **Postman/Thunder Client** con peticiones exitosas
3. **Código** de las entidades con anotaciones JPA
4. **Logs** de la aplicación mostrando queries SQL
5. **Respuestas JSON** de los endpoints
6. **Diagrama de base de datos** (incluido en DIAGRAMA_BASE_DATOS.md)

## 📝 Datos para Testing

Los siguientes IDs están disponibles automáticamente al iniciar:
- **Estudiante ID 1:** Juan Pablo Gonzalez
- **Estudiante ID 2:** Maria Jose Martinez
- **Profesor ID 1:** Carlos Ramirez
- **Profesor ID 2:** Ana Fernandez
- **Empresa ID 1:** TechSolutions SpA
- **Empresa ID 2:** Consultora Empresarial
- **Jefe Directo ID 1:** Roberto Soto
- **Jefe Directo ID 2:** Patricia Munoz
- **Práctica ID 1 y 2:** Ya creadas automáticamente

## 🎓 Tips para la Presentación

1. **Muestra primero la estructura** del proyecto
2. **Explica las relaciones** entre entidades
3. **Demuestra las validaciones** probando con datos inválidos
4. **Muestra la diferencia** entre permisos de estudiantes y profesores
5. **Explica las transacciones** y por qué son importantes
6. **Menciona la auditoría** automática de fechas

---

**¡Éxito en tu evaluación!** 🎉
