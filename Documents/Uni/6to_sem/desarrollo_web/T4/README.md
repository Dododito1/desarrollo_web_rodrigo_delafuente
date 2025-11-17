# README Tarea 4

Este archivo explica las decisiones de la Tarea 4 y la implementación de la nueva funcionalidad de evaluación.

## 1. Arquitectura

Se usó la arquitectura MVC de las auxiliares. El proyecto se separó en paquetes:

* `model`: Clases de las tablas (`@Entity`).
* `repository`: Interfaces `JpaRepository` para las consultas. Aquí van las `@Query` de las estadísticas.
* `service`: Lógica de negocio (ej. `AvisoService`). Separa al controlador de la base de datos.
* `controller`: Separado en `WebController` (para HTML) y `ApiController` (para JSON/JavaScript).
* `dto`: Clases para validar los formularios (`AvisoFormDTO`, `NotaDTO`). Se usan con `@Valid` para no exponer las entidades en los formularios.

## 2. Implementación Tarea 4 (Evaluación)

La Tarea 4 pedía que la evaluación fuera asíncrona (sin recargar la página).

1.  HTML (`listado_avisos.html`):
    * Se cambió el `prompt()` por un `<form>` en cada fila de la tabla (con un `<select>` 1-7).
    * El `<span>` de la nota tiene un ID único (ej. `nota-span-123`) para poder actualizarlo.

2.  JavaScript (`evaluacion.js`):
    * Se creó este archivo JS (no se dejó el script en el HTML).
    * El HTML pasa el ID del aviso al JS usando `th:data-aviso-id="${aviso.id}"`.
    * El JS captura el evento `submit`, usa `event.preventDefault()`, y lee el ID con `form.dataset.avisoId`.
    * Usa `fetch` (POST) para mandar la nota al API (`/api/aviso/{id}/evaluar`).
    * Al recibir el JSON de vuelta, el script actualiza el texto del `<span>` (`#nota-span-123`).

3.  API Backend (`ApiController.java`):
    * Endpoint `POST /api/aviso/{id}/evaluar`.
    * Usa un `NotaDTO` para validar que la nota esté entre 1 y 7.
    * Si es válida, guarda la nota y recalcula el promedio.
    * Devuelve un JSON con `success: true` y el `nuevoPromedio`.

## 3. Detalles/Fixes de la Migración

Hubo problemas al migrar T3 porque la base de datos no coincidía 100% con los modelos. Como no se podía modificar el `.sql`, se adaptó el código.

* `fecha_entrega`: La BD tenía esta columna como `NOT NULL` (sin default). El `INSERT` fallaba.
    * Solución: Se añadió `fechaEntrega` al `AvisoAdopcion.java` y en el `AvisoService` se le asigna `LocalDateTime.now()` (la misma que `fecha_ingreso`) para que no sea nulo.

* `unidad_medida`: El HTML de T3 usaba `value="m"` y `value="a"`, pero el `db.py` estaba desactualizado (`dias`, `semanas`...). El `INSERT` fallaba con `Data truncated`.
    * Solución: Se corrigió el `Enum` de Java (`AvisoAdopcion.java`) para que use `public enum UnidadMedida { m, a }`.

* Validación W3C (Botones): El validador reclamaba por `<button>` dentro de `<a>` en el menú.
    * Solución: Se quitaron los `<button>` y se creó una clase `.btn-nav` en `styles.css` para que los `<a>` parezcan botones.

* Cero `alert()`/`prompt()`: Los formularios mostraban pop-ups de validación del navegador.
    * Solución: Se agregó `novalidate` a todos los `<form>` (`agregar_aviso`, `detalle_aviso` y `listado_avisos`). Esto desactivó los pop-ups y dejó que los `.js` (ej. `validador.js`) y Thymeleaf (errores del servidor) muestren los errores visualmente en el HTML.

## 4. Referencias

* Spring Data JPA: [https://spring.io/guides/gs/accessing-data-jpa/](https://spring.io/guides/gs/accessing-data-jpa/)
* Validación de Formularios: [https://www.baeldung.com/spring-boot-bean-validation](https://www.baeldung.com/spring-boot-bean-validation)
* Formularios con Thymeleaf: [https://www.baeldung.com/thymeleaf-spring-mvc-form-tutorial](https://www.baeldung.com/thymeleaf-spring-mvc-form-tutorial)
* APIs REST: [https://spring.io/guides/gs/rest-service/](https://spring.io/guides/gs/rest-service/)
* Consultas con @Query: [https://www.baeldung.com/spring-data-jpa-query](https://www.baeldung.com/spring-data-jpa-query)
* Subida de Archivos: [https://spring.io/guides/gs/uploading-files/](https://spring.io/guides/gs/uploading-files/)
