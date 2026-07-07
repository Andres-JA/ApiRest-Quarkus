# API REST de Productos con Quarkus + PostgreSQL

API CRUD de productos desarrollada con Quarkus, Hibernate Panache y PostgreSQL.

## Tecnologías

- **Java 25** con Quarkus 3.37.1
- **PostgreSQL 18** como base de datos
- **Hibernate ORM con Panache** (patrón active record)
- **Hibernate Validator** para validaciones
- **Swagger UI** para documentación interactiva
- **REST Jackson** para serialización JSON

## Configuración de base de datos

```
Base de datos: Quarkus
Usuario: postgres
Contraseña: 12345
Puerto: 5432
Host: localhost
```

## Entidad Producto

| Campo | Tipo | Validación |
|-------|------|------------|
| id | Long (autogenerado) | - |
| nombre | String | @NotBlank |
| descripcion | String | - |
| precio | Double | @Min(0) |
| stock | Integer | @Min(0) |

## Endpoints de la API

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/productos` | Listar todos los productos |
| GET | `/productos/{id}` | Obtener un producto por ID |
| POST | `/productos` | Crear un nuevo producto |
| PUT | `/productos/{id}` | Actualizar un producto existente |
| DELETE | `/productos/{id}` | Eliminar un producto |

## Swagger UI

Disponible en: `http://localhost:8081/swagger`

## Ejecutar en modo desarrollo

```shell
./mvnw quarkus:dev
```

La aplicación se ejecuta en `http://localhost:8081`.

## Docker Compose

```shell
docker-compose up -d
```

> Nota: En Docker se usan credenciales distintas (`quarkus`/`quarkus`) y base `productosdb`, configuradas para red interna.
