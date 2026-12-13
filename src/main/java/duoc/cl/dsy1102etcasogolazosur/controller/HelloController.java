package duoc.cl.dsy1102etcasogolazosur.controller;

import duoc.cl.dsy1102etcasogolazosur.Repository.ReservaRepository;
import duoc.cl.dsy1102etcasogolazosur.dao.PersistenciaException;
import duoc.cl.dsy1102etcasogolazosur.dao.ReservaDao;
import duoc.cl.dsy1102etcasogolazosur.model.Reserva;
import duoc.cl.dsy1102etcasogolazosur.model.ReservaFutbol;
import duoc.cl.dsy1102etcasogolazosur.model.ReservaTenis;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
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

    private final ReservaRepository reservaRepository = new ReservaRepository();
    private final ObservableList<Reserva> reservas = FXCollections.observableArrayList();


    MensajesController mensaje = new MensajesController();

    @FXML private TableView<Reserva> tablaArriendos;
    @FXML private TableColumn<Reserva,Integer> colId;
    @FXML private TableColumn<Reserva,String> colRut;
    @FXML private TableColumn<Reserva,String> colTelefono;
    @FXML private TableColumn<Reserva,String> colNombre;
    @FXML private TableColumn<Reserva,String> colTipoChancha;
    @FXML private TableColumn<Reserva,String> colCodigo;
    @FXML private TableColumn<Reserva,Number> colHorasUso;
    @FXML private TableColumn<Reserva,String> colEstado;
    @FXML private TableColumn<Reserva,Integer> colCosto;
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
    @FXML private Button btnAvanzar;

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(Reserva.CANCHAS));
        cmbPasto.setItems(FXCollections.observableArrayList(ReservaFutbol.TIPOS_PASTO));
        cmbSuperficie.setItems(FXCollections.observableArrayList(ReservaTenis.SUPERFICIES));
        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colRut.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getRut()));
        colTelefono.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getTelefono()));
        colHorasUso.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getHoras()));
        colEstado.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getEstado()));
        tablaArriendos.setPlaceholder(new Label("No hay reservas registradas."));

        limpiarCampos();

    }

    @FXML
    public void editarArriendo() {

    }
    @FXML
    public void eliminarArriendo() {
        Reserva reservaSeleccionado = tablaArriendos.getSelectionModel().getSelectedItem();
        if (reservaSeleccionado == null) {
            mensaje.mostrarError("Debe seleccionar una reserva para eliminar");
            return;
        }
        try {
            reservaRepository.eliminar(reservaSeleccionado);
        } catch (Exception e) {
            mensaje.mostrarError(e.getMessage());
        }
    }
    @FXML
    public void btnCancelar() {
        
    }
    @FXML
    public void registrarArriendo() {
        
    }
    public void limpiarCampos(){

    }


}
