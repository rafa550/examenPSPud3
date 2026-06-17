package com.example.examenpspud3.ex2425.ej2.servidor;

import java.io.*;
import java.net.Socket;

public class HiloCliente extends Thread {

    private Socket socket;

    public HiloCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            BufferedReader entrada =
                    new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));

            PrintWriter salida =
                    new PrintWriter(socket.getOutputStream(), true);

            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {

                if (mensaje.equals("*")) {
                    break;
                }

                salida.println(mensaje.toUpperCase());
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {

            System.out.println(
                    "Cliente desconectado -> IP: "
                            + socket.getInetAddress().getHostAddress()
                            + " Puerto: "
                            + socket.getPort());

            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
