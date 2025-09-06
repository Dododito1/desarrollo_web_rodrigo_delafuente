window.addEventListener("DOMContentLoaded", () => {
  const regionSelect = document.getElementById("region");
  const comunaSelect = document.getElementById("comuna");

  // Se itera sobre los datos de "datos_comuna.js" y se crea una opción para cada región.
  if (window.region_comuna && window.region_comuna.regiones) {
    region_comuna.regiones.forEach(region => {
      const option = document.createElement("option");
      option.value = region.nombre; // El valor de la opción
      option.textContent = region.nombre; // El texto visible para el usuario
      regionSelect.appendChild(option);
    });
  }

  // Esta función se ejecuta cada vez que el usuario cambia la región.
  function actualizarComunas() {
    const regionSeleccionada = regionSelect.value;
    
    // Limpia las comunas anteriores
    comunaSelect.innerHTML = '<option value="">Seleccione una comuna</option>';
    
    if (regionSeleccionada) {
      // Busca la región seleccionada en el objeto de datos
      const regionEncontrada = region_comuna.regiones.find(r => r.nombre === regionSeleccionada);
      
      // Si la encuentra, puebla el selector de comunas con sus datos
      if (regionEncontrada) {
        regionEncontrada.comunas.forEach(comuna => {
          const option = document.createElement("option");
          option.value = comuna.nombre;
          option.textContent = comuna.nombre;
          comunaSelect.appendChild(option);
        });
      }
    }
  }

  // Se asigna la función "actualizarComunas" al evento "change" del selector de regiones.
  regionSelect.addEventListener("change", actualizarComunas);
});