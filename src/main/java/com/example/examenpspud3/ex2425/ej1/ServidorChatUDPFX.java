package com.example.examenpspud3.ex2425.ej1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.net.*;

public class ServidorChatUDPFX extends Application {

    private static final String GRUPO = "230.0.0.1";
    private static final int PUERTO = 5000;

    private TextField txtMensaje;
    private TextArea txtArea;

    private MulticastSocket socket;
    private InetAddress grupo;

    @Override
    public void start(Stage stage) throws Exception {

        grupo = InetAddress.getByName(GRUPO);
        socket = new MulticastSocket();

        txtMensaje = new TextField();
        txtArea = new TextArea();
        txtArea.setEditable(false);

        Button btnEnviar = new Button("Enviar");
        Button btnSalir = new Button("Salir");

        btnEnviar.setOnAction(e -> enviarMensaje());

        btnSalir.setOnAction(e -> {
            socket.close();
            stage.close();
        });

        HBox botones = new HBox(10, btnEnviar, btnSalir);

        VBox root = new VBox(10,
                new Label("Mensaje"),
                txtMensaje,
                txtArea,
                botones);

        root.setPadding(new Insets(10));

        stage.setTitle("Servidor UDP Multicast");
        stage.setScene(new Scene(root, 500, 400));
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

            txtArea.appendText("Enviado: " + mensaje + "\n");

            txtMensaje.clear();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}