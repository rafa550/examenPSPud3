package com.example.examenpspud3.ex2425.ej3.modelo;

import java.io.Serializable;

public class Pokemon implements Serializable {
    int numeroPokedex;
    String nombre;
    TipoElemental elemento;
    Ataque atq;

    public Pokemon(int numeroPokedex, String nombre, TipoElemental tipoEl, Ataque atq) {
        this.numeroPokedex = numeroPokedex;
        this.nombre = nombre;
        this.elemento = tipoEl;
        this.atq = atq;
    }

    public int getNumeroPokedex() { return numeroPokedex; }

    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "Núm pokedex: " + numeroPokedex + " - " + nombre +
                "\n\t" + elemento +
                "\n\t" + atq;
    }
}
