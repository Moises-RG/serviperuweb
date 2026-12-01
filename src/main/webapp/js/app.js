
document.addEventListener('DOMContentLoaded', () => {
    const btnConfirmar = document.getElementById('btnConfirmarModal');
    const formRegistro = document.getElementById('formRegistro');

    if (btnConfirmar && formRegistro) {
        btnConfirmar.addEventListener('click', () => {
            const remitente = document.getElementById('remitente')?.value;
            const tipoServicio = document.getElementById('tipoServicio')?.value;

            alert(`¡Solicitud procesada con éxito!\nCliente: ${remitente}\nServicio: ${tipoServicio}`);
            formRegistro.reset();
        });
    }

    const navLinks = document.querySelectorAll('.nav-link');
    const navbarCollapse = document.getElementById('navbarNav');

    navLinks.forEach(link => {
        link.addEventListener('click', () => {
            if (navbarCollapse && navbarCollapse.classList.contains('show')) {
                const bsCollapse = bootstrap.Collapse.getInstance(navbarCollapse) || new bootstrap.Collapse(navbarCollapse);
                bsCollapse.hide();
            }
        });
    });
});

const formFooter = document.getElementById('formContactoFooter');
if (formFooter) {
    formFooter.addEventListener('submit', (e) => {
        e.preventDefault();
        const nombre = document.getElementById('contactoNombre').value;
        alert(`¡Gracias por contactarnos, ${nombre}! Hemos recibido tu mensaje.`);
        formFooter.reset();
    });
}
document.addEventListener('DOMContentLoaded', () => {

    const btnAbrirModal = document.getElementById('btnAbrirModal');
    const modalElement = document.getElementById('confirmacionModal');
    const btnConfirmarModal = document.getElementById('btnConfirmarModal');
    const formRegistro = document.getElementById('formRegistro');

    if (btnAbrirModal && modalElement) {
        const modalInstance = new bootstrap.Modal(modalElement);

        btnAbrirModal.addEventListener('click', () => {
            const fecha = document.getElementById('fecha');
            const remitente = document.getElementById('remitente');
            const distrito = document.getElementById('distrito');
            const tipoServicio = document.getElementById('tipoServicio');
            const asunto = document.getElementById('asunto');

            // Validación de campo por campo
            if (!fecha || fecha.value.trim() === '') {
                alert('Por favor, seleccione una fecha requerida para la atención.');
                fecha.focus();
                return;
            }

            if (!remitente || remitente.value.trim() === '') {
                alert('Por favor, ingrese el nombre del solicitante.');
                remitente.focus();
                return;
            }

            if (!distrito || distrito.value === '') {
                alert('Por favor, seleccione un distrito de atención.');
                distrito.focus();
                return;
            }

            if (!tipoServicio || tipoServicio.value === '') {
                alert('Por favor, seleccione la especialidad técnica requerida.');
                tipoServicio.focus();
                return;
            }

            if (!asunto || asunto.value.trim() === '') {
                alert('Por favor, describa brevemente la avería o trabajo a realizar.');
                asunto.focus();
                return;
            }
            modalInstance.show();
        });
        if (btnConfirmarModal && formRegistro) {
            btnConfirmarModal.addEventListener('click', () => {
                const remitente = document.getElementById('remitente').value;
                const tipoServicio = document.getElementById('tipoServicio').value;
                const distrito = document.getElementById('distrito').value;

                alert(`¡Solicitud procesada con éxito!\n\nCliente: ${remitente}\nServicio: ${tipoServicio}\nDistrito: ${distrito}\n\nUn especialista se pondrá en contacto a la brevedad.`);
                formRegistro.reset();
            });
        }
    }

    const formFooter = document.getElementById('formContactoFooter');
    if (formFooter) {
        formFooter.addEventListener('submit', (e) => {
            e.preventDefault();
            const nombre = document.getElementById('contactoNombre');
            const correo = document.getElementById('contactoCorreo');
            const mensaje = document.getElementById('contactoMensaje');

            if (!nombre.value.trim() || !correo.value.trim() || !mensaje.value.trim()) {
                alert('PROCESO VALIDADO.');
                return;
            }

            alert(`¡Gracias por contactarnos, ${nombre.value.trim()}! Hemos recibido tu mensaje.`);
            formFooter.reset();
        });
    }
    const navLinks = document.querySelectorAll('.nav-link');
    const navbarCollapse = document.getElementById('navbarNav');

    navLinks.forEach(link => {
        link.addEventListener('click', () => {
            if (navbarCollapse && navbarCollapse.classList.contains('show')) {
                const bsCollapse = bootstrap.Collapse.getInstance(navbarCollapse) || new bootstrap.Collapse(navbarCollapse);
                bsCollapse.hide();
            }
        });
    });
});