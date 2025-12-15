# Sistema de Gestión de Prácticas Profesionales

## 📋 Descripción del Proyecto

Sistema web desarrollado para un colegio técnico profesional que permite gestionar el registro de prácticas profesionales de estudiantes egresados de enseñanza media. El sistema proporciona funcionalidades CRUD completas con diferentes niveles de acceso según el perfil de usuario.

## 🎯 Problema a Resolver

El colegio necesita implementar un sistema que facilite:
- Seguimiento y gestión eficiente de las prácticas profesionales
- Diferentes niveles de acceso según el perfil (estudiantes y profesores)
- Administración organizada y accesible de los datos
- Manejo actualizado de los registros de prácticas

## 👥 Perfiles de Usuario

### Estudiantes
- ✅ **Agregar Práctica**: Ingresar nuevos registros de prácticas profesionales
- ✅ **Leer Práctica**: Consultar detalles de sus prácticas registradas

### Profesores
- ✅ **Agregar Práctica**: Ingresar prácticas en nombre de estudiantes
- ✅ **Leer Práctica**: Acceso a todos los registros para supervisión
- ✅ **Actualizar Práctica**: Modificar información incorrecta o desactualizada
- ✅ **Eliminar Práctica**: Eliminar registros obsoletos o incorrectos

## 📊 Modelo de Datos

### Entidades Principales

#### 1. Estudiante
- Nombre completo
- Carrera
- Datos personales (RUT, email, teléfono)

#### 2. Práctica
- Fecha de inicio y término
- Descripción de actividades
- Estado de la práctica
- Relación con: Estudiante, Empresa, Jefe Directo, Profesor Supervisor

#### 3. Empresa
- Nombre
- Dirección
- Teléfono
- Otros detalles relevantes

#### 4. Jefe Directo
- Nombre completo
- Cargo
- Email y teléfono de contacto
- Empresa asociada

#### 5. Profesor Supervisor
- Nombre completo
- Especialidad
- Email y teléfono de contacto

## 🚀 Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.5.1**
- **Spring Data JPA**
- **Spring Web MVC**
- **H2 Database** (desarrollo)
- **MySQL** (producción - opcional)
- **Maven**
- **Lombok**

## 📦 Instalación y Configuración

### Prerrequisitos
- JDK 21 o superior
- Maven 3.9+
- IDE (VS Code, IntelliJ IDEA, Eclipse)

### Pasos de Instalación

1. **Clonar el repositorio**
```bash
git clone <url-repositorio>
cd Evaluacion3
```

2. **Configurar la base de datos**
   
   El proyecto viene configurado con H2 en memoria por defecto. Para producción con MySQL, editar `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/practicas_db
   spring.datasource.username=root
   spring.datasource.password=tu_password
   ```

3. **Compilar el proyecto**
```bash
mvn clean install
```

4. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 🔗 Endpoints API REST

### Estudiantes
```
GET    /api/estudiantes              - Listar todos los estudiantes
GET    /api/estudiantes/{id}         - Obtener estudiante por ID
POST   /api/estudiantes              - Crear nuevo estudiante
PUT    /api/estudiantes/{id}         - Actualizar estudiante
DELETE /api/estudiantes/{id}         - Eliminar estudiante
```

### Prácticas
```
GET    /api/practicas                - Listar todas las prácticas
GET    /api/practicas/{id}           - Obtener práctica por ID
GET    /api/practicas/estudiante/{estudianteId} - Prácticas de un estudiante
POST   /api/practicas                - Crear nueva práctica
PUT    /api/practicas/{id}           - Actualizar práctica
DELETE /api/practicas/{id}           - Eliminar práctica
```

### Profesores
```
GET    /api/profesores               - Listar todos los profesores
GET    /api/profesores/{id}          - Obtener profesor por ID
POST   /api/profesores               - Crear nuevo profesor
PUT    /api/profesores/{id}          - Actualizar profesor
DELETE /api/profesores/{id}          - Eliminar profesor
```

## 🗄️ Base de Datos

### Acceso a la Consola H2
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:practicasdb`
- **Usuario**: `sa`
- **Contraseña**: (dejar vacío)

## 📝 Ejemplos de Uso

### Crear un Estudiante
```json
POST /api/estudiantes
{
  "rut": "12345678-9",
  "nombre": "Juan",
  "apellido": "Pérez",
  "email": "juan.perez@ejemplo.cl",
  "telefono": "+56912345678",
  "carrera": "Técnico en Informática"
}
```

### Crear una Práctica
```json
POST /api/practicas
{
  "estudianteId": 1,
  "empresaId": 1,
  "jefeDirectoId": 1,
  "profesorSupervisorId": 1,
  "fechaInicio": "2025-01-15",
  "fechaTermino": "2025-03-15",
  "descripcionActividades": "Desarrollo de aplicaciones web",
  "estado": "EN_CURSO"
}
```

## 🏗️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/colegio/practicas/
│   │       ├── GestionPracticasApplication.java
│   │       ├── controller/          # Controladores REST
│   │       ├── dto/                 # Data Transfer Objects
│   │       ├── exception/           # Manejo de excepciones
│   │       ├── model/               # Entidades JPA
│   │       ├── repository/          # Repositorios Spring Data
│   │       └── service/             # Lógica de negocio
│   └── resources/
│       └── application.properties   # Configuración
└── test/                            # Pruebas unitarias
```

## 🔧 Configuración

Archivo `application.properties`:
```properties
# Puerto del servidor
server.port=8080

# Base de datos H2
spring.datasource.url=jdbc:h2:mem:practicasdb
spring.datasource.username=sa
spring.datasource.password=

# Consola H2
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## 🎓 Historial de Actualizaciones

### v3.5.1 (Actual)
- ✅ Actualización a Spring Boot 3.5.1
- ✅ Actualización a Java 21
- ✅ Mejoras de seguridad y rendimiento
- ✅ Dependencias actualizadas sin vulnerabilidades

### Proceso de Migración
- **3.2.0 → 3.3.13**: Uso de OpenRewrite para migración automática
- **3.3.13 → 3.4.5**: Actualización de dependencias
- **3.4.5 → 3.5.1**: Migración final con validaciones completas



## 📄 Licencia

Este proyecto fue desarrollado como parte de la evaluación del curso "Desarrollo de Software Web II"
