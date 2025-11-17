document.addEventListener('DOMContentLoaded', () => {


    fetch('/api/stats/avisos-por-dia')
        .then(response => response.json())
        .then(data => {
            const ctx = document.getElementById('chartAvisosPorDia').getContext('2d');
            new Chart(ctx, {
                type: 'line',
                data: {
                    labels: data.labels,
                    datasets: [{
                        label: 'Avisos por Día',
                        data: data.values,
                        borderColor: 'rgb(75, 192, 192)',
                        tension: 0.1
                    }]
                }
            });
        });

    fetch('/api/stats/avisos-por-tipo')
        .then(response => response.json())
        .then(data => {
            const ctx = document.getElementById('chartAvisosPorTipo').getContext('2d');
            new Chart(ctx, {
                type: 'pie',
                data: {
                    labels: data.labels,
                    datasets: [{
                        label: 'Total por Tipo',
                        data: data.values,
                        backgroundColor: [
                            'rgb(255, 99, 132)', 
                            'rgb(54, 162, 235)', 
                        ]
                    }]
                }
            });
        });

    fetch('/api/stats/avisos-por-mes')
        .then(response => response.json())
        .then(data => {
            const ctx = document.getElementById('chartAvisosPorMes').getContext('2d');
            new Chart(ctx, {
                type: 'bar',
                data: {
                    labels: data.labels,
                    datasets: [
                        {
                            label: 'Perros',
                            data: data.perros,
                            backgroundColor: 'rgb(255, 99, 132)',
                        },
                        {
                            label: 'Gatos',
                            data: data.gatos,
                            backgroundColor: 'rgb(54, 162, 235)',
                        }
                    ]
                },
                options: {
                    scales: {
                        y: {
                            beginAtZero: true,
                            ticks: {
                                stepSize: 1 
                            }
                        }
                    }
                }
            });
        });
});