package duoc.cl.dsy1102etcasogolazosur.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.text.NumberFormat;
import java.util.Locale;


public class HelloController {

    @FXML private TableView tablaEquipos;
    @FXML private TableColumn<String,String> colNombre;
    @FXML private TableColumn<String,String> colTipoChancha;
    @FXML private TableColumn colCodigo;
    @FXML private TableColumn colHorasUso;
    @FXML private TableColumn colEstado;
    @FXML private TableColumn colCosto;
    @FXML private Label lblMensaje;
    @FXML private Button btnEliminar;
    @FXML private Button btnEditar;
    @FXML private Button cancelar;
    @FXML private Button btnRegistrar;
    @FXML private CheckBox chkRaquetas;
    @FXML private ComboBox<String> cmbSuperficie;
    @FXML private CheckBox chlConArbitro;
    @FXML private CheckBox chkConluz;
    @FXML private ComboBox<String> cmbPasto;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void editarArriendo() {
        
    }
    @FXML
    public void eliminarArriendo() {
        
    }
    @FXML
    public void btnCancelar() {
        
    }
    @FXML
    public void registrarArriendo() {
        
    }
}
