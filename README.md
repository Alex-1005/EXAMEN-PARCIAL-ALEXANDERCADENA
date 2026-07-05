# RestauranteTech

Sistema de microservicios para la gestion de un restaurante, compuesto por un servicio de menu (`svc-menu`) y un servicio de pedidos (`svc-orders`), expuestos a traves de un API Gateway con NGINX.

## Arquitectura

```
Cliente (Postman)
      |
      v
NGINX API Gateway (puerto 8080)
      |
      +--> svc-menu (puerto 8081) --> PostgreSQL db_menu (puerto 5433)
      |
      +--> svc-orders (puerto 8082) --> PostgreSQL db_orders (puerto 5434)
                    |
                    v (WebClient, REST interno)
                svc-menu:8081
```

- Cada microservicio tiene su propia base de datos PostgreSQL, sin tablas ni esquemas compartidos.
- El cliente solo puede acceder a los servicios a traves de NGINX; no hay acceso directo a `svc-menu` ni a `svc-orders` desde fuera de la red de Docker (los puertos 8081/8082 se exponen en este ejercicio solo para depuracion local).
- `svc-orders` se comunica con `svc-menu` mediante `WebClient` (Spring WebFlux) para validar la existencia y disponibilidad del plato antes de crear un pedido.

Cada microservicio sigue una arquitectura en capas:

```
Controller -> Service -> Repository -> Entity
```

Complementada con `DTO`, `Mapper`, `Config`, `Exception` y `GlobalExceptionHandler`.

## Tecnologias

- Java 21
- Spring Boot 3.3
- Spring Data JPA
- Spring Validation
- Spring Web
- Spring WebFlux (WebClient)
- PostgreSQL 16
- Docker / Docker Compose
- NGINX
- Maven
- Lombok
- springdoc-openapi (Swagger)

## Requisitos

- Docker y Docker Compose instalados
- IntelliJ IDEA (Community o Ultimate) para desarrollo local
- Postman para probar la API
- JDK 21 y Maven (opcional, solo si se desea ejecutar sin Docker)

## Como ejecutar con Docker Compose

Desde la raiz del proyecto (`restaurantetech/`):

```bash
docker-compose up --build
```

Esto levantara:

| Servicio         | Puerto host | Descripcion                          |
|-------------------|------------|---------------------------------------|
| nginx             | 8080       | API Gateway (punto de entrada unico)  |
| svc-menu          | 8081       | Microservicio de menu                 |
| svc-orders        | 8082       | Microservicio de pedidos              |
| postgres-menu     | 5433       | Base de datos del menu                |
| postgres-orders   | 5434       | Base de datos de pedidos              |

Para detener y eliminar los contenedores:

```bash
docker-compose down
```

Para eliminar tambien los volumenes de datos:

```bash
docker-compose down -v
```

## Como ejecutar en IntelliJ IDEA (modo desarrollo)

1. Abrir la carpeta `restaurantetech/` como proyecto en IntelliJ IDEA.
2. IntelliJ detectara `svc-menu` y `svc-orders` como dos modulos Maven independientes.
3. Levantar unicamente las bases de datos con Docker:
   ```bash
   docker-compose up postgres-menu postgres-orders
   ```
4. Ejecutar `SvcMenuApplication` y `SvcOrdersApplication` directamente desde IntelliJ (usaran `localhost` como host de base de datos gracias a los valores por defecto en `application.properties`).
5. Para probar el flujo completo con NGINX, es necesario tambien levantar el contenedor `nginx` con Docker, o consumir los servicios directamente en `localhost:8081` y `localhost:8082` durante el desarrollo.

## Endpoints (a traves del API Gateway, puerto 8080)

### svc-menu

| Metodo | Endpoint                     | Descripcion              |
|--------|-------------------------------|---------------------------|
| POST   | `/api/menu/dishes`             | Crear un plato             |
| GET    | `/api/menu/dishes`              | Listar todos los platos    |
| GET    | `/api/menu/dishes/{id}`         | Obtener un plato por id    |
| PUT    | `/api/menu/dishes/{id}`         | Actualizar un plato        |
| DELETE | `/api/menu/dishes/{id}`         | Eliminar un plato          |

### svc-orders

| Metodo | Endpoint                | Descripcion                        |
|--------|---------------------------|--------------------------------------|
| POST   | `/api/orders`               | Crear un pedido (valida contra svc-menu) |
| GET    | `/api/orders`               | Listar todos los pedidos             |
| GET    | `/api/orders/{id}`          | Obtener un pedido por id             |
| DELETE | `/api/orders/{id}`          | Eliminar un pedido                   |

### Documentacion Swagger

- svc-menu: `http://localhost:8081/swagger-ui.html`
- svc-orders: `http://localhost:8082/swagger-ui.html`

## Reglas de negocio de svc-orders

Al crear un pedido (`POST /api/orders`), el servicio:

1. Consulta `GET /api/menu/dishes/{dishId}` en `svc-menu` mediante `WebClient`.
2. Si el plato no existe, responde `404` con el mensaje: `"El plato con id X no existe."`
3. Si el plato existe pero `available = false`, responde `400` con el mensaje: `"El plato no esta disponible."`
4. Si el plato existe y esta disponible, calcula `total = price * quantity` y guarda el pedido con estado `PENDING`.

## Postman

La coleccion completa se encuentra en [`postman/RestauranteTech.postman_collection.json`](postman/RestauranteTech.postman_collection.json).

Para importarla:

1. Abrir Postman.
2. `Import` -> seleccionar el archivo `RestauranteTech.postman_collection.json`.
3. La variable `baseUrl` ya esta configurada como `http://localhost:8080`.

## Estructura del proyecto

```
restaurantetech/
├── docker-compose.yml
├── nginx/
│   └── nginx.conf
├── postman/
│   └── RestauranteTech.postman_collection.json
├── README.md
├── svc-menu/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/java/com/restaurantetech/svcmenu/
│       ├── controller/
│       ├── service/
│       │   └── impl/
│       ├── repository/
│       ├── entity/
│       ├── dto/
│       │   ├── request/
│       │   └── response/
│       ├── mapper/
│       ├── exception/
│       └── config/
└── svc-orders/
    ├── Dockerfile
    ├── pom.xml
    └── src/main/java/com/restaurantetech/svcorders/
        ├── controller/
        ├── service/
        │   └── impl/
        ├── repository/
        ├── entity/
        ├── dto/
        │   ├── request/
        │   └── response/
        ├── mapper/
        ├── exception/
        ├── config/
        └── client/
```
