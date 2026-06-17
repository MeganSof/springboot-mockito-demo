# Spring Boot Mockito Demo

Proyecto utilizado como ejemplo práctico para una investigación sobre pruebas unitarias en Spring Boot utilizando JUnit 5 y Mockito.

## Módulo utilizado

El proyecto implementa un módulo sencillo de mascotas (`Pet`) con las siguientes capas:

- `Pet`: entidad JPA.
- `PetRepository`: repositorio con Spring Data JPA.
- `PetService`: capa de servicios con la lógica de negocio.
- `PetController`: controlador REST.
- `PetServiceTest`: pruebas unitarias con JUnit 5 y Mockito.

## Pruebas implementadas

La clase `PetServiceTest` incluye escenarios exitosos y escenarios de error:

- Retornar una mascota cuando existe.
- Lanzar excepción cuando la mascota no existe.
- Guardar una mascota con datos válidos.
- Lanzar excepción cuando el nombre está vacío.
- Retornar una lista de mascotas.
- Eliminar una mascota cuando existe.

## Tecnologías

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- JUnit 5
- Mockito

## Ejecutar pruebas

```bash
./mvnw test
```

En Windows:

```bash
mvnw.cmd test
```

## Endpoints básicos

```http
GET /pets
GET /pets/{id}
POST /pets
DELETE /pets/{id}
```

Ejemplo para crear una mascota:

```json
{
  "name": "Luna",
  "species": "Perro",
  "age": 3
}
```
