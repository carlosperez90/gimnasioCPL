const curso = document.getElementById("curso");
const nivelCurso = document.getElementById("nivelCurso");

curso.addEventListener("change", cargarNiveles);

async function cargarNiveles() {

    nivelCurso.innerHTML = '<option value="">Selecciona el nivel</option>';

    if (curso.value === "") {
        return;
    }

    const response = await fetch(
        `/api/cursos/niveles?nombre=${encodeURIComponent(curso.value)}`//encodeURI codifica el valor para evitar problemas con espacios y caracteres.
    );

    const niveles = await response.json();

    niveles.forEach(nivel => {
        nivelCurso.add(new Option(nivel, nivel));
    });
}

cargarNiveles();




const horario = document.getElementById("horario");

nivelCurso.addEventListener("change", cargarHorarios);

async function cargarHorarios() {

    horario.innerHTML =
        '<option value="">Selecciona un horario</option>';

    if (curso.value === "" || nivelCurso.value === "") {
        return;
    }

    const response = await fetch(
        `/api/detalleCursos/horarios?nombre=${encodeURIComponent(curso.value)}&nivel=${encodeURIComponent(nivelCurso.value)}`
    );

    const horarios = await response.json();

    horarios.forEach(detalle => {

        const option = new Option(
            detalle.dias + " | " + detalle.horas,
            detalle.id
        );

        horario.add(option);
    });
}

curso.addEventListener("change", () => {
    horario.innerHTML =
        '<option value="">Selecciona un horario</option>';
});