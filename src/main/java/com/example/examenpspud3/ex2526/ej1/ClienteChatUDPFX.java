package com.example.examenpspud3.ex2526.ej1;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class ClienteChatUDPFX extends Application {

    private TextArea areaMensajes;

    private static final String GRUPO = "230.0.0.1";
    private static final int PUERTO = 5000;

    private MulticastSocket socket;
    private InetAddress grupo;

    private String nombre;

    @Override
    public void start(Stage stage) throws Exception {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Nombre");
        dialog.setHeaderText("Introduce tu nombre");
        dialog.setContentText("Nombre:");

        nombre = dialog.showAndWait().orElse("");

        if (nombre.isBlank()) {
            Platform.exit();
            return;
        }

        areaMensajes = new TextArea();
        areaMensajes.setEditable(false);

        Button btnSalir = new Button("Salir");

        btnSalir.setOnAction(e -> {
            try {
                socket.leaveGroup(grupo);
                socket.close();
            } catch (Exception ex) {
            }

            Platform.exit();
        });

        VBox root = new VBox(10,
                new Label("Usuario: " + nombre),
                areaMensajes,
                btnSalir);

        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Cliente UDP - " + nombre);
        stage.setScene(scene);
        stage.show();

        conectarMulticast();

        new Thread(new Receptor()).start();
    }

    private void conectarMulticast() throws Exception {

        grupo = InetAddress.getByName(GRUPO);

        socket = new MulticastSocket(PUERTO);

        socket.joinGroup(grupo);
    }

    class Receptor implements Runnable {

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
                            paquete.getLength());

                    Platform.runLater(() ->
                            areaMensajes.appendText(mensaje + "\n"));
                }

            } catch (Exception e) {

                Platform.runLater(() ->
                        areaMensajes.appendText("Conexión finalizada\n"));
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}