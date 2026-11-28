package com.nangusesystems.estructuraslinealesfx.controller;

import com.nangusesystems.estructuraslinealesfx.funciones.Pilas;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class PilaController {

    @FXML
    private TextField txtValor;

    @FXML
    private ListView<String> lstPila;

    @FXML
    private Label mensaje;

    private final Pilas pila = new Pilas(10);

    @FXML
    public void onVentanaPrincipal(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/nangusesystems/estructuraslinealesfx/main-view.fxml")
        );

        Parent root = loader.load();

        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void onInsertar(ActionEvent event) {
        Double valor = leerValor();
        if (valor == null) {
            return;
        }
        if (pila.push(valor)) {
            mensaje.setText("Insertado: " + valor);
        } else {
            mensaje.setText("La pila está llena.");
        }
        actualizarLista();
        txtValor.clear();
    }

    @FXML
    public void onEliminar(ActionEvent event) {
        Double eliminado = pila.pop();
        if (eliminado == null) {
            mensaje.setText("La pila está vacía.");
        } else {
            mensaje.setText("Eliminado: " + eliminado);
        }
        actualizarLista();
    }

    @FXML
    public void onBuscar(ActionEvent event) {
        Double valor = leerValor();
        if (valor == null) {
            return;
        }
        int posicion = pila.buscar(valor);
        if (posicion == -1) {
            mensaje.setText(valor + " no está en la pila.");
        } else {
            mensaje.setText(valor + " encontrado en la posición " + posicion + " desde el tope.");
        }
    }

    private Double leerValor() {
        String texto = txtValor.getText().trim().replace(",", ".");
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            mensaje.setText("Escribe un número real válido.");
            return null;
        }
    }

    private void actualizarLista() {
        lstPila.getItems().clear();
        for (double d : pila.elementos()) {
            lstPila.getItems().add(String.valueOf(d));
        }
    }
}