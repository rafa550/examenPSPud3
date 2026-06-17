package com.example.examenpspud3.ex2425.ej2.servidor;


import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTCP {

    public static final int PUERTO = 44444;

    public static void main(String[] args) {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            System.out.println("Servidor iniciado en puerto " + PUERTO);

            while (true) {

                Socket cliente = servidor.accept();

                System.out.println(
                        "Cliente conectado -> IP: "
                                + cliente.getInetAddress().getHostAddress()
                                + " Puerto: "
                                + cliente.getPort());

                new HiloCliente(cliente).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
