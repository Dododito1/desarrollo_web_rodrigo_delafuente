document.addEventListener('DOMContentLoaded', () => {


    const formularios = document.querySelectorAll('.form-evaluar');


    formularios.forEach(form => {
        form.addEventListener('submit', function(event) {
            
         
            evaluarAviso(event, this);
        });
    });
});

function evaluarAviso(event, form) {
    event.preventDefault();

    const avisoId = form.dataset.avisoId;

    const selectNota = form.querySelector('.select-nota'); 
    const errorSpan = form.querySelector('.error-msg-inline');
    const submitButton = form.querySelector('button');

   
    errorSpan.textContent = "";
    errorSpan.classList.remove("success-msg-inline");
    errorSpan.classList.add("error-msg-inline");

    let nota = parseInt(selectNota.value, 10);
    if (isNaN(nota) || nota < 1 || nota > 7) {
        errorSpan.textContent = "Nota inválida.";
        return;
    }

    selectNota.disabled = true;
    submitButton.disabled = true;

    fetch(`/api/aviso/${avisoId}/evaluar`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({ nota: nota }) 
    })
    .then(response => {
        if (!response.ok) {
            return response.json().then(err => { throw new Error(err.message || 'Error del servidor') });
        }
        return response.json();
    })
    .then(data => {
        if (data.success) {
            const notaSpan = document.getElementById(`nota-span-${avisoId}`);
            if (notaSpan) {
                notaSpan.textContent = data.nuevoPromedio;
            }
       
            errorSpan.textContent = "¡Gracias!";
            errorSpan.classList.remove("error-msg-inline");
            errorSpan.classList.add("success-msg-inline");
        } else {
            errorSpan.textContent = data.message || "Error al guardar.";
            selectNota.disabled = false;
            submitButton.disabled = false;
        }
    })
    .catch(error => {
        console.error('Error en fetch:', error);
        errorSpan.textContent = error.message; 
        selectNota.disabled = false;
        submitButton.disabled = false;
    });
}