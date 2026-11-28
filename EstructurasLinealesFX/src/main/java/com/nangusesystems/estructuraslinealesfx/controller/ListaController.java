package com.nangusesystems.estructuraslinealesfx.controller;

import com.nangusesystems.estructuraslinealesfx.funciones.Listas;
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

public class ListaController {

    @FXML
    private TextField txtValor;

    @FXML
    private TextField txtPosicion;

    @FXML
    private ListView<String> lstLista;

    @FXML
    private Label mensaje;

    private final Listas lista = new Listas();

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

    // Si la posición está vacía inserta al final; si tiene un número, inserta en esa posición
    @FXML
    public void onInsertar(ActionEvent event) {
        Double valor = leerValor();
        if (valor == null) {
            return;
        }
        String textoPos = txtPosicion.getText().trim();
        if (textoPos.isEmpty()) {
            lista.insertarFinal(valor);
            mensaje.setText("Insertado al final: " + valor);
        } else {
            try {
                int pos = Integer.parseInt(textoPos);
                if (lista.insertarEn(pos, valor)) {
                    mensaje.setText("Insertado " + valor + " en la posición " + pos);
                } else {
                    mensaje.setText("Posición inválida (1 a " + (lista.tamanio() + 1) + ").");
                    return;
                }
            } catch (NumberFormatException e) {
                mensaje.setText("La posición debe ser un número entero.");
                return;
            }
        }
        actualizarLista();
        txtValor.clear();
        txtPosicion.clear();
    }

    // Elimina la primera aparición del valor escrito
    @FXML
    public void onEliminar(ActionEvent event) {
        Double valor = leerValor();
        if (valor == null) {
            return;
        }
        if (lista.eliminar(valor)) {
            mensaje.setText("Eliminado: " + valor);
        } else {
            mensaje.setText(valor + " no está en la lista.");
        }
        actualizarLista();
        txtValor.clear();
    }

    @FXML
    public void onBuscar(ActionEvent event) {
        Double valor = leerValor();
        if (valor == null) {
            return;
        }
        int posicion = lista.buscar(valor);
        if (posicion == -1) {
            mensaje.setText(valor + " no está en la lista.");
        } else {
            mensaje.setText(valor + " encontrado en la posición " + posicion + ".");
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
        lstLista.getItems().clear();
        for (double d : lista.elementos()) {
            lstLista.getItems().add(String.valueOf(d));
        }
    }
}