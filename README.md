# Aplicación de Recetas en Android

## Análisis del Proyecto

Este proyecto es una aplicación de recetas desarrollada en Kotlin para Android, siguiendo un enfoque moderno y basado en las mejores prácticas de la industria.

### Arquitectura y Tecnologías Clave

* **Arquitectura:** Se utiliza el patrón de diseño **MVVM (Model-View-ViewModel)** para separar la lógica de negocio de la interfaz de usuario, lo que mejora la modularidad, la mantenibilidad y la capacidad de prueba del código.
* **Interfaz de Usuario (UI):** La UI está construida con **Jetpack Compose**, la moderna caja de herramientas declarativa de Android. Esto permite crear interfaces de usuario de forma más rápida e intuitiva, con un enfoque en la composición de componentes en lugar de la manipulación de vistas.
* **Navegación:** Se gestiona con **Jetpack Navigation**, un componente que facilita la navegación entre las diferentes pantallas de la aplicación, manejando automáticamente el "back stack" y los argumentos de navegación.
* **Base de Datos:** Para la persistencia de datos local se utiliza **ROOM**, una capa de abstracción sobre SQLite. ROOM simplifica las interacciones con la base de datos, proporciona seguridad en tiempo de compilación para las consultas SQL y maneja los hilos de manera eficiente.
* **Inyección de Dependencias:** **Hilt** (basado en Dagger) se utiliza para la inyección de dependencias, lo que reduce el acoplamiento entre los componentes de la aplicación y facilita la reutilización del código y las pruebas unitarias.
* **Concurrencia:** Se emplean las **Corrutinas de Kotlin** para manejar las operaciones asíncronas (como las consultas a la base de datos) sin bloquear el hilo principal de la UI, garantizando una experiencia de usuario fluida.

### Funcionalidades Implementadas

* **Pantalla Principal (`MainScreen`):**
    * Una barra de búsqueda en la parte superior para filtrar recetas por nombre.
    * Una sección de "tags" (etiquetas) que permite a los usuarios filtrar las recetas al tocar una de ellas.
    * Una lista de tarjetas (`Card`) que muestran una vista previa de cada receta, incluyendo su imagen, nombre, descripción y etiquetas.
* **Pantalla de Detalle (`DetailScreen`):**
    * Muestra la información completa de una receta seleccionada.
    * Incluye la imagen de la receta en la parte superior.
    * El nombre de la receta y un botón funcional para compartirla a través de un Intent.
    * Una fila de iconos con información nutricional (carbohidratos, proteínas, grasas) y de preparación (porciones, tiempo).
    * Listas detalladas de ingredientes y pasos de preparación.
* **Base de Datos y Datos de Ejemplo:**
    * Se ha implementado una base de datos local con ROOM.
    * Se han definido los campos de la tabla `RecetaEntity` según los requerimientos.
    * Los campos `tags`, `ingredientes` y `preparacion` se manejan como `List<String>` y se almacenan en la base de datos como una sola `String` JSON mediante un `TypeConverter`, lo que permite una mayor flexibilidad en el modelo de datos.
    * La base de datos se pre-pobla con 4 recetas de ejemplo en la primera ejecución de la aplicación, lo que asegura que la aplicación tenga contenido al iniciar.

### Estructura de la Aplicación

El código se organiza en una estructura de directorios lógica para mejorar la claridad y la escalabilidad del proyecto:

* `ui/`: Contiene la lógica y la interfaz de usuario (ViewModels, Screens, etc.).
* `data/`: Maneja la capa de datos, incluyendo la base de datos ROOM y el repositorio.
* `di/`: Módulos de inyección de dependencias de Hilt.
* `navigation/`: Lógica de navegación de Jetpack Compose.
