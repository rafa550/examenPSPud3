package com.example.examenpspud3.ex2425.ej3.modelo;

import java.io.Serializable;

public class TipoElemental implements Serializable {
    String elemento;
    String debilidad;

    @Override
    public String toString() {
        return "Elemento: " + elemento +
                "\n\tDebilidad: " + debilidad;
    }

    public TipoElemental(String elemento, String debilidad) {
        this.elemento = elemento;
        this.debilidad = debilidad;
    }

    public String getElemento() { return elemento; }

    public String getDebilidad() { return debilidad; }


}
