# REST Libros

Servicio REST (Spring Boot + JPA) que registra y consulta libros en **PostgreSQL**.

| Campo   | Descripción                          |
|---------|--------------------------------------|
| id      | Autogenerado por la BD               |
| titulo  | Título del libro                     |
| autor   | Autor                                |
| isbn    | ISBN                                 |

## Ejecutar en GitHub Codespaces

1. Sube el repo a GitHub → **Code → Codespaces → Create codespace on main**.
   El `.devcontainer` levanta Java 17 y un PostgreSQL 16 (BD `libros`, usuario/clave `postgres`).
2. En la terminal del Codespace:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Abre el puerto **8080** (pestaña *Ports*) para ver la interfaz web, o usa la API.

## API

```bash
# Registrar un libro (devuelve 201 con el id generado)
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Cien años de soledad","autor":"Gabriel García Márquez","isbn":"978-0307474728"}'

# Consultar todos
curl http://localhost:8080/api/libros
```

## Configuración del Data Source

Está en `src/main/resources/application.properties` y se puede cambiar con variables de entorno:
`DB_URL`, `DB_USER`, `DB_PASSWORD` (por defecto `jdbc:postgresql://localhost:5432/libros`, `postgres`, `postgres`).

La tabla `libros` se crea sola al arrancar (`spring.jpa.hibernate.ddl-auto=update`).
