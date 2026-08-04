# SPG Agroecología

API REST desarrollada con **Spring Boot** para la gestión de un **Sistema Participativo de Garantía (SPG)** de agroecología: permite administrar quintas/productores, planificar y registrar visitas de evaluación, y llevar el seguimiento de los principios y parámetros agroecológicos utilizados para certificar y garantizar las buenas prácticas de producción.

> 🎓 **Proyecto de Tesina de Grado** — Licenciatura en Sistemas.
> Este repositorio constituye el desarrollo práctico (backend) de la tesina de grado, cuyo objetivo es brindar una herramienta de software que digitalice y sistematice el proceso de un Sistema Participativo de Garantía agroecológico.

## Índice

- [¿Qué es un SPG?](#qué-es-un-spg)
- [Características principales](#características-principales)
- [Stack tecnológico](#stack-tecnológico)
- [Modelo de dominio](#modelo-de-dominio)
- [Arquitectura del proyecto](#arquitectura-del-proyecto)
- [Requisitos previos](#requisitos-previos)
- [Configuración](#configuración)
- [Ejecución en entorno local](#ejecución-en-entorno-local)
- [Ejecución con Docker](#ejecución-con-docker)
- [Documentación de la API](#documentación-de-la-api)
- [Seguridad](#seguridad)
- [Autor](#autor)

## ¿Qué es un SPG?

Un **Sistema Participativo de Garantía (SPG)** es un mecanismo de certificación de la calidad agroecológica de los alimentos, basado en la participación activa de productores, consumidores, técnicos y otros actores de la cadena, en contraposición a los esquemas de certificación por auditoría externa de terceros. Este sistema busca dar soporte a ese proceso, permitiendo registrar quintas/productores, planificar visitas de verificación en campo, y evaluar el cumplimiento de principios y parámetros agroecológicos.

## Características principales

- **Gestión de quintas**: alta, baja, modificación y consulta de quintas/productores, incluyendo carga de imágenes y datos de superficie destinada a producción agroecológica.
- **Gestión de visitas**: planificación de visitas de evaluación a quintas, asignación de integrantes (equipo técnico, productores, consumidores, representantes de organización), registro de parámetros evaluados, comentarios, imágenes y cierre de visita.
- **Principios y parámetros agroecológicos**: administración de los principios agroecológicos y sus parámetros/situaciones esperables, utilizados como criterio de evaluación durante las visitas.
- **Gestión de usuarios y roles**: registro, login, recuperación y cambio de contraseña, activación/desactivación de usuarios y asignación de rol de administrador.
- **Autenticación y autorización** basada en **JWT**, con control de acceso por rol (`ADMIN` / `USER`).
- **Notificaciones por email** (por ejemplo, envío de nueva contraseña).
- **Documentación interactiva de la API** mediante Swagger / OpenAPI.
- **Contenerización** de la aplicación y su base de datos mediante Docker y Docker Compose.

## Stack tecnológico

- **Java 8**
- **Spring Boot 2.5.6** (Web, Security, Data JPA, JDBC, Mail, Actuator, Cache, DevTools)
- **MySQL** como base de datos relacional
- **JWT** (`io.jsonwebtoken`) para autenticación stateless
- **Springfox / Swagger 2** para documentación de la API
- **Lombok** para reducción de código boilerplate
- **Maven** como gestor de dependencias y build
- **Docker / Docker Compose** para despliegue

## Modelo de dominio

Las principales entidades del sistema son:

| Entidad | Descripción |
|---|---|
| `Quinta` | Productor/organización evaluado, con datos de superficie total y agroecológica (invernáculo y campo), sello de garantía e imágenes. |
| `Visita` | Visita de evaluación a una quinta, con fecha, comentarios, estado (`ABIERTA` / `CERRADA`), integrantes participantes, parámetros evaluados e imágenes. |
| `Usuario` | Usuario del sistema, con posición (`PRODUCTOR`, `CONSUMIDOR`, `EQUIPO_TECNICO`, `REPRESENTANTE_DE_ORGANIZACION`), roles y visitas en las que participa. |
| `Rol` | Rol de un usuario (`ROLE_ADMIN`, `ROLE_USER`). |
| `Posicion` | Rol/posición del usuario dentro del SPG (productor, consumidor, técnico, representante). |
| `PrincipioAgroecologico` | Principio agroecológico evaluable (ej. diversidad, autonomía, ciclos ecológicos). |
| `Parametro` | Parámetro asociado a un principio agroecológico, con su situación esperable. |
| `VisitaParametro` | Relación entre una visita y los parámetros evaluados en ella. |
| `ImagenQuinta` / `ImagenVisita` / `ImagenHome` | Imágenes asociadas a quintas, visitas y a la home del sitio. |

## Arquitectura del proyecto

El proyecto sigue una arquitectura en capas típica de Spring Boot:

```
src/main/java/spg/agroecologia/tesina
├── configs          # Configuración de Swagger, manejo de imágenes, etc.
├── controllers       # Endpoints REST
├── dtos               # DTOs de request y response
├── entities           # Entidades JPA
├── enums              # Enumerados de dominio (roles, posiciones, estado de visita)
├── exceptions         # Excepciones de negocio
├── handler            # Manejo centralizado de excepciones
├── mappers            # Conversión entre entidades y DTOs
├── repositories       # Repositorios Spring Data JPA
├── runner             # Inicialización de datos al arrancar la app
├── security           # Configuración de seguridad y JWT
├── services           # Interfaces de servicios de negocio
│   └── implementation # Implementaciones de los servicios
└── validations        # Validaciones de negocio por entidad
```

## Requisitos previos

- **JDK 8**
- **Maven 3.6+** (o usar el wrapper `mvnw` / `mvnw.cmd` incluido)
- **MySQL** (local o mediante Docker)
- **Docker y Docker Compose** (opcional, para despliegue contenerizado)

## Configuración

La aplicación se configura mediante `src/main/resources/application.properties`, principalmente a través de variables de entorno:

| Variable | Descripción | Ejemplo |
|---|---|---|
| `MYSQL_HOST` | Host de la base de datos MySQL | `localhost` |
| `MYSQL_PORT` | Puerto de la base de datos | `3306` |
| `DB_NAME` | Nombre de la base de datos | `spg_agroecologia` |
| `MYSQL_USER` | Usuario de la base de datos | `root` |
| `MYSQL_PASSWORD` | Contraseña de la base de datos | `root` |

Otras configuraciones relevantes:

- El contexto de la aplicación se expone bajo el path `/tesina` (`server.servlet.context-path`).
- El token JWT tiene una expiración de 24 horas (`jwt.expiration`).
- El envío de emails utiliza SMTP de Gmail; para un entorno propio, actualizar `spring.mail.username` / `spring.mail.password` en `application.properties` (o externalizarlos como variables de entorno).

> ⚠️ Antes de desplegar en un entorno productivo, se recomienda mover los valores sensibles (`jwt.secret`, credenciales de mail, etc.) a variables de entorno en lugar de dejarlos hardcodeados en `application.properties`.

## Ejecución en entorno local

1. Levantar una instancia de MySQL y crear la base de datos (por ejemplo `spg_agroecologia`).
2. Configurar las variables de entorno (`MYSQL_HOST`, `MYSQL_PORT`, `DB_NAME`, `MYSQL_USER`, `MYSQL_PASSWORD`).
3. Compilar y ejecutar el proyecto:

```bash
./mvnw clean install
./mvnw spring-boot:run
```

En Windows:

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run
```

La aplicación quedará disponible en `http://localhost:8080/tesina`.

## Ejecución con Docker

El proyecto incluye un `Dockerfile` multi-stage y un `docker-compose.yml` que levanta la aplicación junto con una instancia de MySQL.

```bash
docker-compose up --build
```

Esto expone:

- La aplicación en `http://localhost:9090/tesina`
- MySQL en el puerto `3307`

Para más detalle sobre el proceso de contenerización paso a paso (incluyendo el manejo de redes de Docker), ver [`src/main/resources/static/HowToDockerize`](src/main/resources/static/HowToDockerize).

## Documentación de la API

La API se documenta con Swagger. Una vez levantada la aplicación, la documentación interactiva está disponible en:

```
http://localhost:8080/tesina/swagger-ui.html
```

Entre los principales grupos de endpoints se encuentran:

- `/auth` — Registro y login de usuarios (JWT)
- `/usuarios` — Gestión de usuarios (alta, baja, roles, recuperación de contraseña)
- `/quintas` — Gestión de quintas
- `/visitas` — Gestión de visitas a quintas
- `/principios` — Principios agroecológicos
- `/parametros` — Parámetros de evaluación
- `/posiciones` — Posiciones/roles de los usuarios dentro del SPG

## Seguridad

- Autenticación **stateless** mediante **JWT**, validado en cada request por un filtro (`JwtTokenFilter`).
- Las contraseñas se almacenan encriptadas con **BCrypt**.
- Autorización por rol usando `@PreAuthorize` (ej. `hasRole('ADMIN')`) para operaciones sensibles (alta/baja de quintas, cierre de visitas, gestión de usuarios, etc.).
- Endpoints públicos (sin autenticación): registro/login (`/auth/**`), recuperación de contraseña, consulta de posiciones y la documentación Swagger.

## Autor

Leandro Ferreyra — Trabajo final de tesina de grado, Licenciatura en Sistemas.
