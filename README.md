# Catálogo de películas · Ejemplo del patrón MVC

Aplicación web hecha con **Spring Boot 4.1.2**, **Java 25**, **Thymeleaf** y **H2** (base de datos en memoria).
Permite listar, buscar, agregar, editar y eliminar películas.

## Dónde está cada parte del patrón

| Parte | Archivos | Qué hace |
|---|---|---|
| **Modelo** | `modelo/Pelicula.java`, `modelo/PeliculaRepository.java`, `modelo/PeliculaService.java` | Datos, validaciones, reglas de negocio y acceso a la base de datos |
| **Vista** | `resources/templates/peliculas/lista.html`, `formulario.html` | Lo que ve el usuario (HTML). Solo muestra lo que le manda el controlador |
| **Controlador** | `controlador/PeliculaController.java`, `controlador/InicioController.java` | Recibe las peticiones, le pide datos al modelo y elige qué vista mostrar |

Flujo de una petición: **Navegador → Controlador → Modelo → Controlador → Vista → Navegador**

## Requisitos

- Spring Tools for Eclipse (STS) 5.x
- JDK 25 (el mismo que usan los demás proyectos del workspace)
- Conexión a internet la primera vez, para que Maven descargue las dependencias

No hace falta instalar ninguna base de datos: H2 vive en memoria y se llena sola con 5 películas de ejemplo al arrancar.

## Cómo importarlo en STS

1. Abre STS con el workspace `workspace-spring-tools-for-eclipse-5.4.0.RELEASE`.
2. Menú **File → Import...**
3. Elige **Maven → Existing Maven Projects** y da clic en **Next**.
4. En **Root Directory** da clic en **Browse...** y selecciona la carpeta `catalogo-peliculas`.
5. Verifica que aparezca marcado `/pom.xml` y da clic en **Finish**.
6. Espera a que termine la barra de progreso de abajo a la derecha (Maven descarga las dependencias).
   Si el proyecto queda con una "X" roja: clic derecho en el proyecto → **Maven → Update Project...** → **OK**.

## Cómo ejecutarlo

**Desde STS (recomendado):**

1. En el **Boot Dashboard** (abajo a la izquierda), busca `catalogo-peliculas` dentro de *local*.
2. Selecciónalo y da clic en el botón de **Start** (▶).
   - Otra forma: clic derecho en el proyecto → **Run As → Spring Boot App**.
3. En la consola debe aparecer algo como `Tomcat started on port 8080` y `Started CatalogoPeliculasApplication`.
4. Abre el navegador en **http://localhost:8080**

**Desde la terminal (opcional):** dentro de la carpeta `catalogo-peliculas`:

```
mvnw.cmd spring-boot:run
```

Para detenerlo: botón **Stop** (■) en el Boot Dashboard o en la consola, o `Ctrl + C` en la terminal.

## Pruebas que puedes hacer

- Buscar "matrix" en el cuadro de búsqueda.
- Agregar una película dejando campos vacíos: el formulario muestra los errores de validación.
- Editar y eliminar una película.
- Al reiniciar la aplicación los datos vuelven a las 5 películas iniciales (la base está en memoria).

## Problemas comunes

| Problema | Solución |
|---|---|
| `Port 8080 was already in use` | Detén la otra aplicación, o cambia `server.port` en `application.properties` (por ejemplo a 8090) |
| `release version 25 not supported` | El proyecto no está usando JDK 25. Clic derecho en el proyecto → Properties → Java Build Path → Libraries, y elige JDK 25 |
| Errores en rojo justo después de importar | Clic derecho en el proyecto → Maven → Update Project... → marca "Force Update of Snapshots/Releases" → OK |
| La página sale sin estilos | Recarga con `Ctrl + F5` |
