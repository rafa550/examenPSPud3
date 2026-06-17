package com.example.examenpspud3.ex2526.ej2.modelo;

import java.io.Serializable;

public class Proveedor implements Serializable {

    private String nombreEmpresa;
    private int diasEntrega;

    public Proveedor(String nombreEmpresa, int diasEntrega) {
        this.nombreEmpresa = nombreEmpresa;
        this.diasEntrega = diasEntrega;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public int getDiasEntrega() {
        return diasEntrega;
    }

    @Override
    public String toString() {
        return "Proveedor: " + nombreEmpresa +
                "\nDías entrega: " + diasEntrega;
    }
}