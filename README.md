# ElectroTrack

**Aplicación móvil para la gestión de mantenimiento electromecánico**

## Integrantes

- Fabián Domínguez Rojas
- Damián Díaz

**Institución:** Duoc UC  
**Asignatura:** DSY1105 — Desarrollo de Aplicaciones Móviles  
**Caso de estudio:** Electromechanics Ingeniería SpA

## Descripción

ElectroTrack es una aplicación Android desarrollada en Kotlin y Jetpack Compose para apoyar la gestión de trabajos de mantenimiento electromecánico.

Permite registrar asistencias con ubicación GPS, administrar trabajos, consultar asignaciones y elaborar informes de mantenimiento.

Incorpora almacenamiento local mediante Room, comunicación con microservicios REST desarrollados en Spring Boot y un sistema de registro, autenticación y aprobación de usuarios.

Es un prototipo académico.

## Tecnologías

- Kotlin y Jetpack Compose
- Material Design 3
- Arquitectura MVVM
- Room Database
- Retrofit y Gson
- Corrutinas y StateFlow
- Navigation Compose
- GPS y cámara de Android
- Java 21 y Spring Boot
- Spring Security
- PostgreSQL
- Docker y Docker Compose
- Maven
- JUnit 5, Mockito y JaCoCo
- Postman
- Git y GitHub

## Funcionalidades

### Trabajador

- Registro de cuenta desde la aplicación.
- Inicio de sesión mediante el microservicio de usuarios.
- Registro de entrada y salida con fecha, hora y coordenadas GPS.
- Consulta de trabajos asignados.
- Actualización del estado de los trabajos asignados.
- Registro de informes de mantenimiento.
- Captura opcional de fotografías como evidencia.
- Consulta de información meteorológica mediante una API externa.

### Administrador

- Inicio de sesión mediante el microservicio de usuarios.
- Consulta de solicitudes de registro pendientes.
- Aprobación y rechazo de usuarios desde la aplicación.
- Revisión de asistencias registradas.
- Asignación y gestión de trabajos.
- Edición y eliminación de trabajos.
- Actualización de estados.
- Consulta de informes de mantenimiento.

## Arquitectura

La aplicación utiliza el patrón MVVM:

- **Model:** entidades, DAO y base de datos Room.
- **View:** interfaces desarrolladas con Jetpack Compose.
- **ViewModel:** gestión del estado y operaciones de datos.
- **Retrofit:** comunicación HTTP con servicios REST.

El backend está dividido en tres microservicios independientes:

| Microservicio | Puerto | Función |
|---|---|---|
| asistencias-service | 8081 | Gestión de registros de asistencia |
| trabajos-service | 8082 | Gestión de trabajos electromecánicos |
| usuarios-service | 8083 | Registro, autenticación y gestión de usuarios |

Cada microservicio utiliza su propia base de datos lógica en PostgreSQL.

La infraestructura del backend se encuentra contenerizada mediante Docker y Docker Compose.

## Autenticación y seguridad

La aplicación permite registrar nuevas cuentas utilizando el RUT, nombre y contraseña del trabajador.

Las cuentas registradas requieren aprobación por parte de un administrador antes de iniciar sesión.

### Roles

- ADMINISTRADOR: acceso a las funcionalidades administrativas.
- TRABAJADOR: acceso a las funcionalidades correspondientes al trabajador.

### Estados de usuario

- PENDIENTE: cuenta que requiere aprobación.
- ACTIVO: cuenta habilitada para iniciar sesión.
- RECHAZADO: cuenta cuya solicitud fue rechazada.

El microservicio de usuarios utiliza Spring Security, HTTP Basic y control de acceso por roles para proteger sus endpoints administrativos.

Las contraseñas se almacenan mediante BCrypt y no se incluyen en las respuestas JSON del backend.

## Persistencia y sincronización

ElectroTrack combina almacenamiento local con comunicación hacia los microservicios.

Room permite conservar datos en el dispositivo. Retrofit permite enviar y consultar información del backend, incluyendo la sincronización de asistencias y trabajos.

Los usuarios se gestionan mediante el microservicio de usuarios y PostgreSQL.

La disponibilidad de la sincronización requiere que los microservicios estén ejecutándose y sean accesibles desde el dispositivo Android.

## API externa

La aplicación incorpora una consulta meteorológica mediante Retrofit, como integración con un servicio externo independiente de los microservicios propios.

## Operaciones REST

### Asistencias

- `GET /api/asistencias`
- `GET /api/asistencias/{id}`
- `POST /api/asistencias`
- `PUT /api/asistencias/{id}`
- `DELETE /api/asistencias/{id}`

### Trabajos

- `GET /api/trabajos`
- `GET /api/trabajos/trabajador/{trabajador}`
- `POST /api/trabajos`
- `PUT /api/trabajos/{id}`
- `PATCH /api/trabajos/{id}/estado`
- `DELETE /api/trabajos/{id}`

### Usuarios

- `POST /api/usuarios/registro`
- `POST /api/usuarios/login`
- `GET /api/usuarios/pendientes`
- `PUT /api/usuarios/{id}/aprobar`
- `PUT /api/usuarios/{id}/rechazar`

## Pruebas automatizadas

Se implementaron pruebas automatizadas con JUnit 5 y Mockito para los servicios y controladores del backend.

La cobertura se midió utilizando JaCoCo.

| Microservicio | Cobertura de instrucciones |
|---|---:|
| Asistencias | 96 % |
| Trabajos | 94 % |
| Usuarios | 96 % |

El microservicio de usuarios cuenta con 27 pruebas ejecutadas sin fallos ni errores y un 100 % de cobertura de ramas.

Las evidencias de cobertura se encuentran en el repositorio del backend.

## Pruebas funcionales

Se realizaron pruebas desde un dispositivo Android físico y mediante Postman.

### Pruebas desde Android

- Registro de nuevos usuarios.
- Bloqueo del inicio de sesión de cuentas pendientes.
- Aprobación de usuarios desde el perfil administrador.
- Rechazo de solicitudes de registro.
- Bloqueo del inicio de sesión de cuentas rechazadas.
- Inicio de sesión de usuarios aprobados.
- Asignación de trabajos a trabajadores.
- Consulta de trabajos asignados.
- Actualización de estados de trabajos.
- Edición y eliminación de trabajos.
- Visualización de cambios realizados desde ambos perfiles.

### Pruebas de seguridad mediante Postman

| Prueba | Resultado |
|---|---|
| Registro de usuario | 201 Created |
| Acceso sin autenticación | 401 Unauthorized |
| Acceso administrativo con rol trabajador | 403 Forbidden |
| Acceso con rol administrador | 200 OK |
| Aprobación de usuario | 200 OK |
| Inicio de sesión de usuario aprobado | 200 OK |

También se verificó el almacenamiento de usuarios y sus respectivos estados en PostgreSQL dentro de Docker.

## Cuentas de demostración

Durante las pruebas se utilizaron cuentas de demostración con los roles ADMINISTRADOR y TRABAJADOR.

Las nuevas cuentas de trabajador pueden registrarse directamente desde la aplicación y requieren aprobación administrativa.

Las contraseñas de las cuentas de demostración no se publican en este repositorio.

## Instalación y ejecución

### Backend

Clonar el repositorio ElectroTrack-Backend y configurar el archivo `.env` según las instrucciones de su README.

Desde la raíz del repositorio del backend, ejecutar:

```powershell
docker compose up -d --build
```

Verificar los contenedores:

```powershell
docker compose ps
```

### Aplicación Android

1. Clonar el repositorio Android.
2. Abrir el proyecto en Android Studio.
3. Sincronizar las dependencias con Gradle.
4. Iniciar los tres microservicios y PostgreSQL.
5. Configurar la dirección de red del backend cuando corresponda.
6. Seleccionar un emulador o dispositivo Android.
7. Ejecutar la aplicación o instalar el APK firmado.

### Conexión mediante USB

Para realizar pruebas desde un dispositivo Android físico conectado mediante USB, se puede utilizar ADB Reverse.

```powershell
adb reverse tcp:8081 tcp:8081
adb reverse tcp:8082 tcp:8082
adb reverse tcp:8083 tcp:8083
```

Para verificar las conexiones:

```powershell
adb reverse --list
```

Esta configuración permite acceder a los microservicios locales desde el dispositivo cuando la aplicación está configurada para utilizar localhost.

### APK firmado

El APK de distribución se genera desde Android Studio mediante **Generate Signed App Bundle or APK**, seleccionando la variante **release**.

Por seguridad, el archivo de firma `.jks` y sus contraseñas no se incluyen en el repositorio.

## Recursos nativos

- **GPS:** ubicación del trabajador al registrar asistencia.
- **Cámara:** fotografías opcionales para informes.
- **Almacenamiento local:** persistencia mediante Room.
- **Animaciones:** elementos visuales desarrollados con Jetpack Compose.

## Seguridad y privacidad

- Las contraseñas de usuarios se almacenan mediante BCrypt en el backend.
- Los endpoints administrativos del microservicio de usuarios requieren autenticación y autorización.
- Las cuentas nuevas requieren aprobación administrativa.
- Las contraseñas y archivos de configuración sensibles no deben publicarse en GitHub.
- Los registros de asistencia pueden contener datos personales y coordenadas GPS.
- El uso de HTTP Basic en un entorno remoto requiere HTTPS.

## Limitaciones

ElectroTrack es un prototipo académico y no implementa un sistema de autenticación empresarial ni un despliegue público de producción.

La conexión con el backend depende de la configuración de red y de que los servicios estén disponibles.

La exposición pública de los microservicios requiere controles adicionales de seguridad.

## Repositorios

**Aplicación Android:**  
https://github.com/BIngvab/dsy1105-electromechanics

**Backend:**  
https://github.com/BIngvab/ElectroTrack-Backend

## Asignatura

DSY1105 — Desarrollo de Aplicaciones Móviles  
Duoc UC