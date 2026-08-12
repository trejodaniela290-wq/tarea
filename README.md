# API de CV (Spring Boot + JSON en disco)

API RESTful para gestionar la información de un Currículum Vítae: datos personales
y cuatrimestres (habilidades técnicas, habilidades blandas, proyectos y logros),
con operaciones CRUD completas sobre los cuatrimestres.

Los datos se guardan en `data/cv.json`, un archivo en disco que se lee al iniciar
la aplicación y se sobrescribe cada vez que se hace un cambio (POST/PUT/DELETE),
así que la información persiste entre ejecuciones.

## Requisitos

- Java 17+
- Maven 3.8+

## Cómo correrla

```bash
cd cv-api
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Endpoints

### Datos personales

| Método | Ruta                     | Descripción                  |
|--------|--------------------------|-------------------------------|
| GET    | `/api/datos-personales`  | Obtiene los datos personales |
| PUT    | `/api/datos-personales`  | Reemplaza los datos personales |

Ejemplo `PUT`:
```bash
curl -X PUT http://localhost:8080/api/datos-personales \
  -H "Content-Type: application/json" \
  -d '{
        "nombre": "Tu Nombre",
        "email": "tu@correo.com",
        "telefono": "555-1234",
        "universidad": "Tu Universidad",
        "carrera": "Tu Carrera"
      }'
```

### Cuatrimestres (CRUD completo)

| Método | Ruta                          | Descripción                        |
|--------|-------------------------------|-------------------------------------|
| GET    | `/api/cuatrimestres`          | Lista todos los cuatrimestres      |
| GET    | `/api/cuatrimestres/{numero}` | Obtiene un cuatrimestre por número |
| POST   | `/api/cuatrimestres`          | Crea un nuevo cuatrimestre         |
| PUT    | `/api/cuatrimestres/{numero}` | Actualiza un cuatrimestre existente|
| DELETE | `/api/cuatrimestres/{numero}` | Elimina un cuatrimestre            |

Ejemplo `POST` (crear el cuatrimestre 6):
```bash
curl -X POST http://localhost:8080/api/cuatrimestres \
  -H "Content-Type: application/json" \
  -d '{
        "numero": 6,
        "habilidadesTecnicas": ["Docker", "Kubernetes"],
        "habilidadesBlandas": ["Trabajo en equipo"],
        "proyectos": [
          {"nombre": "Proyecto final", "tecnologia": "Spring Boot", "descripcion": "API de CV"}
        ],
        "logros": ["Entrega del proyecto final"]
      }'
```

Ejemplo `GET` (uno solo):
```bash
curl http://localhost:8080/api/cuatrimestres/3
```

Ejemplo `PUT` (actualizar el cuatrimestre 5):
```bash
curl -X PUT http://localhost:8080/api/cuatrimestres/5 \
  -H "Content-Type: application/json" \
  -d '{
        "habilidadesTecnicas": ["PostgreSQL", "SQL avanzado"],
        "habilidadesBlandas": [],
        "proyectos": [],
        "logros": ["Aprendizaje de bases de datos en PostgreSQL"]
      }'
```

Ejemplo `DELETE`:
```bash
curl -X DELETE http://localhost:8080/api/cuatrimestres/6
```

### CV completo (con filtro por sección)

| Método | Ruta                            | Descripción                          |
|--------|----------------------------------|----------------------------------------|
| GET    | `/api/cv`                       | Devuelve el CV completo               |
| GET    | `/api/cv?seccion=datosPersonales` | Solo datos personales               |
| GET    | `/api/cv?seccion=cuatrimestres`   | Solo cuatrimestres                  |
| GET    | `/api/cv?seccion=habilidades`     | Solo habilidades                    |
| GET    | `/api/cv?seccion=experienciaLaboral` | Solo experiencia laboral        |

```bash
curl http://localhost:8080/api/cv
curl "http://localhost:8080/api/cv?seccion=habilidades"
```

### Habilidades (CRUD completo, independiente de los cuatrimestres)

| Método | Ruta                      | Descripción                    |
|--------|---------------------------|----------------------------------|
| GET    | `/api/habilidades`        | Lista todas las habilidades     |
| GET    | `/api/habilidades/{id}`   | Obtiene una habilidad por id    |
| POST   | `/api/habilidades`        | Crea una nueva habilidad        |
| PUT    | `/api/habilidades/{id}`   | Actualiza una habilidad         |
| DELETE | `/api/habilidades/{id}`   | Elimina una habilidad           |

Ejemplo `POST`:
```bash
curl -X POST http://localhost:8080/api/habilidades \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Trabajo en equipo", "tipo": "blanda"}'
```
(El `id` se asigna automáticamente, no hace falta mandarlo)

### Experiencia laboral (CRUD completo)

| Método | Ruta                              | Descripción                        |
|--------|-------------------------------------|---------------------------------------|
| GET    | `/api/experiencia-laboral`        | Lista toda la experiencia laboral   |
| GET    | `/api/experiencia-laboral/{id}`   | Obtiene una experiencia por id      |
| POST   | `/api/experiencia-laboral`        | Crea una nueva experiencia          |
| PUT    | `/api/experiencia-laboral/{id}`   | Actualiza una experiencia           |
| DELETE | `/api/experiencia-laboral/{id}`   | Elimina una experiencia             |

Ejemplo `POST`:
```bash
curl -X POST http://localhost:8080/api/experiencia-laboral \
  -H "Content-Type: application/json" \
  -d '{
        "empresa": "Empresa X",
        "puesto": "Practicante de desarrollo",
        "fechaInicio": "2026-01",
        "fechaFin": "2026-06",
        "descripcion": "Desarrollo de módulos backend en Spring Boot"
      }'
```
(El `id` se asigna automáticamente, no hace falta mandarlo)

## Estructura del proyecto

```
cv-api/
├── pom.xml
├── data/
│   └── cv.json                  → datos precargados (se sobrescribe con los cambios)
└── src/main/
    ├── java/com/example/cvapi/
    │   ├── CvApiApplication.java
    │   ├── model/
    │   │   ├── DatosPersonales.java
    │   │   ├── Proyecto.java
    │   │   ├── Cuatrimestre.java
    │   │   └── CvData.java
    │   ├── service/
    │   │   └── CvStorageService.java   → lee/escribe cv.json
    │   └── controller/
    │       ├── DatosPersonalesController.java
    │       └── CuatrimestreController.java
    └── resources/
        └── application.properties
```

## Notas

- Dejé `datosPersonales` vacío en `data/cv.json`; complétalo con un `PUT` o edita
  el archivo directamente antes de correr la app.
- `habilidades` y `experienciaLaboral` inician vacíos: agrégalos con `POST` una
  vez que la app esté corriendo.
- Las habilidades dentro de cada cuatrimestre (`habilidadesTecnicas` /
  `habilidadesBlandas`) son un historial de qué aprendiste en cada cuatri, y
  son independientes de la sección `/api/habilidades`, que es un catálogo
  general de habilidades con CRUD propio.
