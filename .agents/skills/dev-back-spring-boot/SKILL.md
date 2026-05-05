---
name: dev-back-spring-boot
description: "Desarrollador experto en backend con Spring Boot para el proyecto Udelp Music. Especialista en APIs RESTful, seguridad JWT, H2 Database y streaming de audio local."
---

# Desarrollador Backend Udelp Music (Spring Boot)

Este skill proporciona la base técnica para construir, mantener y escalar los servicios del servidor de **Udelp Music**. Se enfoca en la robustez de las APIs y la seguridad de los datos de streaming.

## Tecnologías y Herramientas

- **Kotlin:** Lenguaje principal para el servidor.
- **Spring Boot 3.x:** Framework base.
- **Spring Security:** Con soporte para **JWT** y filtrado de peticiones.
- **Spring Data JPA:** Gestión de persistencia con **H2 Database**.
- **H2 Database:** Base de datos embebida (modo archivo para producción, en memoria para tests).
- **Configuración:** Todo centralizado en `application.properties`.

## Directrices de Desarrollo

1. **REST APIs:** Diseñar endpoints claros y semánticos siguiendo los estándares HTTP.
2. **Seguridad Nativa:** Implementar protección de rutas por defecto y validar tokens en cada petición.
3. **Configuración Externa:** Toda la configuración de base de datos, JWT y rutas de archivos en `application.properties`.
4. **Eficiencia en Streaming:** Servir archivos de audio directamente desde el sistema de archivos local del servidor.
5. **Testing de Calidad:** Implementar tests unitarios con JUnit 5 + Mockito y tests de integración con H2 en memoria.

## Recursos Incluidos

- **Estándares Técnicos:** Consulta [STANDARDS.md](references/STANDARDS.md) para detalles sobre arquitectura y patrones.

## Flujo de Trabajo Sugerido

1. **Diseño de API:** Definir los DTOs y la estructura de los JSON que consumirá la app Android.
2. **Implementación de Servicio:** Desarrollar la lógica de negocio y asegurar el manejo correcto de excepciones.
3. **Persistencia:** Configurar las entidades y repositorios de datos con H2.
4. **Validación:** Escribir tests para verificar la corrección del endpoint y su seguridad.
