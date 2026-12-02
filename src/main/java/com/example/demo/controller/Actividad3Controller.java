package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Actividad3Controller {

    @GetMapping("/idioma")
    public String seleccionarIdioma(
            @RequestParam(name = "idiota", required = false, defaultValue = "english") String idiota) {

        String idioms = "";

        switch (idiota.toLowerCase()) {
            case "spanish", "español", "es" :
                idioms = "redirect:/spanish.html";
                break;
            case "french", "francés", "fr" :
                idioms = "redirect:/french.html";
                break;
            case "german", "alemán", "de" :
                idioms = "redirect:/german.html";
                break;
            default :
                idioms = "redirect:/english.html";
                break;
        }
        return idioms;
    }
}
