// Función global para mostrar secciones
// Se define de forma global para que todos los scripts (listado.js, estadisticas.js, etc.) puedan usarla
function mostrarSeccion(idSeccion) {
    document.querySelectorAll('.seccion').forEach(seccion => {
        seccion.style.display = 'none';
    });
    const seccionActiva = document.getElementById(idSeccion);
    if (seccionActiva) {
        seccionActiva.style.display = 'block';
    }
}

// Lógica de Navegación y Eventos del Formulario 
document.addEventListener("DOMContentLoaded", function() {
    
    // Asignar eventos a los botones de navegación principales
    document.getElementById("btn-inicio").onclick = () => mostrarSeccion("portada-seccion");
    document.getElementById("btn-agregar-aviso").onclick = () => mostrarSeccion("agregar-aviso-seccion");
    document.getElementById("btn-ver-listado").onclick = () => mostrarSeccion("ver-listado-seccion");
    document.getElementById("btn-estadisticas").onclick = () => mostrarSeccion("estadisticas-seccion");
    document.getElementById("logo-link").onclick = (e) => {
        e.preventDefault();
        mostrarSeccion("portada-seccion");
    };

    // Asignar evento al botón de envío del formulario
    document.getElementById("enviar-aviso").addEventListener('click', validarFormulario);

    // Lógica para agregar más fotos
    document.getElementById("agregar-foto").addEventListener("click", function() {
        const container = document.getElementById("fotos-container");
        if (container.children.length < 5) {
            const newFile = document.createElement("input");
            newFile.type = "file";
            newFile.name = "foto[]";
            newFile.accept = "image/*";
            container.appendChild(newFile);
        } else {
            alert("No se pueden agregar más de 5 fotos.");
        }
    });
});

// Lógica de Validación 

const mostrarError = (id, mensaje) => {
    const elemento = document.getElementById(id);
    if (elemento) {
        elemento.textContent = mensaje;
    }
};

const limpiarErrores = () => {
    document.querySelectorAll('.error-mensaje').forEach(span => {
        span.textContent = '';
    });
};

const validarFormulario = () => {
    limpiarErrores();
    let esValido = true;

    // Funciones de Validación Individual 
    const validarObligatorio = (valor, idError, mensaje) => {
        if (!valor || valor.trim() === "") {
            mostrarError(idError, mensaje);
            return false;
        }
        return true;
    };
    
    const validarLargo = (valor, min, max, idError, mensaje) => {
        if (!valor || valor.length < min || valor.length > max) {
            mostrarError(idError, mensaje);
            return false;
        }
        return true;
    };

    const validarEmail = (email) => {
        const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!email || !regex.test(email) || email.length > 100) {
            mostrarError("error-email", "El email no es válido o es muy largo.");
            return false;
        }
        return true;
    };
    
    const validarCelular = (celular) => {
        if (!celular || celular.trim() === '') return true; 
        const regex = /^\+569\d{8}$/;
        if (!regex.test(celular)) {
            mostrarError("error-celular", "El celular debe tener el formato +56912345678.");
            return false;
        }
        return true;
    };
    
    const validarFotos = () => {
        const fotos = document.querySelectorAll('input[type="file"][name="foto[]"]');
        const count = Array.from(fotos).filter(input => input.files.length > 0).length;
        if (count < 1 || count > 5) {
            mostrarError("error-foto", "Debe subir entre 1 y 5 fotos.");
            return false;
        }
        return true;
    };

    // Ejecución de las validaciones 
    if (!validarObligatorio(document.getElementById("region").value, "error-region", "La región es obligatoria.")) esValido = false;
    if (!validarObligatorio(document.getElementById("comuna").value, "error-comuna", "La comuna es obligatoria.")) esValido = false;
    if (!validarLargo(document.getElementById("nombre").value, 3, 200, "error-nombre", "El nombre debe tener entre 3 y 200 caracteres.")) esValido = false;
    if (!validarEmail(document.getElementById("email").value)) esValido = false;
    if (!validarCelular(document.getElementById("celular").value)) esValido = false;
    if (!validarObligatorio(document.getElementById("tipo-mascota").value, "error-tipo-mascota", "Debe seleccionar un tipo.")) esValido = false;
    if (!validarObligatorio(document.getElementById("cantidad").value, "error-cantidad", "La cantidad es obligatoria.")) esValido = false;
    if (!validarObligatorio(document.getElementById("edad").value, "error-edad", "La edad es obligatoria.")) esValido = false;
    if (!validarObligatorio(document.getElementById("unidad-medida-edad").value, "error-edad", "Seleccione meses o años.")) esValido = false;
    if (!validarFotos()) esValido = false;

    if (!esValido) {
        return;
    }

    if (confirm("¿Está seguro que desea agregar este aviso?")) {
        agregarAvisoATabla();
        alert("¡Aviso agregado con éxito!");
        document.getElementById('form-aviso').reset();
        limpiarErrores();
        document.getElementById("fotos-container").innerHTML = '<input type="file" name="foto[]" accept="image/*">';
        mostrarSeccion('portada-seccion');
    }
};


const agregarAvisoATabla = () => {
    const tabla = document.getElementById("tabla-principal").getElementsByTagName('tbody')[0];
    const nuevaFila = tabla.insertRow(0);

    // Obtener valores
    const comuna = document.getElementById("comuna").options[document.getElementById("comuna").selectedIndex].text;
    const sector = document.getElementById("sector").value;
    const tipo = document.getElementById("tipo-mascota").value;
    const cantidad = document.getElementById("cantidad").value;
    const edad = document.getElementById("edad").value;
    const unidadEdad = document.getElementById("unidad-medida-edad").value;
    const fotoInput = document.querySelector('input[type="file"][name="foto[]"]');

    // Celda Fecha
    const fecha = new Date();
    const fechaStr = `${fecha.getFullYear()}-${String(fecha.getMonth() + 1).padStart(2, '0')}-${String(fecha.getDate()).padStart(2, '0')}`;
    const horaStr = `${String(fecha.getHours()).padStart(2, '0')}:${String(fecha.getMinutes()).padStart(2, '0')}`;
    nuevaFila.insertCell(0).innerHTML = `${fechaStr}<br>${horaStr}`;

    // Otras celdas
    nuevaFila.insertCell(1).textContent = comuna;
    nuevaFila.insertCell(2).textContent = sector;
    nuevaFila.insertCell(3).textContent = `${cantidad} ${tipo}(s), ${edad} ${unidadEdad}`;

    // Celda Foto
    const celdaFoto = nuevaFila.insertCell(4);
    if (fotoInput.files && fotoInput.files[0]) {
        const reader = new FileReader();
        reader.onload = (e) => {
            celdaFoto.innerHTML = `<img src="${e.target.result}" alt="${tipo}" width="80">`;
        };
        reader.readAsDataURL(fotoInput.files[0]);
    } else {
        celdaFoto.textContent = "Sin foto";
    }
};