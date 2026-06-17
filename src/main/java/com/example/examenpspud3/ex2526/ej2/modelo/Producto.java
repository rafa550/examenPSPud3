package com.example.examenpspud3.ex2526.ej2.modelo;

import java.io.Serializable;

public class Producto implements Serializable {

    private int idProducto;
    private String nombre;
    private Categoria cat;
    private Proveedor prov;

    public Producto(int idProducto, String nombre,
                    Categoria cat, Proveedor prov) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.cat = cat;
        this.prov = prov;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCat() {
        return cat;
    }

    public Proveedor getProv() {
        return prov;
    }

    @Override
    public String toString() {

        return "\nID Producto: " + idProducto +
                "\nNombre: " + nombre +
                "\n" + cat +
                "\n" + prov;
    }
}