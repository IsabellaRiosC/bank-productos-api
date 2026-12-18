# productos-api

API REST de productos (Spring Boot 3 + Java 21 + MongoDB) con enfoque **contract-first**.

- Base de datos: `Tiendapedidos`
- Colección: `Productos`
- Contrato: `src/main/resources/openapi/productos-api.yaml`

## Arquitectura (hexagonal)

| Capa | Paquete | Responsabilidad |
|------|---------|-----------------|
| Dominio | `domain` | Modelo y excepciones de negocio, sin dependencias de framework |
| Aplicación | `application` | Casos de uso (`port.in`), puertos de salida (`port.out`) y servicios |
| Adaptador de entrada | `adapter.in.web` | Controller que implementa la interfaz generada por OpenAPI, mappers y manejo de errores |
| Adaptador de salida | `adapter.out.persistence` | Documento Mongo, repositorio Spring Data y adapter que implementa el puerto |
| Configuración | `config` | Beans transversales |

`target/generated-sources/openapi` se genera en cada build (no se versiona).

## Ejecutar

```bash
# 1) MongoDB local (opcional si ya usas tu instancia de Compass)
docker compose up -d mongo

# 2) API
mvn spring-boot:run
```

Por defecto conecta a `mongodb://localhost:27017/Tiendapedidos`. Para cambiarlo: `MONGODB_URI=...`.

- Swagger UI: http://localhost:8080/swagger-ui.html
- Health: http://localhost:8080/actuator/health

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/v1/productos?page=0&size=20` | Lista paginada |
| GET | `/api/v1/productos/{id}` | Detalle por id |
| POST | `/api/v1/productos` | Crea un producto |

```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -d '{"codigo":"PROD-001","nombre":"Teclado mecánico","precio":149.90,"stock":25,"categoria":"Periféricos"}'

curl "http://localhost:8080/api/v1/productos?page=0&size=10"
```

## Tests

```bash
mvn test
```

## Nota sobre el esquema

`ProductoDocument` define los campos: `codigo`, `nombre`, `descripcion`, `precio`, `stock`,
`categoria`, `activo`, `fechaCreacion`. Si tu colección `Productos` ya tiene documentos con otros
campos, ajusta `ProductoDocument`, el YAML y los mappers para que coincidan.

## Despliegue en AKS (laboratorio cardops)

Comparte el grupo `rg-cardops-demo`, el AKS, el APIM y la cuenta de Cosmos con `transactions-service`.

- Pipeline: `.github/workflows/ci-producer.yml` (push a `main` o manual). Compila y prueba con Java 17, publica
  `<DOCKERHUB_USERNAME>/productos-api` en DockerHub y despliega `k8s/`.
- Secrets del repositorio: `AZURE_CREDENTIALS`, `DOCKERHUB_USERNAME`, `DOCKERHUB_TOKEN`.
- Base de datos: `bankx` en Cosmos, colección `Productos` (secret de Kubernetes `productos-mongo-secret`).
- Ruta pública: `https://apim-cardops-demo.azure-api.net/cardops/api/v1/productos` (requiere las operaciones en APIM).
- No ejecutar `docker/mongo-init/01-init.js` contra Cosmos: crea un índice único sobre `codigo`, campo que los
  documentos no tienen, y solo permitiría guardar un producto.
