document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("form-aviso");
    if (form) {
        form.addEventListener("submit", validarFormulario);
    }
});

function validarFormulario(event) {
    let esValido = true;

    const mostrarError = (elemento, mensaje) => {
        const spanError = elemento.nextElementSibling;
        if (spanError && spanError.classList.contains("error-msg")) {
            spanError.textContent = mensaje;
            esValido = false;
        }
    };

    const limpiarErrores = () => {
        document.querySelectorAll(".error-msg").forEach(span => {
            span.textContent = "";
        });
    };

    limpiarErrores();

    const region = document.getElementById("region");
    if (region.value === "") {
        mostrarError(region, "Debe seleccionar una región.");
    }

    const comuna = document.getElementById("comuna");
    if (comuna.value === "") {
        mostrarError(comuna, "Debe seleccionar una comuna.");
    }

    const nombre = document.getElementById("nombre");
    if (nombre.value.trim().length < 4 || nombre.value.trim().length > 200) {
        mostrarError(nombre, "El nombre debe tener entre 4 y 200 caracteres.");
    }

    const email = document.getElementById("email");
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(email.value)) {
        mostrarError(email, "El formato del correo electrónico no es válido.");
    }

    const celular = document.getElementById("celular");
    const celularRegex = /^\+569\d{8}$/;
    if (celular.value.trim() !== "" && !celularRegex.test(celular.value)) {
        mostrarError(celular, "El formato del celular debe ser +569xxxxxxxx.");
    }

    const cantidad = document.getElementById("cantidad");
    if (parseInt(cantidad.value, 10) <= 0 || isNaN(parseInt(cantidad.value, 10))) {
        mostrarError(cantidad, "La cantidad debe ser un número mayor a 0.");
    }

    const fotos = document.querySelector('input[type="file"][name="foto[]"]');
    if (fotos.files.length === 0) {
        mostrarError(fotos.parentElement, "Debe subir al menos una foto.");
    } else if (fotos.files.length > 5) {
        mostrarError(fotos.parentElement, "No puede subir más de 5 fotos.");
    }

    if (!esValido) {
        event.preventDefault();
        alert("Por favor, corrija los errores en el formulario.");
    }
}