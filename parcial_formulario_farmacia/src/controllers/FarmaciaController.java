/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author ElThomy
 */
import models.FarmaciaService;
import models.ProductoFarmaceutico;
import models.Medicamento;
import models.Suplemento;
import exceptions.ValidacionProductoException; 

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import java.util.Optional;
import javafx.scene.layout.VBox;

public class FarmaciaController {

    // Componentes deFXML 
    @FXML private TableView<ProductoFarmaceutico> tablaProductos;
    @FXML private TextField txtNombre;
    @FXML private TextField txtDosis;
    @FXML private TextField txtVencimiento;

    @FXML private RadioButton rbMedicamento;
    @FXML private RadioButton rbSuplemento;
    @FXML private ToggleGroup tgTipoProducto; 
    @FXML private CheckBox chkReceta; 
    @FXML private ComboBox<String> cmbObjetivo; 
    @FXML private VBox vboxEspecifico; 

    
    
    private FarmaciaService service = new FarmaciaService();
     private ObservableList<ProductoFarmaceutico> productosObservable; 
    private ProductoFarmaceutico productoSeleccionado = null; 

    // Se ejecuta al cargar el FXML
    @FXML
    public void initialize() {
    
        cmbObjetivo.setItems(FXCollections.observableArrayList("Vitaminas", "Deportivo", "Proteínas", "Ácidos grasos"));
        
     
        tgTipoProducto.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            actualizarCamposEspecificos();
        });

        // Carga de datos
        productosObservable = FXCollections.observableArrayList(service.getListaProductos());
        tablaProductos.setItems(productosObservable);
        
        // Listener para cargar el producto en el formulario al seleccionarlo en la tabla
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            cargarProductoSeleccionado(newValue);
        });
        
        // Inicializa el formulario para mostrar solo los campos comunes al inicio
        actualizarCamposEspecificos(); 
        
        // Seleccionar por defecto Medicamento si no hay selección
        if (tgTipoProducto.getSelectedToggle() == null) {
            rbMedicamento.setSelected(true);
        }
    }

    // *****   METODOS DE ACCIÓN (Llamados por FXML con el onAction) **********

    @FXML 
    public void AgregarProducto() {
        try {
            ProductoFarmaceutico nuevoProducto = construirProductoDesdeFormulario();
            service.agregarProducto(nuevoProducto); 
            productosObservable.setAll(service.getListaProductos()); // Actualiza la tabla
            limpiarFormulario();
            mostrarAlerta(AlertType.INFORMATION, "Éxito", "Producto agregado correctamente.");

        } catch (ValidacionProductoException e) {
            mostrarAlerta(AlertType.WARNING, "Error de Validación", e.getMessage());
            
        } catch (Exception e) {
            mostrarAlerta(AlertType.ERROR, "Error General", "Ocurrió un error: " + e.getMessage());
        }
    }

    @FXML
    public void ModificarProducto() {
        if (productoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Advertencia", "Debe seleccionar un producto de la tabla para modificar.");
            return;
        }
        
        try {
            // Confirmación de la acción
            Alert confirmAlert = new Alert(AlertType.CONFIRMATION, "¿Está seguro de modificar este producto?", ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> result = confirmAlert.showAndWait();
            
            if (result.isPresent() && result.get() == ButtonType.YES) {
                // Se construye el nuevo producto con los datos del formulario
                ProductoFarmaceutico productoNuevo = construirProductoDesdeFormulario();
                service.modificarProducto(productoSeleccionado, productoNuevo);
                productosObservable.setAll(service.getListaProductos());
                limpiarFormulario();
                mostrarAlerta(AlertType.INFORMATION, "Éxito", "Producto modificado correctamente.");
            }

        } catch (ValidacionProductoException e) {
            mostrarAlerta(AlertType.WARNING, "Error de Validación", e.getMessage());
            
        } catch (Exception e) {
            mostrarAlerta(AlertType.ERROR, "Error General", "Ocurrió un error al modificar: " + e.getMessage());
        }
    }

    @FXML
    public void EliminarProducto() {
        if (productoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Advertencia", "Debe seleccionar un producto de la tabla para eliminar.");
            return;
        }

        // Confirmación de la acción
        Alert confirmAlert = new Alert(AlertType.CONFIRMATION, "¿Está seguro de eliminar " + productoSeleccionado.getNombreComercial() + "?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            service.eliminarProducto(productoSeleccionado);
            productosObservable.setAll(service.getListaProductos());
            limpiarFormulario();
            mostrarAlerta(AlertType.INFORMATION, "Éxito", "Producto eliminado correctamente.");
        }
    }

    @FXML 
    public void limpiarFormulario() {
        txtNombre.setText("");
        txtDosis.setText("");
        chkReceta.setSelected(false);
        txtVencimiento.setText("");
        cmbObjetivo.setValue(null);
        productoSeleccionado = null;
        rbMedicamento.setSelected(true);
        tablaProductos.getSelectionModel().clearSelection();
    }

    // ***- Metodoss ******

    private ProductoFarmaceutico construirProductoDesdeFormulario() throws ValidacionProductoException {
        // Validación de datos comunes
        String nombre = txtNombre.getText();
        String dosis = txtDosis.getText();
        String vencimiento = txtVencimiento.getText();
        
        if (nombre == null || nombre.trim().isEmpty() || dosis == null || vencimiento == null || dosis.trim().isEmpty()) {
            throw new ValidacionProductoException("Todos los campos comunes deben ser completados.");
        }
       
        
        // Creación según el tipo seleccionado
        if (rbMedicamento.isSelected()) {
            return new Medicamento(nombre, dosis, vencimiento,chkReceta.isSelected());
        } else if (rbSuplemento.isSelected()) {
            if (cmbObjetivo.getValue() == null || cmbObjetivo.getValue().isEmpty()) {
                 throw new ValidacionProductoException("Debe seleccionar un objetivo para el Suplemento.");
            }
            return new Suplemento(nombre, dosis, vencimiento, cmbObjetivo.getValue());
        } else {
             throw new ValidacionProductoException("Debe seleccionar si es Medicamento o Suplemento.");
        }
    }
    
    private void cargarProductoSeleccionado(ProductoFarmaceutico producto) {
        limpiarFormulario(); 
        productoSeleccionado = producto;
        if (producto != null) {
            txtNombre.setText(producto.getNombreComercial());
            txtDosis.setText(producto.getDosis());
            txtVencimiento.setText(producto.getVencimiento());
         

            if (producto instanceof Medicamento) {
                Medicamento m = (Medicamento) producto;
                rbMedicamento.setSelected(true);
                chkReceta.setSelected(m.isRequiereReceta());
            } else if (producto instanceof Suplemento) {
                Suplemento s = (Suplemento) producto;
                rbSuplemento.setSelected(true);
                cmbObjetivo.setValue(s.getObjetivo());
            }
            actualizarCamposEspecificos();
        }
    }

    private void actualizarCamposEspecificos() {
        boolean isMedicamento = rbMedicamento.isSelected();
        
        // ***  Oculta/Muestra el CheckBox (Receta) y el ComboBox (Objetivo) ****
        chkReceta.setVisible(isMedicamento);
        chkReceta.setManaged(isMedicamento);
        
        cmbObjetivo.setVisible(!isMedicamento);
        cmbObjetivo.setManaged(!isMedicamento);
        
        // *** Oculta los labels específicos si están dentro de vboxEspecifico ****
        vboxEspecifico.setVisible(true);
        vboxEspecifico.setManaged(true);
    }
    
    private void mostrarAlerta(AlertType tipo, String titulo, String contenido) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(contenido);
        alert.showAndWait();
    }
}