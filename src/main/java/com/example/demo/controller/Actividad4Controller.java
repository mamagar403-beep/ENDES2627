package com.ejemplo.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Actividad4Controller {

    @GetMapping("/tabla")
    public String generarTabla(
            @RequestParam(name = "filas", required = false) String filasStr,
            @RequestParam(name = "columnas", required = false) String columnasStr) {

        int filas = validarRango(filasStr);
        int columnas = validarRango(columnasStr);

        StringBuilder html = new StringBuilder();
        html.append("<html><head><meta charset='UTF-8'><title>Tabla Dinámica</title></head><body>");
        html.append("<h2>Tabla generada de ").append(filas).append(" x ").append(columnas).append("</h2>");
        html.append("<table border='1' style='border-collapse: collapse; text-align: center;'>");

        // Encabezado
        html.append("<thead><tr>");
        for (int c = 1; c <= columnas; c++) {
            html.append("<th style='padding: 8px; background-color: #e9ecef;'>Columna ").append(c).append("</th>");
        }
        html.append("</tr></thead>");

        // Cuerpo
        html.append("<tbody>");
        for (int f = 1; f <= filas; f++) {
            html.append("<tr>");
            for (int c = 1; c <= columnas; c++) {
                html.append("<td style='padding: 8px;'>Fila ").append(f).append(", Columna ").append(c).append("</td>");
            }
            html.append("</tr>");
        }
        html.append("</tbody></table></body></html>");

        return html.toString();
    }

    private int validarRango(String valorStr) {
        int valor = 1; // Por defecto si falta o no es número
        if (valorStr != null && !valorStr.isBlank()) {
            try {
                valor = Integer.parseInt(valorStr.trim());
            } catch (NumberFormatException e) {
                valor = 1;
            }
        }
        if (valor < 1) return 1;
        if (valor > 20) return 20;
        return valor;
    }
}
