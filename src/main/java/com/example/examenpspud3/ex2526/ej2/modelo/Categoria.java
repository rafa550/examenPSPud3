package com.example.examenpspud3.ex2526.ej2.modelo;

import java.io.Serializable;

public class Categoria implements Serializable {

    private String nombreCategoria;
    private String condicionesAlmacenaje;

    public Categoria(String nombreCategoria, String condicionesAlmacenaje) {
        this.nombreCategoria = nombreCategoria;
        this.condicionesAlmacenaje = condicionesAlmacenaje;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public String getCondicionesAlmacenaje() {
        return condicionesAlmacenaje;
    }

    @Override
    public String toString() {
        return "Categoría: " + nombreCategoria +
                "\nCondiciones: " + condicionesAlmacenaje;
    }
}