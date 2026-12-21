# Prueba Técnica – API de Gestión de Franquicias

API REST reactiva desarrollada con Java 17 y Spring Boot 3 para administrar franquicias, sucursales y productos, permitiendo gestionar inventarios y consultar los productos con mayor stock por sucursal.

**Repositorio:** [prueba_franquicia_neoris_epam](https://github.com/SebastianVT991/prueba_franquicia_neoris_epam)

---

## 1. Descripción del proyecto

El proyecto consiste en el desarrollo de una API REST para gestionar la información de una cadena de franquicias.

La solución permite:

- Crear y consultar franquicias.
- Actualizar el nombre de una franquicia.
- Registrar sucursales asociadas a una franquicia.
- Consultar las sucursales de una franquicia.
- Actualizar el nombre de una sucursal.
- Registrar productos asociados a una sucursal.
- Consultar los productos de una sucursal.
- Actualizar el nombre de un producto.
- Modificar el stock de un producto.
- Eliminar productos.
- Consultar el producto o los productos con mayor stock de cada sucursal de una franquicia.

La aplicación utiliza programación reactiva para gestionar las operaciones de acceso a datos y procesamiento de solicitudes.

## 2. Tecnologías utilizadas

| Tecnología | Versión / Uso |
|---|---|
| Java | 17 |
| Spring Boot | 3.5.11 |
| Spring WebFlux | API REST reactiva |
| Spring Data R2DBC | Persistencia reactiva |
| MySQL | 8.4 |
| R2DBC MySQL | Conector reactivo |
| Project Reactor | Mono y Flux |
| Jakarta Validation | Validación de datos |
| Lombok | Reducción de código repetitivo |
| Springdoc OpenAPI | 2.8.15 |
| Swagger UI | Documentación interactiva |
| Spring Boot Actuator | Monitoreo y health check |
| Maven | Gestión de dependencias y construcción |
| Docker | Contenedorización |
| Docker Compose | Ejecución local de MySQL |
| Railway | Despliegue en la nube |
| Git y GitHub | Control de versiones |

## 3. Arquitectura del proyecto

La aplicación utiliza una arquitectura por capas, separando responsabilidades para facilitar el mantenimiento, las pruebas y la evolución del sistema.

### Estructura general

```text
franquicias/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── web/
│   │   │           └── franquicias/
│   │   │               │
│   │   │               ├── config/
│   │   │               │
│   │   │               ├── controller/
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   ├── request/
│   │   │               │   └── response/
│   │   │               │
│   │   │               ├── exception/
│   │   │               │
│   │   │               ├── model/
│   │   │               │
│   │   │               ├── repository/
│   │   │               │
│   │   │               ├── service/
│   │   │               │
│   │   │               └── FranquiciasApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.yml
│   │       └── schema.sql
│   │
│   └── test/
│
├── .dockerignore
├── .gitignore
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```

### Responsabilidades de las capas

- **Controller:** expone los endpoints REST y recibe las solicitudes HTTP.
- **DTO:** define los objetos de entrada y salida de la API.
- **Model:** representa las entidades del dominio.
- **Repository:** administra el acceso reactivo a MySQL.
- **Service:** implementa las reglas de negocio.
- **Exception:** centraliza el manejo de errores.
- **Config:** contiene la configuración de la aplicación y OpenAPI.

## 4. Modelo de datos

La solución utiliza tres entidades principales:

### Franquicia

Representa una franquicia y contiene su identificador y nombre.

### Sucursal

Representa una sucursal perteneciente a una franquicia. Se relaciona mediante `franquicia_id`.

### Producto

Representa un producto perteneciente a una sucursal. Contiene su nombre, stock e identificador de sucursal.

### Relaciones

```text
FRANQUICIA
    |
    | 1:N
    |
SUCURSAL
    |
    | 1:N
    |
PRODUCTO
```

El esquema relacional utiliza claves foráneas para mantener la integridad referencial.

Además, el stock debe ser un valor mayor o igual a cero.

## 5. Requisitos previos

Para ejecutar el proyecto localmente se necesita:

- JDK 17.
- Docker Desktop.
- Git.
- IntelliJ IDEA (recomendado).
- Maven Wrapper incluido en el repositorio.

## 6. Clonar el repositorio

```bash
git clone https://github.com/SebastianVT991/prueba_franquicia_neoris_epam.git
```

Ingresar al directorio:

```bash
cd prueba_franquicia_neoris_epam
```

## 7. Configuración de variables de entorno

Crear un archivo `.env` en la raíz del proyecto.

Ejemplo:

```env
MYSQL_ROOT_PASSWORD=CAMBIAR_POR_UNA_CLAVE_SEGURA
MYSQL_DATABASE=franquicias_db
MYSQL_USER=franquicias_user
MYSQL_PASSWORD=CAMBIAR_POR_UNA_CLAVE_SEGURA
MYSQL_PORT=3306
```

**Importante:** el archivo `.env` contiene credenciales y no debe publicarse en GitHub.

Para facilitar la configuración de otros desarrolladores se puede incluir un `.env.example` sin credenciales reales.

## 8. Ejecutar MySQL con Docker Compose

Levantar el servicio de base de datos:

```bash
docker compose up -d
```

Verificar el estado del contenedor:

```bash
docker compose ps
```

Consultar los logs:

```bash
docker compose logs -f mysql
```

El servicio debe quedar disponible en el puerto local configurado, normalmente `3306`.

Para detener el servicio:

```bash
docker compose down
```

Los datos se conservan mediante el volumen persistente de Docker.

No utilizar `docker compose down -v` si se desea conservar la información almacenada.

## 9. Configuración de Spring Boot

La aplicación utiliza Spring Data R2DBC para conectarse a MySQL.

Las variables de conexión son:

| Variable | Descripción |
|---|---|
| `DB_HOST` | Host de MySQL |
| `DB_PORT` | Puerto de MySQL |
| `DB_NAME` | Nombre de la base de datos |
| `DB_USER` | Usuario de conexión |
| `DB_PASSWORD` | Contraseña |
| `PORT` | Puerto HTTP de la aplicación |

En el entorno local se utilizan valores predeterminados definidos en `application.yml`.

La inicialización del esquema se realiza mediante `schema.sql`.

## 10. Ejecutar la aplicación

Desde Windows:

```bash
mvnw.cmd clean verify
```

Para iniciar la aplicación:

```bash
mvnw.cmd spring-boot:run
```

La API estará disponible normalmente en:

```text
http://localhost:8080
```

## 11. Documentación Swagger

La documentación interactiva se encuentra disponible en:

**Swagger UI**

```text
http://localhost:8080/swagger-ui.html
```

**OpenAPI JSON**

```text
http://localhost:8080/v3/api-docs
```

La documentación organiza las operaciones en tres grupos:

- Franquicias.
- Sucursales.
- Productos.

## 12. Endpoints REST

Los siguientes endpoints corresponden a las operaciones implementadas en la API.

### 12.1. Franquicias

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/franquicias` | Crear franquicia |
| GET | `/api/franquicias` | Listar franquicias |
| GET | `/api/franquicias/{id}` | Consultar franquicia |
| PUT | `/api/franquicias/{id}` | Actualizar franquicia |

### 12.2. Sucursales

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/franquicias/{franquiciaId}/sucursales` | Crear sucursal |
| GET | `/api/franquicias/{franquiciaId}/sucursales` | Listar sucursales de una franquicia |
| GET | `/api/sucursales/{id}` | Consultar sucursal |
| PUT | `/api/sucursales/{id}` | Actualizar sucursal |

### 12.3. Productos

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/sucursales/{sucursalId}/productos` | Crear producto |
| GET | `/api/sucursales/{sucursalId}/productos` | Listar productos de una sucursal |
| DELETE | `/api/sucursales/{sucursalId}/productos/{productoId}` | Eliminar producto |
| PATCH | `/api/productos/{id}/stock` | Actualizar stock |
| PUT | `/api/productos/{id}` | Actualizar nombre del producto |
| GET | `/api/franquicias/{franquiciaId}/productos/mayor-stock` | Consultar productos con mayor stock por sucursal |

## 13. Ejemplos de solicitudes

Los siguientes ejemplos muestran la estructura de los datos enviados a la API.

### Crear franquicia

```http
POST /api/franquicias
Content-Type: application/json
```

```json
{
  "nombre": "Franquicia Principal"
}
```

### Crear sucursal

```http
POST /api/franquicias/1/sucursales
Content-Type: application/json
```

```json
{
  "nombre": "Sucursal Centro"
}
```

### Crear producto

```http
POST /api/sucursales/1/productos
Content-Type: application/json
```

```json
{
  "nombre": "Laptop Lenovo",
  "stock": 15
}
```

### Actualizar stock

```http
PATCH /api/productos/1/stock
Content-Type: application/json
```

```json
{
  "stock": 50
}
```

### Actualizar nombre del producto

```http
PUT /api/productos/1
Content-Type: application/json
```

```json
{
  "nombre": "Lenovo ThinkPad"
}
```

### Consultar productos con mayor stock

```http
GET /api/franquicias/1/productos/mayor-stock
```

La consulta devuelve los productos con el mayor stock de cada sucursal. Si existe un empate, se devuelven todos los productos que comparten el valor máximo.

## 14. Manejo de errores

La aplicación implementa un manejador global de excepciones mediante `@RestControllerAdvice`.

Principales códigos HTTP:

| Código | Descripción |
|---|---|
| 200 | Operación exitosa |
| 201 | Recurso creado |
| 400 | Solicitud inválida o error de validación |
| 404 | Recurso no encontrado |
| 409 | Conflicto con una regla de negocio |
| 500 | Error interno del servidor |

## 15. Programación reactiva

La aplicación utiliza Spring WebFlux, Project Reactor y Spring Data R2DBC.

Los principales tipos reactivos utilizados son:

- `Mono<T>`: representa cero o un resultado.
- `Flux<T>`: representa cero o múltiples resultados.

La comunicación entre controladores, servicios y repositorios se mantiene dentro del flujo reactivo, evitando operaciones bloqueantes como `.block()`.

## 16. Pruebas y validaciones

Para ejecutar la verificación del proyecto:

```bash
mvnw.cmd clean verify
```

Este comando compila el proyecto y ejecuta las pruebas configuradas en Maven.

Las operaciones funcionales de la API también se validaron mediante Postman, incluyendo:

- Creación y consulta de franquicias.
- Creación y consulta de sucursales.
- Creación, modificación y eliminación de productos.
- Actualización de stock.
- Consulta de productos con mayor stock.
- Validaciones de errores HTTP.
- Persistencia de información después de reiniciar la aplicación.

## 17. Despliegue en Railway

La aplicación se encuentra desplegada en Railway utilizando dos servicios:

1. **API-Franquicias:** aplicación Spring Boot construida mediante Dockerfile.
2. **MySQL:** servicio administrado de base de datos.

La API utiliza referencias de variables de Railway para conectarse a MySQL mediante la red privada.

Variables utilizadas por la API:

| Variable | Referencia de Railway |
|---|---|
| `DB_HOST` | `${{MySQL.MYSQLHOST}}` |
| `DB_PORT` | `${{MySQL.MYSQLPORT}}` |
| `DB_NAME` | `${{MySQL.MYSQLDATABASE}}` |
| `DB_USER` | `${{MySQL.MYSQLUSER}}` |
| `DB_PASSWORD` | `${{MySQL.MYSQLPASSWORD}}` |

El nombre `MySQL` debe coincidir con el nombre real del servicio de base de datos.

### URLs de producción

Completar con el dominio generado por Railway:

```text
API:
https://TU-DOMINIO-RAILWAY

Swagger:
https://TU-DOMINIO-RAILWAY/swagger-ui.html

OpenAPI:
https://TU-DOMINIO-RAILWAY/v3/api-docs

Health Check:
https://TU-DOMINIO-RAILWAY/actuator/health
```

## 18. Monitoreo

La aplicación utiliza Spring Boot Actuator para comprobar su estado de ejecución.

Endpoint:

```http
GET /actuator/health
```

Una respuesta satisfactoria presenta:

```json
{
  "status": "UP"
}
```

## 19. Seguridad y buenas prácticas

- Uso de variables de entorno para credenciales.
- Exclusión de archivos sensibles mediante `.gitignore`.
- Validación de datos de entrada.
- Manejo centralizado de excepciones.
- Restricciones de integridad referencial en MySQL.
- Validación para impedir stocks negativos.
- Separación de responsabilidades por capas.
- Persistencia mediante R2DBC.
- Despliegue de API y base de datos como servicios independientes.

## 20. Autor

**Desarrollador:** Sebastián Vergara

**GitHub:** [SebastianVT991](https://github.com/SebastianVT991)

**Repositorio:** [prueba_franquicia_neoris_epam](https://github.com/SebastianVT991/prueba_franquicia_neoris_epam)

---

**Proyecto desarrollado como solución a una prueba técnica de gestión de franquicias, sucursales y productos.**
