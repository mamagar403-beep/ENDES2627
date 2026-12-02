package com.example.demo.controller;

import com.example.demo.model.PedidoRequest;
import com.example.demo.model.PedidoResponse;

import com.example.demo.model.Producto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Actividad5Controller {

    @PostMapping("/pedido")
    public PedidoResponse procesarPedido(@RequestBody PedidoRequest pedido) {
        int totalProductos = 0;
        double precioTotal = 0.0;

        if (pedido.getProductos() != null) {
            for (Producto p : pedido.getProductos()) {
                totalProductos += p.getCantidad();
                precioTotal += p.getCantidad() * p.getPrecioUnitario();
            }
        }

        String nombreCliente = (pedido.getCliente() != null) ? pedido.getCliente().getNombre() : "Desconocido";

        return new PedidoResponse(
                nombreCliente,
                totalProductos,
                precioTotal,
                "Pedido recibido correctamente"
        );
    }
}
