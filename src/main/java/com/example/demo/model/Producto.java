package com.example.demo.model;

public class Producto {
    private String nombre;
    private double precio;

    public Producto() {}

    // Constructor
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return 2;
    }

    public double getPrecioUnitario() {
        return this.precio;
    }
}