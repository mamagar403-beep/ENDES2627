package com.example.demo.controller;

import com.ejemplo.demo.model.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Random;

@Controller
public class Actividad6Controller {

    @GetMapping("/registro")
    public String mostrarFormularioRegistro() {
        return "registro";
    }

    @PostMapping("/registrar")
    @ResponseBody
    public String procesarRegistro(@ModelAttribute Usuario usuario) {
        if (usuario.getApellidos() == null) {
            usuario.setApellidos("");
        }

        boolean generada = false;
        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            int pin = 100000 + new Random().nextInt(900000);
            usuario.setPassword(String.valueOf(pin));
            generada = true;
        }

        StringBuilder respuesta = new StringBuilder();
        respuesta.append("<h2>Confirmación de Registro</h2>");
        respuesta.append("<p><strong>Nombre completo:</strong> ")
                 .append(usuario.getNombre()).append(" ").append(usuario.getApellidos()).append("</p>");
        respuesta.append("<p><strong>Correo electrónico:</strong> ")
                 .append(usuario.getCorreo()).append("</p>");

        if (generada) {
            respuesta.append("<p><strong>Contraseña generada automáticamente:</strong> ")
                     .append(usuario.getPassword()).append("</p>");
        }

        return respuesta.toString();
    }
}
