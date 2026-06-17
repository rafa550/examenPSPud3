package com.example.examenpspud3.ex2526.ej2.servidor;

import com.example.examenpspud3.ex2526.ej2.modelo.Categoria;
import com.example.examenpspud3.ex2526.ej2.modelo.Producto;
import com.example.examenpspud3.ex2526.ej2.modelo.Proveedor;

import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HiloCliente extends Thread {

    private Socket socket;
    private Producto[] productos;
    private int idSesion;

    private static final String CLAVE = "LOGISTICA2026";

    public HiloCliente(Socket socket,
                       Producto[] productos,
                       int idSesion) {

        this.socket = socket;
        this.productos = productos;
        this.idSesion = idSesion;
    }

    @Override
    public void run() {

        try {

            DataInputStream dis =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream dos =
                    new DataOutputStream(socket.getOutputStream());

            String claveRecibida = dis.readUTF();

            if (!CLAVE.equals(claveRecibida)) {

                dos.writeBoolean(false);
                System.out.println("Acceso denegado.");
                socket.close();
                return;
            }

            dos.writeBoolean(true);

            ObjectOutputStream oos =
                    new ObjectOutputStream(socket.getOutputStream());

            ObjectInputStream ois =
                    new ObjectInputStream(socket.getInputStream());

            dos.writeInt(idSesion);

            while (true) {

                Object obj = ois.readObject();

                if (!(obj instanceof String))
                    continue;

                String dato = (String) obj;

                if (dato.equals("*")) {

                    System.out.println(
                            "Operario " + idSesion +
                                    " desconectado.");

                    break;
                }

                int idBuscado = Integer.parseInt(dato);

                Producto encontrado = buscarProducto(idBuscado);

                oos.writeObject(encontrado);
                oos.flush();

                registrarConsulta(idBuscado,
                        !encontrado.getNombre()
                                .equals("No encontrado"));
            }

            socket.close();

        } catch (Exception e) {
            System.out.println(
                    "Error cliente " + idSesion +
                            ": " + e.getMessage());
        }
    }

    private Producto buscarProducto(int id) {

        for (Producto p : productos) {

            if (p.getIdProducto() == id)
                return p;
        }

        return new Producto(
                id,
                "No encontrado",
                new Categoria("N/A", "N/A"),
                new Proveedor("N/A", 0)
        );
    }

    private synchronized void registrarConsulta(
            int producto,
            boolean exito) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(
                                     "historial_consultas.txt",
                                     true))) {

            String fecha =
                    LocalDateTime.now()
                            .format(
                                    DateTimeFormatter.ofPattern(
                                            "dd/MM/yyyy HH:mm:ss"));

            bw.write("[" + fecha + "] - Operario "
                    + idSesion
                    + " - Producto "
                    + producto
                    + " - "
                    + (exito ? "Éxito"
                    : "No encontrado"));

            bw.newLine();

        } catch (IOException e) {
            System.out.println(
                    "Error escribiendo historial");
        }
    }
}