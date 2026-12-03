package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.bind.annotation.ResponseBody;

@RestController
public class Actividad1Controller {

    @GetMapping("/")
    public String inicio() {
        return "INICIOoo DE SPRING BOOT";
    }

    @GetMapping("/saludo")
    public String saludo() {

        return "¡Hola, Spring Boot!";
    }
}
/**@Controller
public class Actividad1Controller {

    @GetMapping("/saludo")
    @ResponseBody
    public String saludo() {

        return "¡Hola, Spring Boot!";
    }
}**/

