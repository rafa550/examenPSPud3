package com.example.examenpspud3.ex2425.ej2.cliente;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.*;
import java.net.Socket;

public class ClienteFX extends Application {

    private TextField txtEntrada;
    private TextField txtSalida;

    private Socket socket;
    private BufferedReader entrada;
    private PrintWriter salida;

    @Override
    public void start(Stage stage) {

        try {

            socket = new Socket("localhost", 44444);

            entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            salida = new PrintWriter(
                    socket.getOutputStream(), true);

        } catch (IOException e) {
            mostrarError("No se puede conectar al servidor");
            return;
        }

        txtEntrada = new TextField();
        txtSalida = new TextField();

        txtSalida.setEditable(false);

        Button btnEnviar = new Button("Enviar");
        Button btnLimpiar = new Button("Limpiar");
        Button btnSalir = new Button("Salir");

        btnEnviar.setOnAction(e -> enviar());

        btnLimpiar.setOnAction(e -> {
            txtEntrada.clear();
            txtSalida.clear();
        });

        btnSalir.setOnAction(e -> salir());

        GridPane root = new GridPane();

        root.setPadding(new Insets(10));
        root.setHgap(10);
        root.setVgap(10);

        root.add(new Label("Cadena:"), 0, 0);
        root.add(txtEntrada, 1, 0);

        root.add(new Label("Mayúsculas:"), 0, 1);
        root.add(txtSalida, 1, 1);

        root.add(btnEnviar, 0, 2);
        root.add(btnLimpiar, 1, 2);
        root.add(btnSalir, 2, 2);

        Scene scene = new Scene(root, 500, 180);

        stage.setScene(scene);
        stage.setTitle("Cliente TCP");
        stage.show();
    }

    private void enviar() {

        try {

            String texto = txtEntrada.getText();

            salida.println(texto);

            String respuesta = entrada.readLine();

            txtSalida.setText(respuesta);

        } catch (IOException e) {
            mostrarError(e.getMessage());
        }
    }

    private void salir() {

        try {

            salida.println("*");

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        System.exit(0);
    }

    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
