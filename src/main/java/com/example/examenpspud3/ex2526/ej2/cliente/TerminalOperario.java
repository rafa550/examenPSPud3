package com.example.examenpspud3.ex2526.ej2.cliente;


import com.example.examenpspud3.ex2526.ej2.modelo.Producto;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class TerminalOperario {

    public static void main(String[] args) {

        final String HOST = "localhost";
        final int PUERTO = 5000;

        try (
                Socket socket =
                        new Socket(HOST, PUERTO);
                Scanner teclado =
                        new Scanner(System.in)
        ) {

            DataInputStream dis =
                    new DataInputStream(
                            socket.getInputStream());

            DataOutputStream dos =
                    new DataOutputStream(
                            socket.getOutputStream());

            System.out.print(
                    "Clave de acceso: ");

            String clave = teclado.nextLine();

            dos.writeUTF(clave);

            boolean acceso =
                    dis.readBoolean();

            if (!acceso) {

                System.out.println(
                        "Clave incorrecta.");
                return;
            }

            ObjectOutputStream oos =
                    new ObjectOutputStream(
                            socket.getOutputStream());

            ObjectInputStream ois =
                    new ObjectInputStream(
                            socket.getInputStream());

            int idSesion = dis.readInt();

            System.out.println(
                    "\nSesión asignada: "
                            + idSesion);

            while (true) {

                System.out.print(
                        "\nID producto (* salir): ");

                String entrada =
                        teclado.nextLine();

                oos.writeObject(entrada);
                oos.flush();

                if (entrada.equals("*"))
                    break;

                Producto producto =
                        (Producto) ois.readObject();

                System.out.println(
                        "\n=== RESULTADO ===");

                System.out.println(producto);
            }

            System.out.println(
                    "Sesión finalizada.");

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                            + e.getMessage());
        }
    }
}
