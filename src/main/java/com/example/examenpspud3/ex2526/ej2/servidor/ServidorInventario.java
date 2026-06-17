package com.example.examenpspud3.ex2526.ej2.servidor;

import com.example.examenpspud3.ex2526.ej2.modelo.Categoria;
import com.example.examenpspud3.ex2526.ej2.modelo.Producto;
import com.example.examenpspud3.ex2526.ej2.modelo.Proveedor;

import java.net.ServerSocket;
import java.net.Socket;

public class ServidorInventario {

    private static int contadorSesiones = 1;

    public static void main(String[] args) {

        final int PUERTO = 5000;

        Producto[] productos = {

                new Producto(
                        1001,
                        "Portátil Lenovo",
                        new Categoria(
                                "Electrónica",
                                "Mantener en seco"),
                        new Proveedor(
                                "Lenovo España",
                                7)
                ),

                new Producto(
                        2002,
                        "Yogur Natural",
                        new Categoria(
                                "Perecederos",
                                "Refrigerar < 5°C"),
                        new Proveedor(
                                "Danone",
                                2)
                ),

                new Producto(
                        3003,
                        "Camiseta Básica",
                        new Categoria(
                                "Textil",
                                "Sin condiciones especiales"),
                        new Proveedor(
                                "Textiles Europa",
                                5)
                )
        };

        try (ServerSocket servidor =
                     new ServerSocket(PUERTO)) {

            System.out.println(
                    "Servidor Inventario iniciado.");

            while (true) {

                Socket cliente =
                        servidor.accept();

                int idSesion = contadorSesiones++;

                System.out.println(
                        "Nuevo operario conectado. ID "
                                + idSesion);

                HiloCliente hilo =
                        new HiloCliente(
                                cliente,
                                productos,
                                idSesion);

                hilo.start();
            }

        } catch (Exception e) {

            System.out.println(
                    "Error servidor: "
                            + e.getMessage());
        }
    }
}
