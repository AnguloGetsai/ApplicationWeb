package com.ejercicio.getsai.controllers;


import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

 
import java.util.Map;

@RestController
public class HelloController {
    @PostMapping(
            path = "/saludo",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Map<String, String> saludar(@RequestBody Map<String, String> datos) {
        String nombre = datos.get("nombre");
        String apellido = datos.get("apellido");
        String email = datos.get("email");
        String telefono = datos.get("telefono");
        String direccion = datos.get("direccion");
        String sexo = datos.get("sexo");
        String contra = datos.get("contra");
        String mensaje =
                "Hola " + nombre + " " + apellido + " \n" +
                        "Email " + email + " \n" +
                        "Telefono " + telefono + " \n" +
                        "Direccion " + direccion + " \n" +
                        "Sexo " + sexo + "\n" +
                        "Contra " + contra;
        return Map.of("mensaje", mensaje);
    }
}
