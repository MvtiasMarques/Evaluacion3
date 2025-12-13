# 🛠️ Comandos Útiles - Maven y Spring Boot

## Comandos Maven Básicos

### Limpiar el proyecto
```bash
mvn clean
```

### Compilar el proyecto
```bash
mvn compile
```

### Ejecutar tests
```bash
mvn test
```

### Empaquetar el proyecto (crear JAR)
```bash
mvn package
```

### Limpiar y compilar
```bash
mvn clean compile
```

### Limpiar, compilar y empaquetar
```bash
mvn clean package
```

### Instalar en repositorio local
```bash
mvn clean install
```

### Ejecutar la aplicación Spring Boot
```bash
mvn spring-boot:run
```

### Ejecutar sin tests
```bash
mvn clean install -DskipTests
```

## Comandos Java

### Verificar versión de Java
```bash
java -version
```

### Verificar versión del compilador
```bash
javac -version
```

### Ejecutar el JAR generado (después de mvn package)
```bash
java -jar target/gestion-practicas-1.0.0.jar
```

## Comandos Git (Opcionales)

### Inicializar repositorio Git
```bash
git init
```

### Ver estado de archivos
```bash
git status
```

### Agregar todos los archivos
```bash
git add .
```

### Hacer commit
```bash
git commit -m "Proyecto Evaluacion 3 - Sistema Gestion Practicas"
```

### Ver historial de commits
```bash
git log --oneline
```

## Variables de Entorno

### Windows - Verificar JAVA_HOME
```cmd
echo %JAVA_HOME%
```

### Windows - Establecer JAVA_HOME (si no está configurado)
```cmd
setx JAVA_HOME "C:\Program Files\Java\jdk-21"
```

### Windows - Agregar Java al PATH
```cmd
setx PATH "%PATH%;%JAVA_HOME%\bin"
```

## Solución de Problemas

### Problema: Maven no reconocido
**Solución Windows:**
1. Descargar Maven de https://maven.apache.org/download.cgi
2. Extraer a C:\Program Files\Apache\maven
3. Agregar al PATH: `C:\Program Files\Apache\maven\bin`

### Problema: Puerto 8080 ocupado
**Solución:**
Modificar `application.properties`:
```properties
server.port=8081
```

O ejecutar con parámetro:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

### Problema: Error de compilación
**Solución:**
```bash
mvn clean
mvn compile
```

### Problema: Dependencias no se descargan
**Solución:**
```bash
mvn clean install -U
```
El flag `-U` fuerza actualización de dependencias.

## Herramientas Recomendadas

### IDEs
- **IntelliJ IDEA** (Recomendado)
- **Eclipse**
- **Visual Studio Code** con extensiones Java

### Extensiones VS Code
- Extension Pack for Java
- Spring Boot Extension Pack
- Thunder Client (para probar APIs)

### Clientes REST
- **Postman** - https://www.postman.com/
- **Thunder Client** - Extensión de VS Code
- **Insomnia** - https://insomnia.rest/

## Configuración IDE

### IntelliJ IDEA
1. File → Open → Seleccionar carpeta del proyecto
2. Esperar a que Maven descargue dependencias
3. Run → Run 'GestionPracticasApplication'

### Eclipse
1. File → Import → Existing Maven Projects
2. Seleccionar carpeta del proyecto
3. Click derecho en proyecto → Run As → Spring Boot App

### VS Code
1. Abrir carpeta del proyecto
2. Instalar extensiones recomendadas
3. Presionar F5 o Run → Start Debugging

## Verificar que Todo Funciona

### 1. Compilar el proyecto
```bash
mvn clean install
```
**Resultado esperado:** BUILD SUCCESS

### 2. Ejecutar la aplicación
```bash
mvn spring-boot:run
```
**Resultado esperado:** 
```
Aplicacion iniciada correctamente!
Accede a: http://localhost:8080
```

### 3. Probar el endpoint principal
Abrir navegador en: http://localhost:8080/api

**Resultado esperado:** JSON con información del sistema

### 4. Acceder a H2 Console
URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:practicasdb`
- Username: `sa`
- Password: (dejar en blanco)

## Logs y Debugging

### Ver logs detallados
En `application.properties`:
```properties
logging.level.com.colegio=DEBUG
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
```

### Ver logs en consola durante ejecución
Los logs se muestran automáticamente en la terminal donde ejecutas `mvn spring-boot:run`

## Crear ZIP del Proyecto para Entregar

### Windows (PowerShell)
```powershell
Compress-Archive -Path Evaluacion3\* -DestinationPath EVU3_GRUPO_APELLIDO_NOMBRE.zip
```

### Windows (CMD con 7-Zip instalado)
```cmd
7z a EVU3_GRUPO_APELLIDO_NOMBRE.zip Evaluacion3\*
```

### Lo que debes incluir en el ZIP:
- ✅ Carpeta `src/`
- ✅ Archivo `pom.xml`
- ✅ Archivos `.md` (README, GUIA_RAPIDA, etc.)
- ✅ Archivo `.gitignore`
- ❌ Carpeta `target/` (NO incluir, se genera automáticamente)
- ❌ Archivos `.class` compilados

## Atajos de Teclado Útiles

### IntelliJ IDEA
- `Ctrl + Alt + L` - Formatear código
- `Shift + F10` - Ejecutar aplicación
- `Ctrl + F9` - Compilar proyecto
- `Alt + Insert` - Generar código (getters, setters, constructores)

### VS Code
- `Ctrl + Shift + P` - Paleta de comandos
- `F5` - Iniciar debugging
- `Shift + Alt + F` - Formatear código

### Eclipse
- `Ctrl + Shift + O` - Organizar imports
- `Ctrl + Shift + F` - Formatear código
- `Alt + Shift + X, B` - Ejecutar como Spring Boot App

## Recursos Adicionales

### Documentación Oficial
- Spring Boot: https://spring.io/projects/spring-boot
- Spring Data JPA: https://spring.io/projects/spring-data-jpa
- Maven: https://maven.apache.org/guides/

### Tutoriales
- Baeldung: https://www.baeldung.com/
- Spring Guides: https://spring.io/guides

### Comunidad
- Stack Overflow: https://stackoverflow.com/questions/tagged/spring-boot
- Spring Community: https://spring.io/community

---

**Nota:** Asegúrate de tener JDK 21 instalado antes de intentar compilar o ejecutar el proyecto.
