package com.example.examenpspud3.ex2425.ej1;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.*;

public class ClienteChatUDPFX extends Application {

    private static final String GRUPO = "230.0.0.1";
    private static final int PUERTO = 5000;

    private TextArea txtArea;

    private MulticastSocket socket;
    private InetAddress grupo;

    private String nombre;

    @Override
    public void start(Stage stage) throws Exception {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Nombre");
        dialog.setHeaderText("Introduce tu nombre");

        nombre = dialog.showAndWait().orElse("");

        if (nombre.isBlank()) {
            Platform.exit();
            return;
        }

        txtArea = new TextArea();
        txtArea.setEditable(false);

        Button btnSalir = new Button("Salir");

        btnSalir.setOnAction(e -> cerrar());

        VBox root = new VBox(10,
                new Label("Usuario: " + nombre),
                txtArea,
                btnSalir);

        root.setPadding(new Insets(10));

        stage.setTitle("Cliente UDP - " + nombre);
        stage.setScene(new Scene(root, 500, 400));
        stage.show();

        conectar();

        Thread hilo = new Thread(new Receptor());
        hilo.setDaemon(true);
        hilo.start();
    }

    private void conectar() throws Exception {

        grupo = InetAddress.getByName(GRUPO);

        socket = new MulticastSocket(PUERTO);

        socket.joinGroup(grupo);
    }

    private void cerrar() {

        try {
            socket.leaveGroup(grupo);
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        Platform.exit();
    }

    private class Receptor implements Runnable {

        @Override
        public void run() {

            try {

                while (true) {

                    byte[] buffer = new byte[1024];

                    DatagramPacket paquete =
                            new DatagramPacket(buffer, buffer.length);

                    socket.receive(paquete);

                    String mensaje = new String(
                            paquete.getData(),
                            0,
                            paquete.getLength()
                    );

                    Platform.runLater(() ->
                            txtArea.appendText(mensaje + "\n"));
                }

            } catch (Exception ignored) {
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
