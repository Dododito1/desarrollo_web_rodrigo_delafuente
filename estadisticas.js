document.addEventListener("DOMContentLoaded", function() {
    // Solo ejecutar el código de los gráficos si estamos en la sección de estadísticas
    const observer = new MutationObserver((mutations) => {
        mutations.forEach((mutation) => {
            if (mutation.attributeName === 'style' && document.getElementById('estadisticas-seccion').style.display === 'block') {
                // Una vez que la sección es visible, creamos los gráficos (si no existen ya)
                if (!window.graficosCreados) {
                    crearGraficos();
                    window.graficosCreados = true; // Evita que se creen múltiples veces
                }
            }
        });
    });

    observer.observe(document.getElementById('estadisticas-seccion'), { attributes: true });

    // Enlace para volver a la portada desde estadísticas
    const volverLink = document.getElementById('volver-portada-link');
    if(volverLink) {
        volverLink.addEventListener('click', function(e) {
            e.preventDefault();
            document.getElementById('estadisticas-seccion').style.display = 'none';
            document.getElementById('portada-seccion').style.display = 'block';
        });
    }

});

function crearGraficos() {
    // Gráfico 1: Líneas (Avisos por día)
    const ctxAvisosDia = document.getElementById('avisosPorDiaChart').getContext('2d');
    new Chart(ctxAvisosDia, {
        type: 'line',
        data: {
            labels: ['Lunes', 'Martes', 'Miércoles', 'Jueves', 'Viernes', 'Sábado', 'Domingo'],
            datasets: [{
                label: 'Avisos de Adopción',
                data: [12, 19, 3, 5, 2, 3, 15], // Datos inventados
                borderColor: 'rgba(75, 192, 192, 1)',
                backgroundColor: 'rgba(75, 192, 192, 0.2)',
                fill: true,
                tension: 0.1
            }]
        },
        options: { scales: { y: { beginAtZero: true } } }
    });

    // Gráfico 2: Torta (Total por tipo de mascota)
    const ctxTotalTipo = document.getElementById('totalPorTipoChart').getContext('2d');
    new Chart(ctxTotalTipo, {
        type: 'pie',
        data: {
            labels: ['Perros', 'Gatos'],
            datasets: [{
                label: 'Total de Avisos',
                data: [45, 62], // Datos inventados
                backgroundColor: [
                    'rgba(54, 162, 235, 0.7)',
                    'rgba(255, 99, 132, 0.7)'
                ],
                borderColor: [
                    'rgba(54, 162, 235, 1)',
                    'rgba(255, 99, 132, 1)'
                ],
                borderWidth: 1
            }]
        }
    });

    // Gráfico 3: Barras (Avisos mensuales Perros vs. Gatos)
    const ctxAvisosMes = document.getElementById('avisosMensualesChart').getContext('2d');
    new Chart(ctxAvisosMes, {
        type: 'bar',
        data: {
            labels: ['Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio'],
            datasets: [
                {
                    label: 'Gatos',
                    data: [12, 19, 3, 5, 2, 3], // Datos inventados para gatos
                    backgroundColor: 'rgba(255, 99, 132, 0.5)'
                },
                {
                    label: 'Perros',
                    data: [8, 15, 5, 8, 4, 7], // Datos inventados para perros
                    backgroundColor: 'rgba(54, 162, 235, 0.5)'
                }
            ]
        },
        options: { scales: { y: { beginAtZero: true } } }
    });
}