# Estándares de Desarrollo Backend - Udelp Music (Spring Boot)

## Arquitectura del Servicio
- **Controladores (Controllers):** Definición clara de endpoints RESTful. Validación de inputs con `@Valid`.
- **Servicios (Services):** Lógica de negocio pura. Inyección de dependencias por constructor.
- **Repositorios (Repositories):** Uso de Spring Data JPA con **H2 Database**.
- **DTOs (Data Transfer Objects):** Para separar las entidades de base de datos de los datos expuestos en la API.
- **Mappers:** Transformación manual o con funciones de extensión entre Entidad y DTO.

## Seguridad y Autenticación
- **JWT (JSON Web Tokens):** Emisión de tokens tras login exitoso. Filtros de seguridad para validar el token en cada petición.
- **Roles:** Soporte inicial para roles `USER` y `ADMIN` (si aplica para gestión de catálogo).

## Manejo de Excepciones
- **GlobalExceptionHandler:** Uso de `@ControllerAdvice` para devolver errores estructurados (Código de error, mensaje legible, timestamp).

## Base de Datos (H2)
- **Modo Archivo:** `jdbc:h2:file:./data/udelpmusic` para persistencia entre reinicios del servidor.
- **Modo Memoria (Tests):** `jdbc:h2:mem:testdb` para tests de integración rápidos.
- **Consola H2:** Habilitada en desarrollo en `/h2-console`.
- **Configuración:** Todo en `application.properties` (URL, usuario, contraseña, dialecto).

## Almacenamiento de Archivos (Streaming)
- **Sistema de Archivos Local:** Los binarios (.mp3, .wav, .flac, .ogg) se almacenan en una carpeta del servidor configurable via `application.properties`.
- **Streaming Directo:** El servidor sirve los archivos con soporte para Range Requests (reproducción progresiva).
- **Metadatos en H2:** Solo los metadatos (nombre, artista, duración, ruta del archivo) se guardan en la base de datos.

## Testing
- **JUnit 5 & Mockito:** Tests unitarios obligatorios para servicios críticos.
- **H2 en Memoria:** Para pruebas de integración rápidas sin dependencias externas.
