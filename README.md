# Administración de Películas - Spring Boot 3 API

📋 Descripción
API RESTful para gestión de peliculas desarrollada con Spring Boot 3.x. Incluye operaciones CRUD completas, buscar películas por nombre,  buscar películas por sala y total de películas en una fecha determinada.

# 🚀 Características Principales
# ✅ Operaciones CRUD Completas
    - Crear nuevas películas.
    - Leer todas las películas.
    - Actualizar información de películas
    - Eliminar películas con validaciones

# ✅ Funcionalidades Avanzadas
    - Buscar películas por nombre
    - Buscar películas por sala
    - Total de películas en una fecha determinada

# ✅ Tecnologías Implementadas
    - Spring Boot 3.x con arquitectura en capas
    - Spring Data JPA para persistencia
    - Lombok para reducción de código boilerplate
    - Validación Bean Validation    
    - Logging con SLF4J

# 🏗️ Arquitectura del Proyecto

- src/main/java/com.cine/
- ├── 📁 controller/
- │   └── PeliculaController.java      # Controlador REST
- ├── 📁 service/
- │   ├── IPeliculaService.java        # Interfaz del servicio
- │   └── ImplPeliculaService.java     # Implementación del servicio
- ├── 📁 repository/
- │   └── IPeliculaRepository.java     # Repositorio JPA
- ├── 📁 entities/
- │   └── Pelicula.java                # Entidad JPA
- │   └── Pelicula_SalaCine.java       # Entidad JPA
- │   └── Sala_Cine.java               # Entidad JPA
- ├── 📁 dto/
- │   └── PeliculaDTO.java             # Objeto de Transferencia
- │   └── TemplateBusquedaDTO.java     # Objeto de Transferencia
- ├── 📁 errores/
- │   └── Respuesta.java               # Objeto para la personalización de los mensajes de Excepciones

# 🔧 Requisitos del Sistema
    - Java 17 o superior
    - Maven 3.6+
    - Spring Boot 3.x
    - Base de datos (PostgreSQL 17)
    - Postman o similar para pruebas
# 🛠️ Instalación y Configuración
1. Clonar el repositorio
   - git clone https://github.com/AlexRubenPaguay/CinemaAPI.git
   - cd CinemaAPI

2. Configurar la base de datos
  # Config BD PostgreSQL
      - spring.datasource.url=jdbc:postgresql://localhost:1717/cine
      - spring.datasource.username=gres
      - spring.datasource.password=root
      - spring.jpa.properties.hibernate.default_schema=cine
      - spring.datasource.driver-class-name=org.postgresql.Driver

3. Construir y ejecutar
   # Construir el proyecto
    -  mvn clean install

  # Ejecutar la aplicación
     - mvn spring-boot:run

  # O ejecutar el JAR
    - java -jar target/cine-0.0.1-SNAPSHOT.jar

# 📚 Endpoints de la API
- Base URL: http://localhost:7812/api/v1/pelicula/
- Método	-->Endpoint	        -->Descripción	
- GET	    -->/listar	        -->Obtener todos las películas	
- POST	  -->/crear	          -->Crear nueva película	
- PUT	    -->/editar/{id}	    -->Actualizar película por ID	
- DELETE	-->/eliminar        -->Eliminar película por ID	
- POST	  -->/buscarPelicula/{nombrePelicula}/{idSala}	-->Buscar película por: nombre y sala
- POST	  -->/buscarPeliculaBySala/{nombreSala}	-->Buscar película por : nombre de sala
- POST	  -->/obtenerCantidadPeliculas/{fecha_publicacion}	-->Obtener el total de películas en una determinada fecha.


# 🔍 Ejemplos de Uso
1. Obtener todas las películas
   <img width="1378" height="828" alt="imagen" src="https://github.com/user-attachments/assets/2e597b38-1a01-466e-a80d-5a97bd33c98b" />

2.- Obtener el total de películas en una determinada fecha.
<img width="1377" height="832" alt="imagen" src="https://github.com/user-attachments/assets/61e0fcdb-b99c-407d-8e3e-4be27c0b22eb" />


¡Gracias por utilizar **Administración de Películas - Spring Boot 3 API !** Si tienes alguna duda o problema, no dudes en abrir un issue en GitHub.

Este archivo README cubre desde la instalación hasta la ejecución, detalles sobre las tecnologías utilizadas, la configuración de la base de datos Postgres, 
y cómo acceder a cada end-point. ¡Espero que te sea útil para tu proyecto!  
