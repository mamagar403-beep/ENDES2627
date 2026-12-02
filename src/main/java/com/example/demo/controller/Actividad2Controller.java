package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Actividad2Controller {

    @GetMapping("/inicio")
    public String inicio() {
        return """
               <html>
                   <head><meta charset="UTF-8"><title>Inicio</title></head>
                   <body>
                       <h1>Bienvenido a la aplicación</h1>
                       <p>Esta es la página de inicio de la Actividad 2 desarrollada con Spring Boot.</p>
                   </body>
               </html>
               """;
    }

    @GetMapping("/contacto")
    public String contacto() {
        return """
               <html>
                   <head><meta charset="UTF-8"><title>Contacto</title></head>
                   <body>
                       <h1>Página de contacto</h1>
                       <p>Puedes contactar con nosotros en: contacto@ejemplo.com o en el teléfono 600 123 456.</p>
                   </body>
               </html>
               """;
    }
}
