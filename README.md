# BookNest Backend

Backend REST de `BookNest`, una biblioteca digital hecha con Spring Boot.

## Base URL

```text
http://localhost:8080
```

## Ejecutar

El backend ahora usa PostgreSQL como base persistente.

### Opcion 1: local

Necesitas una base PostgreSQL creada, por ejemplo `booknest`.

Variables recomendadas:

```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/booknest
export DATABASE_USERNAME=postgres
export DATABASE_PASSWORD=postgres
```

Luego ejecuta:

```bash
./mvnw spring-boot:run
```

### Opcion 2: Railway

En Railway debes crear un servicio PostgreSQL y definir estas variables en tu backend:

```text
DATABASE_URL
DATABASE_USERNAME
DATABASE_PASSWORD
```

Con eso Spring Boot se conecta a una base persistente y los datos ya no se pierden al reiniciar.

## Stack

- Java 17
- Spring Boot 3
- Maven
- Spring Web
- Spring Data JPA
- PostgreSQL

## Datos iniciales

Se cargan automaticamente:

- 2 usuarios
- 20 libros
- favoritos de ejemplo
- historial de lectura de ejemplo

Usuario de prueba:

```json
{
  "email": "danna@test.com",
  "password": "123456"
}
```

## CORS

- `http://localhost:5173`
- `http://127.0.0.1:5173`

## Endpoints

### 1. Registrar usuario

`POST /api/auth/register`

Body:

```json
{
  "name": "Danna",
  "email": "danna@test.com",
  "password": "123456"
}
```

### 2. Login

`POST /api/auth/login`

Body:

```json
{
  "email": "danna@test.com",
  "password": "123456"
}
```

### 3. Listar libros

`GET /api/books/list`

Devuelve la lista de libros cargados al iniciar.

### 4. Obtener favoritos de un usuario

`GET /api/user/favorites/{userId}`

Ejemplo:

```text
GET /api/user/favorites/1
```

### 5. Agregar favorito

`POST /api/user/favorites`

Body:

```json
{
  "userId": 1,
  "bookId": 3
}
```

### 6. Eliminar favorito

`DELETE /api/user/favorites`

Body:

```json
{
  "userId": 1,
  "bookId": 3
}
```

### 7. Obtener historial de lectura

`GET /api/user/history/{userId}`

Ejemplo:

```text
GET /api/user/history/1
```

### 8. Agregar o actualizar historial

`POST /api/user/history`

Body:

```json
{
  "userId": 1,
  "bookId": 4,
  "status": "LEYENDO"
}
```

Valores validos para `status`:

- `LEYENDO`
- `TERMINADO`

### 9. Eliminar historial

`DELETE /api/user/history`

Body:

```json
{
  "userId": 1,
  "bookId": 4
}
```

## Ejemplos curl

### Registrar

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name":"Maria",
    "email":"maria@test.com",
    "password":"123456"
  }'
```

### Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email":"danna@test.com",
    "password":"123456"
  }'
```

### Libros

```bash
curl http://localhost:8080/api/books/list
```

### Agregar favorito

```bash
curl -X POST http://localhost:8080/api/user/favorites \
  -H "Content-Type: application/json" \
  -d '{
    "userId":1,
    "bookId":3
  }'
```

### Eliminar favorito

```bash
curl -X DELETE http://localhost:8080/api/user/favorites \
  -H "Content-Type: application/json" \
  -d '{
    "userId":1,
    "bookId":3
  }'
```

### Agregar o actualizar historial

```bash
curl -X POST http://localhost:8080/api/user/history \
  -H "Content-Type: application/json" \
  -d '{
    "userId":1,
    "bookId":4,
    "status":"LEYENDO"
  }'
```

### Eliminar historial

```bash
curl -X DELETE http://localhost:8080/api/user/history \
  -H "Content-Type: application/json" \
  -d '{
    "userId":1,
    "bookId":4
  }'
```

## Base de datos

Configuracion usada por Spring:

```properties
spring.datasource.url=${DATABASE_URL:jdbc:postgresql://localhost:5432/booknest}
spring.datasource.username=${DATABASE_USERNAME:postgres}
spring.datasource.password=${DATABASE_PASSWORD:postgres}
```

`ddl-auto=update` mantiene las tablas y permite persistencia entre reinicios.
