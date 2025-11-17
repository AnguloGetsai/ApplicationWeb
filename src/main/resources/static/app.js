const form = document.getElementById("formulario");
form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const datos = {
        nombre: document.getElementById("nombre").value,
        apellido: document.getElementById("apellido").value,
        telefono: document.getElementById("telefono").value,
        sexo: document.getElementById("sexo").value,
        direccion: document.getElementById("direccion").value,
        email: document.getElementById("email").value,
        contra: document.getElementById("contra").value

    }

    const respuesta = await fetch("/saludo", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(datos)
    });

    const json = await respuesta.json();
    document.getElementById("Respuesta").textContent = json.mensaje
});