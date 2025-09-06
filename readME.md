Para que el código fuera más limpio, organizado y eficiente, se tomaron varias decisiones clave durante su desarrollo.

1. El sitio web es una sola página

En vez de crear varias páginas HTML, se optó por un sitio web de una sola página. Esto significa que todas las secciones del sitio (Inicio, Añadir Aviso, Listado, Estadísticas, etc.) están en un solo archivo: animalia.html.

La navegación se maneja con una función llamada mostrarSeccion() en el archivo validador.js, que simplemente oculta una sección y muestra otra, sin recargar la página. Esto hace que el sitio se sienta más rápido y fácil de usar, además de mantener el código de navegación en un solo lugar.

2. El código de JavaScript está en módulos

El código de JavaScript se dividió en varios archivos, cada uno con una tarea específica. Esta separación hace que sea más fácil encontrar errores, añadir nuevas funciones y que otras personas entiendan cómo funciona el código.

validador.js: Se encarga de validar los formularios y de la navegación entre secciones.
listado.js: Crea las listas de mascotas y la vista detallada de cada una.
estadisticas.js: Genera los gráficos y estadísticas.
select.js: Carga dinámicamente las regiones y comunas en los formularios.
datos_comuna.js y datos.js: Solo contienen los datos (como nombres de comunas, etc.), separados de la lógica del programa.

3. El contenido se crea automáticamente

Gran parte del contenido de la página, como las listas de mascotas, no está escrito directamente en el archivo HTML. Se genera automáticamente con JavaScript usando los datos guardados en el código.

Esto hace que la página sea más flexible. Para añadir, quitar o cambiar un aviso de adopción, solo hay que modificar los datos; no es necesario tocar el código HTML.

4. Mejoras para el usuario

Se agregaron funciones para que la página fuera más fácil y agradable de usar:

Validación de formularios visual: En lugar de mostrar mensajes emergentes (pop-ups) molestos, los errores de los formularios aparecen como texto rojo justo debajo del campo que necesita corrección.

Ventana de fotos (Modal): Al hacer clic en una foto de una mascota, esta se abre en una ventana que se superpone a la página. Así, se puede ver la imagen en grande sin tener que ir a una página nueva.

Referencias:
https://developer.mozilla.org/es/docs/Web/API/Document_Object_Model/Introduction
https://developer.mozilla.org/es/docs/Web/CSS/position
https://developer.mozilla.org/es/docs/Learn_web_development/Core/Scripting/Events
https://developer.mozilla.org/es/docs/Web/JavaScript/Reference/Functions/Arrow_functions
https://www.chartjs.org/docs/latest/
https://developer.mozilla.org/es/docs/Web/CSS/CSS_flexible_box_layout/Basic_concepts_of_flexbox
https://www.w3schools.com/howto/howto_css_modals.asp
