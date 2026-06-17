package com.example.examenpspud3.ex2526.ej1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class ServidorChatUDPFX extends Application {

    private TextField txtMensaje;
    private TextArea areaMensajes;

    private static final String GRUPO = "230.0.0.1";
    private static final int PUERTO = 5000;

    private MulticastSocket socket;
    private InetAddress grupo;

    @Override
    public void start(Stage stage) throws Exception {

        grupo = InetAddress.getByName(GRUPO);
        socket = new MulticastSocket();

        txtMensaje = new TextField();

        areaMensajes = new TextArea();
        areaMensajes.setEditable(false);

        Button btnEnviar = new Button("Enviar");
        Button btnSalir = new Button("Salir");

        btnEnviar.setOnAction(e -> enviarMensaje());

        btnSalir.setOnAction(e -> {
            socket.close();
            stage.close();
        });

        HBox panelInferior = new HBox(10, txtMensaje, btnEnviar, btnSalir);
        panelInferior.setPadding(new Insets(10));

        VBox root = new VBox(
                areaMensajes,
                panelInferior);

        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Servidor UDP Multicast");
        stage.setScene(scene);
        stage.show();
    }

    private void enviarMensaje() {

        try {

            String mensaje = txtMensaje.getText().trim();

            if (mensaje.isEmpty()) {
                return;
            }

            byte[] datos = mensaje.getBytes();

            DatagramPacket paquete = new DatagramPacket(
                    datos,
                    datos.length,
                    grupo,
                    PUERTO
            );

            socket.send(paquete);

            areaMensajes.appendText("Servidor: " + mensaje + "\n");

            txtMensaje.clear();

        } catch (Exception e) {
            areaMensajes.appendText("Error: " + e.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}