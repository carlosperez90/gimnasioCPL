

document.addEventListener("DOMContentLoaded", function () {
//mostrar mensajes tras formLogin
    const modal = document.getElementById("modalResultado");

    if (modal) {
        new bootstrap.Modal(modal).show();
    }

});