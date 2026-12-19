package org.example.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.interfaces.Seguimiento;
import org.example.model.Gato;
import org.example.model.Mascota;
import org.example.model.Perro;

import java.math.BigDecimal;

public class MascotaController {

    @FXML private TextField txtBuscar, txtCodigo, txtNombre, txtPeso;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private Label lblMensaje;
    @FXML private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, String> colCodigo, colNombre, colTipo, colPeso, colSeguimiento;

    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private FilteredList<Mascota> filtradas;
    private long siguienteId = 1;

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Perro", "Gato"));

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colPeso.setCellValueFactory(c -> {
            Mascota m = c.getValue();
            BigDecimal peso = (m instanceof Perro p) ? p.getPesoKg() : ((Gato) m).getPesoKg();
            return new SimpleStringProperty(peso + " kg");
        });
        colSeguimiento.setCellValueFactory(c -> {
            Mascota m = c.getValue();
            String texto = (m instanceof Seguimiento s) ? s.mostrarResultado() : "-";
            return new SimpleStringProperty(texto);
        });

        filtradas = new FilteredList<>(mascotas, m -> true);
        tablaMascotas.setItems(filtradas);

        txtBuscar.textProperty().addListener((obs, anterior, texto) -> {
            String filtro = texto.trim().toLowerCase();
            filtradas.setPredicate(m -> filtro.isEmpty()
                    || m.getCodigo().toLowerCase().contains(filtro)
                    || m.getNombre().toLowerCase().contains(filtro)
                    || m.getTipo().toLowerCase().contains(filtro));
        });
    }

    @FXML
    private void guardar() {
        try {
            String tipo = cmbTipo.getValue();
            if (tipo == null) {
                throw new IllegalArgumentException("Selecciona un tipo");
            }
            BigDecimal peso = new BigDecimal(txtPeso.getText().trim().replace(',', '.'));
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();

            boolean repetido = mascotas.stream()
                    .anyMatch(m -> m.getCodigo().equalsIgnoreCase(codigo));
            if (repetido) {
                throw new IllegalArgumentException("Ya existe una mascota con ese código");
            }

            Mascota nueva = tipo.equals("Perro")
                    ? new Perro(siguienteId, codigo, nombre, peso)
                    : new Gato(siguienteId, codigo, nombre, peso);

            mascotas.add(nueva);
            siguienteId++;
            limpiar();
            lblMensaje.setText("Mascota guardada");
        } catch (NumberFormatException e) {
            lblMensaje.setText("El peso debe ser un número");
        } catch (IllegalArgumentException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void limpiar() {
        cmbTipo.setValue(null);
        txtCodigo.clear();
        txtNombre.clear();
        txtPeso.clear();
    }
}