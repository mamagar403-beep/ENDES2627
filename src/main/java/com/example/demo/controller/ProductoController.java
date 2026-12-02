package com.example.demo.controller;

import com.example.demo.model.Producto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductoController {

    @GetMapping("/producto")
    public String verProducto(Model model) {
        Producto producto = new Producto("Camiseta", 19.99);
        model.addAttribute("producto", producto);
        return "detalleProducto"; // Retorna una vista llamada "detalleProducto.html"
    }
}