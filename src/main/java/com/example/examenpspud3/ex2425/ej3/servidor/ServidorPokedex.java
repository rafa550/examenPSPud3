package com.example.examenpspud3.ex2425.ej3.servidor;

import com.example.examenpspud3.ex2425.ej3.modelo.Ataque;
import com.example.examenpspud3.ex2425.ej3.modelo.Pokemon;
import com.example.examenpspud3.ex2425.ej3.modelo.TipoElemental;

import java.net.ServerSocket;
import java.net.Socket;

public class ServidorPokedex {

    private static int contadorSesiones = 1;

    public static void main(String[] args) {

        final int PUERTO = 5000;

        Pokemon[] pokemons = {

                new Pokemon(1, "Bulbasaur",
                        new TipoElemental("Planta", "Fuego"),
                        new Ataque("Látigo Cepa", 50)
                ),

                new Pokemon(4, "Charmander",
                        new TipoElemental("Fuego", "Agua"),
                        new Ataque("Ascuas", 40)
                ),

                new Pokemon(39, "Jigglypuff",
                        new TipoElemental("Normal", "Veneno"),
                        new Ataque("Bofetón", 20)
                )
        };

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            System.out.println("Servidor Pokedex iniciado.");

            while (true) {

                Socket cliente = servidor.accept();

                int idSesion = contadorSesiones++;

                System.out.println("Nuevo operario conectado. ID " + idSesion);

                HiloCliente hilo =
                        new HiloCliente(cliente, pokemons, idSesion);

                hilo.start();
            }

        } catch (Exception e) {
            System.out.println("Error servidor: " + e.getMessage());
        }
    }
}
