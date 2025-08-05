package com.eunice.miappproductos;

public class Producto {
    public int id;
    public String codigo;
    public String nombre;
    public String categoria;
    public int cantidad;
    public String precio;
    public String proveedor;
    public String descripcion;
    public String fecha;

    public Producto(int id, String codigo, String nombre, String categoria, int cantidad,
                    String precio, String proveedor, String descripcion, String fecha) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.precio = precio;
        this.proveedor = proveedor;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ") - " + categoria + " - $" + precio;
    }
}
