// Datos de ejemplo
const datosListado = [
    {
        id: 1,
        fechaPublicacion: "2025-09-04",
        fechaEntrega: "2025-09-10",
        comuna: "Providencia",
        sector: "Cerca del metro Los Leones",
        cantidad: 2,
        tipo: "Perro",
        edad: "3 meses",
        nombreContacto: "Ana González",
        contacto: "agonzalez@email.com",
        fotos: ["perro1.jpg", "perros2.jpg"]
    },
    {
        id: 2,
        fechaPublicacion: "2025-09-03",
        fechaEntrega: "2025-09-08",
        comuna: "Santiago",
        sector: "Barrio Lastarria",
        cantidad: 1,
        tipo: "Gato",
        edad: "2 años",
        nombreContacto: "Carlos Soto",
        contacto: "+56987654321",
        fotos: ["gato1.jpg", "gato2.jpg", "gato3.jpg"]
    },
    {
        id: 3,
        fechaPublicacion: "2025-09-03",
        fechaEntrega: "2025-09-05",
        comuna: "La Florida",
        sector: "Paradero 14",
        cantidad: 4,
        tipo: "Perro",
        edad: "2 meses",
        nombreContacto: "María Fernández",
        contacto: "mfernandez@email.com",
        fotos: ["perros2.jpg"]
    },
    {
        id: 4,
        fechaPublicacion: "2025-09-02",
        fechaEntrega: "2025-09-04",
        comuna: "Ñuñoa",
        sector: "Plaza Ñuñoa",
        cantidad: 1,
        tipo: "Gato",
        edad: "5 meses",
        nombreContacto: "Juan Rodriguez",
        contacto: "j.rodriguez@email.com",
        fotos: ["gato2.jpg", "gato3.jpg"]
    },
    {
        id: 5,
        fechaPublicacion: "2025-09-01",
        fechaEntrega: "2025-09-03",
        comuna: "Recoleta",
        sector: "Patronato",
        cantidad: 1,
        tipo: "Gato",
        edad: "1 año",
        nombreContacto: "Sofía Pérez",
        contacto: "+56912345678",
        fotos: ["gato3.jpg"]
    }
];

document.addEventListener("DOMContentLoaded", function() {
    popularTablaListado();

    // Lógica del modal de fotos
    const modal = document.getElementById("foto-modal");
    const cerrarModalBtn = document.getElementById("cerrar-modal");

    cerrarModalBtn.onclick = () => {
        modal.style.display = "none";
    };

    window.onclick = (event) => {
        if (event.target == modal) {
            modal.style.display = "none";
        }
    };
});

// Función para llenar tabla de listado
function popularTablaListado() {
    const tablaBody = document.getElementById("tabla-listado").getElementsByTagName("tbody")[0];
    tablaBody.innerHTML = ""; // Limpiar tabla por si acaso

    datosListado.forEach(aviso => {
        const fila = tablaBody.insertRow();
        fila.style.cursor = "pointer";
        
        fila.insertCell().textContent = aviso.fechaPublicacion;
        fila.insertCell().textContent = aviso.fechaEntrega;
        fila.insertCell().textContent = aviso.comuna;
        fila.insertCell().textContent = `${aviso.cantidad} ${aviso.tipo}(s), ${aviso.edad}`;
        fila.insertCell().textContent = `${aviso.nombreContacto} (${aviso.contacto})`;
        fila.insertCell().textContent = aviso.fotos.length;

        fila.addEventListener('click', () => mostrarDetalleAviso(aviso.id));
    });
}

// Función para mostrar vista de detalle
function mostrarDetalleAviso(id) {
    const aviso = datosListado.find(a => a.id === id);
    if (!aviso) return;

    const detalleContainer = document.getElementById("detalle-aviso-seccion");
    detalleContainer.innerHTML = `
        <h3>Detalle de Adopción</h3>
        <div class="detalle-info">
            <p><strong>Fecha Publicación:</strong> ${aviso.fechaPublicacion}</p>
            <p><strong>Fecha Entrega:</strong> ${aviso.fechaEntrega}</p>
            <p><strong>Comuna:</strong> ${aviso.comuna}</p>
            <p><strong>Sector:</strong> ${aviso.sector}</p>
            <p><strong>Mascota(s):</strong> ${aviso.cantidad} ${aviso.tipo}(s) de ${aviso.edad}</p>
            <p><strong>Publicado por:</strong> ${aviso.nombreContacto}</p>
            <p><strong>Contacto:</strong> ${aviso.contacto}</p>
        </div>
        <h4>Fotos (${aviso.fotos.length})</h4>
        <div class="detalle-fotos">
            ${aviso.fotos.map(fotoUrl => `
                <img src="${fotoUrl}" alt="Foto de ${aviso.tipo}" class="foto-pequena">
            `).join('')}
        </div>
        <div class="detalle-navegacion">
            <button id="btn-volver-listado">Volver al listado</button>
            <button id="btn-volver-portada">Volver a la portada</button>
        </div>
    `;
    
    // Asignamos eventos a los elementos recién creados
    document.querySelectorAll('.foto-pequena').forEach(img => {
        img.addEventListener('click', () => abrirModalFoto(img.src));
    });
    
    document.getElementById('btn-volver-listado').onclick = () => mostrarSeccion('ver-listado-seccion');
    document.getElementById('btn-volver-portada').onclick = () => mostrarSeccion('portada-seccion');

    // Mostramos la sección de detalle
    mostrarSeccion('detalle-aviso-seccion');
}

// Función para abrir foto
function abrirModalFoto(src) {
    const modal = document.getElementById("foto-modal");
    const imgModal = document.getElementById("img-modal");
    imgModal.src = src;
    modal.style.display = "block";
}