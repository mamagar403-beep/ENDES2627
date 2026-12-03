package com.example.demo.model;

import java.util.List;

public class PedidoRequest {
    private Cliente cliente;
    private List<Producto> productos;

    public PedidoRequest() {}
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<Producto> getProductos() { return productos; }
    public void setProductos(List<Producto> productos) { this.productos = productos; }
}
