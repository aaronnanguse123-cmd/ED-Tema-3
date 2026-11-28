package com.nangusesystems.estructuraslinealesfx.controller;

import com.nangusesystems.estructuraslinealesfx.funciones.Colas;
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

public class ColaController {

    @FXML
    private TextField txtValor;

    @FXML
    private ListView<String> lstCola;

    @FXML
    private Label mensaje;

    private final Colas cola = new Colas(10);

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
        if (cola.encolar(valor)) {
            mensaje.setText("Insertado: " + valor);
        } else {
            mensaje.setText("La cola está llena.");
        }
        actualizarLista();
        txtValor.clear();
    }

    @FXML
    public void onEliminar(ActionEvent event) {
        Double eliminado = cola.desencolar();
        if (eliminado == null) {
            mensaje.setText("La cola está vacía.");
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
        int posicion = cola.buscar(valor);
        if (posicion == -1) {
            mensaje.setText(valor + " no está en la cola.");
        } else {
            mensaje.setText(valor + " encontrado en la posición " + posicion + " desde el frente.");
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
        lstCola.getItems().clear();
        for (double d : cola.elementos()) {
            lstCola.getItems().add(String.valueOf(d));
        }
    }
}