# Udelp Music 🎵

Udelp Music es una plataforma de streaming de música construida con una arquitectura moderna que separa el backend (Spring Boot) y el frontend móvil (Android Nativo con Kotlin/Jetpack Compose).

## Arquitectura

El proyecto sigue estándares robustos:
- **Backend**: Arquitectura de microservicios usando Spring Boot 3.x, JPA con H2 Database, seguridad mediante tokens JWT y streaming de archivos directo.
- **Frontend**: Android Nativo usando Clean Architecture y MVVM. Interfaz construida íntegramente con Jetpack Compose y estado gestionado con StateFlow.

## 🛠️ Requisitos Previos

- **Backend:** JDK 17+ y Gradle instalado (o usar el wrapper de gradle incluido).
- **Frontend:** Android Studio Iguana (o superior) y JDK 17+.

## 🚀 Cómo ejecutar el Backend (Spring Boot)

1. Abre una terminal y navega a la carpeta `backend` del proyecto.
2. Ejecuta el servidor utilizando el wrapper de Gradle:
   ```bash
   # En Windows
   gradlew.bat bootRun

   # En Mac/Linux
   ./gradlew bootRun
   ```
3. El servidor iniciará en el puerto `8080`.
4. Nota: El servidor ya contiene una base de datos de prueba precargada con datos iniciales a través del archivo `data.sql`.

## 📱 Cómo ejecutar el Frontend (Android)

1. Abre el proyecto completo o la carpeta `frontend` en **Android Studio**.
2. Espera a que Gradle termine de sincronizar las dependencias.
3. Configura un emulador (preferiblemente API 30+) o conecta un dispositivo físico.
4. Presiona el botón de **Run** (▶️) en Android Studio.

## 🧰 Principales Tecnologías Utilizadas

### Backend
- **Spring Boot**: Framework principal.
- **Spring Security**: JWT Authentication.
- **H2 Database**: Base de datos ligera e integrada.
- **Spring Data JPA**: Persistencia.

### Frontend
- **Kotlin**: Lenguaje principal.
- **Jetpack Compose**: Framework UI.
- **Hilt**: Inyección de Dependencias.
- **Retrofit**: Cliente REST para consumos de API.
- **Media3 / ExoPlayer**: Reproducción de música en Foreground Service.
- **ViewModel & StateFlow**: Manejo de Estados.

## ✅ Estado del Desarrollo

El proyecto cuenta con las características completas definidas en los casos de uso:
- Registro e Inicio de sesión (JWT)
- Reproducción Musical
- Listado y Búsqueda de Canciones
- Soporte para Internacionalización (i18n) en Español e Inglés
- Arquitectura escalable y mantenible
