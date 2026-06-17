package com.example.examenpspud3.ex2425.ej3.modelo;

import java.io.Serializable;

public class Ataque implements Serializable {
    String ataque;
    int damage;

    public Ataque(String ataque, int damage) {
        this.ataque = ataque;
        this.damage = damage;
    }

    public String getAtaque() { return ataque; }

    public int getDamage() { return damage; }

    @Override
    public String toString() {
        return "Ataque: " + ataque + " - Daño: " + damage;
    }
}
