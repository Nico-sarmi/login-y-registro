# clientes_login

Proyecto Maven minimal para evidencia SENA:
Servicio web REST con endpoints `/register` y `/login`.

Tecnologías:
- Java 17
- SparkJava (HTTP)
- Gson (JSON)
- jBCrypt (hash de contraseñas)
- MySQL (persistencia)

## Archivos importantes
- `pom.xml`
- `db/create_users.sql`
- `src/main/java/com/gymapp/...` (código fuente)

## Configuración
1. Crear la base de datos y la tabla ejecutando `db/create_users.sql` en MySQL.
2. Editar `src/main/resources/db.properties` y configurar `db.url`, `db.user`, `db.password`.
3. Ejecutar con Maven:
   ```
   mvn clean package
   java -jar target/clientes_login-1.0-SNAPSHOT-jar-with-dependencies.jar
   ```
   El servicio escuchará por defecto en `http://localhost:4567`.

## Endpoints (JSON)
- POST /register
  - Body: `{ "username": "nico", "password": "Secreto123" }`
  - Respuesta 200: `{ "message": "Registro exitoso" }` o 400 con `{ "error": "El usuario ya existe" }`

- POST /login
  - Body: `{ "username": "nico", "password": "Secreto123" }`
  - Respuesta 200: `{ "message": "Autenticación satisfactoria" }` o 401 con `{ "error": "Credenciales inválidas" }`

## Evidencias sugeridas para entregar
- Capturas de Postman con respuestas (register ok, register exist, login ok, login fail)
- `db/create_users.sql`
- `README.md`
- Link al repo en GitHub con commits

