package com.ejemplo.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Actividad1Controller {

    @GetMapping("/saludo")
    public String saludo() {

        return "¡Hola, Spring Boot!";
    }
}
