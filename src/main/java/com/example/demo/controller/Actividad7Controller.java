package com.example.demo.controller;

import com.ejemplo.demo.model.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
public class Actividad7Controller {

    private final List<Usuario> usuariosMemoria = new ArrayList<>();

    public Actividad7Controller() {
        usuariosMemoria.add(new Usuario("admin", "Sistema", "admin@ejemplo.com", "1234"));
        usuariosMemoria.add(new Usuario("ana", "García", "ana@ejemplo.com", "abcd"));
        usuariosMemoria.add(new Usuario("carlos", "López", "carlos@ejemplo.com", "pass2026"));
    }

    @GetMapping("/login")
    public String mostrarFormularioLogin() {
        return "login";
    }

    @PostMapping("/login")
    @ResponseBody
    public String procesarLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password) {

        for (Usuario u : usuariosMemoria) {
            if (u.getNombre().equalsIgnoreCase(username)) {
                if (u.getPassword().equals(password)) {
                    return "<h3>Usuario logado correctamente. ¡Bienvenido, " + u.getNombre() + "!</h3>";
                } else {
                    return "<h3>Error: Contraseña incorrecta para el usuario '" + username + "'.</h3>";
                }
            }
        }

        return "<h3>Error: El usuario '" + username + "' no existe en el sistema.</h3>";
    }
}
