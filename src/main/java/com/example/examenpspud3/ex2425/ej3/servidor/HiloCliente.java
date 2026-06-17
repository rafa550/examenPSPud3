package com.example.examenpspud3.ex2425.ej3.servidor;

import com.example.examenpspud3.ex2425.ej3.modelo.Ataque;
import com.example.examenpspud3.ex2425.ej3.modelo.Pokemon;
import com.example.examenpspud3.ex2425.ej3.modelo.TipoElemental;

import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HiloCliente extends Thread {

    private Socket socket;
    private Pokemon[] pokemons;
    private int idSesion;

    private static final String CLAVE = "LOGISTICA2026";

    public HiloCliente(Socket socket,
                       Pokemon[] pokemons,
                       int idSesion) {

        this.socket = socket;
        this.pokemons = pokemons;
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

                if (!(obj instanceof String)) continue;

                String dato = (String) obj;

                if (dato.equals("*")) {

                    System.out.println("Operario " + idSesion + " desconectado.");

                    break;
                }

                int idBuscado = Integer.parseInt(dato);

                Pokemon encontrado = buscarPokemon(idBuscado);

                oos.writeObject(encontrado);
                oos.flush();

                registrarConsulta(idBuscado, !encontrado.getNombre()
                                .equals("No encontrado"));
            }

            socket.close();

        } catch (Exception e) {
            System.out.println(
                    "Error cliente " + idSesion +
                            ": " + e.getMessage());
        }
    }

    private Pokemon buscarPokemon(int id) {

        for (Pokemon p : pokemons) {

            if (p.getNumeroPokedex() == id)
                return p;
        }

        return new Pokemon(
                id,
                "No encontrado",
                new TipoElemental("N/A", "N/A"),
                new Ataque("N/A", 0)
        );
    }

    private synchronized void registrarConsulta(
            int pokemon,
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
                    + " - Pokemon "
                    + pokemon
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