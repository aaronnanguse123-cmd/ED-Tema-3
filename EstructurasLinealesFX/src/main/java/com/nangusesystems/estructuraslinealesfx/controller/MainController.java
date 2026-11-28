package com.nangusesystems.estructuraslinealesfx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    private void cambiarVentana(ActionEvent event, String archivoFxml) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/nangusesystems/estructuraslinealesfx/" + archivoFxml)
        );

        Parent root = loader.load();

        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void onVentanaPilas(ActionEvent event) throws IOException {
        cambiarVentana(event, "pila-view.fxml");
    }

    @FXML
    public void onVentanaColas(ActionEvent event) throws IOException {
        cambiarVentana(event, "cola-view.fxml");
    }

    @FXML
    public void onVentanaListas(ActionEvent event) throws IOException {
        cambiarVentana(event, "lista-view.fxml");
    }
}