# Ejemplos de Peticiones HTTP para Probar el Sistema

## 1. GESTIÓN DE ESTUDIANTES

### Crear Estudiante
```http
POST http://localhost:8080/api/gestion/estudiantes
Content-Type: application/json

{
  "nombreCompleto": "Cristian Andres Morales Torres",
  "rut": "22.345.678-9",
  "carrera": "Tecnico en Conectividad y Redes",
  "email": "cristian.morales@colegio.cl",
  "telefono": "+56934567890",
  "direccion": "Pasaje Los Olivos 234, La Serena"
}
```

### Listar Todos los Estudiantes
```http
GET http://localhost:8080/api/gestion/estudiantes
```

### Buscar Estudiante por ID
```http
GET http://localhost:8080/api/gestion/estudiantes/1
```

### Buscar Estudiante por RUT
```http
GET http://localhost:8080/api/gestion/estudiantes/rut/19.876.543-2
```

### Actualizar Estudiante
```http
PUT http://localhost:8080/api/gestion/estudiantes/1
Content-Type: application/json

{
  "nombreCompleto": "Juan Pablo Gonzalez Rojas",
  "rut": "19.876.543-2",
  "carrera": "Tecnico en Informatica",
  "email": "juan.gonzalez.actualizado@colegio.cl",
  "telefono": "+56912345678",
  "direccion": "Nueva Direccion 999, Santiago"
}
```

### Eliminar Estudiante
```http
DELETE http://localhost:8080/api/gestion/estudiantes/3
```

---

## 2. OPERACIONES DE ESTUDIANTES (Agregar y Leer Prácticas)

### Estudiante: Crear una Práctica
```http
POST http://localhost:8080/api/estudiantes/practicas
Content-Type: application/json

{
  "estudianteId": 1,
  "empresaId": 1,
  "jefeDirectoId": 1,
  "profesorSupervisorId": 1,
  "fechaInicio": "2024-08-01",
  "fechaTermino": "2024-12-15",
  "descripcionActividades": "Desarrollo de aplicaciones web utilizando tecnologias modernas como Java, Spring Boot, React. Participacion en dailys y sprint planning. Implementacion de APIs REST y integracion con bases de datos.",
  "observaciones": "Primera practica del estudiante",
  "estado": "EN_PROCESO"
}
```

### Estudiante: Ver sus Prácticas
```http
GET http://localhost:8080/api/estudiantes/1/practicas
```

### Estudiante: Ver una Práctica Específica
```http
GET http://localhost:8080/api/estudiantes/practicas/1
```

---

## 3. OPERACIONES DE PROFESORES (CRUD Completo)

### Profesor: Ver Todas las Prácticas
```http
GET http://localhost:8080/api/profesores/practicas
```

### Profesor: Ver una Práctica Específica
```http
GET http://localhost:8080/api/profesores/practicas/1
```

### Profesor: Crear una Práctica
```http
POST http://localhost:8080/api/profesores/practicas
Content-Type: application/json

{
  "estudianteId": 2,
  "empresaId": 2,
  "jefeDirectoId": 2,
  "profesorSupervisorId": 2,
  "fechaInicio": "2024-09-01",
  "fechaTermino": "2024-12-31",
  "descripcionActividades": "Apoyo en procesos administrativos, gestion documental, atencion al cliente. Elaboracion de informes y reportes mensuales. Organizacion de eventos corporativos.",
  "observaciones": "Practica creada por el profesor supervisor",
  "estado": "EN_PROCESO"
}
```

### Profesor: Actualizar una Práctica
```http
PUT http://localhost:8080/api/profesores/practicas/1
Content-Type: application/json

{
  "estudianteId": 1,
  "empresaId": 1,
  "jefeDirectoId": 1,
  "profesorSupervisorId": 1,
  "fechaInicio": "2024-03-01",
  "fechaTermino": "2024-06-30",
  "descripcionActividades": "Desarrollo de aplicaciones web con Java y Spring Boot. El estudiante demostro excelentes habilidades tecnicas y trabajo en equipo.",
  "observaciones": "Practica finalizada con exito. El estudiante obtuvo calificacion sobresaliente.",
  "estado": "COMPLETADA"
}
```

### Profesor: Eliminar una Práctica
```http
DELETE http://localhost:8080/api/profesores/practicas/3
```

### Profesor: Ver Prácticas de un Estudiante Específico
```http
GET http://localhost:8080/api/profesores/estudiantes/1/practicas
```

---

## 4. CASOS DE PRUEBA ADICIONALES

### Caso 1: Crear Práctica con Estado Pendiente de Evaluación
```http
POST http://localhost:8080/api/profesores/practicas
Content-Type: application/json

{
  "estudianteId": 1,
  "empresaId": 2,
  "jefeDirectoId": 2,
  "profesorSupervisorId": 1,
  "fechaInicio": "2024-01-15",
  "fechaTermino": "2024-05-15",
  "descripcionActividades": "Soporte tecnico a usuarios finales, instalacion de software, mantenimiento preventivo de equipos.",
  "observaciones": "Pendiente evaluacion final",
  "estado": "PENDIENTE_EVALUACION"
}
```

### Caso 2: Intentar Crear Práctica con Datos Inválidos (debería fallar)
```http
POST http://localhost:8080/api/estudiantes/practicas
Content-Type: application/json

{
  "estudianteId": 1,
  "empresaId": 1,
  "jefeDirectoId": 1,
  "profesorSupervisorId": 1,
  "fechaInicio": "2024-08-01",
  "fechaTermino": "2024-12-15",
  "descripcionActividades": "",
  "estado": "EN_PROCESO"
}
```
**Resultado Esperado:** Error 400 - La descripción de actividades es obligatoria

### Caso 3: Intentar Crear Estudiante con RUT Duplicado (debería fallar)
```http
POST http://localhost:8080/api/gestion/estudiantes
Content-Type: application/json

{
  "nombreCompleto": "Otro Estudiante",
  "rut": "19.876.543-2",
  "carrera": "Tecnico en Administracion",
  "email": "otro@colegio.cl",
  "telefono": "+56999999999",
  "direccion": "Alguna Direccion 123"
}
```
**Resultado Esperado:** Error 500 - Ya existe un estudiante con el RUT: 19.876.543-2

### Caso 4: Buscar Práctica que No Existe (debería fallar)
```http
GET http://localhost:8080/api/estudiantes/practicas/999
```
**Resultado Esperado:** Error 404 - Practica no encontrado con id: '999'

---

## ESTADOS POSIBLES DE UNA PRÁCTICA

- `EN_PROCESO`: La práctica está en curso
- `COMPLETADA`: La práctica finalizó exitosamente
- `CANCELADA`: La práctica fue cancelada
- `PENDIENTE_EVALUACION`: La práctica está esperando evaluación final

---

## NOTAS IMPORTANTES

1. **IDs de Ejemplo:** Los IDs utilizados (1, 2, 3, etc.) corresponden a los datos de ejemplo creados automáticamente al iniciar la aplicación.

2. **Formato de Fechas:** Las fechas deben estar en formato ISO: `YYYY-MM-DD`

3. **Validaciones:**
   - El RUT del estudiante debe ser único
   - El email debe ser único y válido
   - Todos los campos marcados como obligatorios deben estar presentes
   - Las fechas no pueden ser nulas

4. **Permisos:**
   - Estudiantes: Solo pueden crear y leer prácticas
   - Profesores: Pueden crear, leer, actualizar y eliminar prácticas

5. **Herramientas Recomendadas:**
   - Postman
   - Thunder Client (extensión de VS Code)
   - Insomnia
   - cURL desde terminal

---

## EJEMPLO DE USO CON CURL

### Crear Estudiante
```bash
curl -X POST http://localhost:8080/api/gestion/estudiantes \
  -H "Content-Type: application/json" \
  -d '{
    "nombreCompleto": "Test Usuario",
    "rut": "23.456.789-0",
    "carrera": "Tecnico en Informatica",
    "email": "test@colegio.cl",
    "telefono": "+56911111111",
    "direccion": "Test 123"
  }'
```

### Ver Todas las Prácticas (Profesor)
```bash
curl -X GET http://localhost:8080/api/profesores/practicas
```

### Actualizar Práctica (Profesor)
```bash
curl -X PUT http://localhost:8080/api/profesores/practicas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "estudianteId": 1,
    "empresaId": 1,
    "jefeDirectoId": 1,
    "profesorSupervisorId": 1,
    "fechaInicio": "2024-03-01",
    "fechaTermino": "2024-06-30",
    "descripcionActividades": "Actualizado...",
    "estado": "COMPLETADA"
  }'
```

### Eliminar Práctica (Profesor)
```bash
curl -X DELETE http://localhost:8080/api/profesores/practicas/1
```
