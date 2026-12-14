package duoc.cl.dsy1102etcasogolazosur.controller;

import duoc.cl.dsy1102etcasogolazosur.Repository.ClienteRepository;
import duoc.cl.dsy1102etcasogolazosur.Repository.ReservaRepository;
import duoc.cl.dsy1102etcasogolazosur.dao.ClienteMysqlDao;
import duoc.cl.dsy1102etcasogolazosur.dao.PersistenciaException;
import duoc.cl.dsy1102etcasogolazosur.dao.ReservaDao;
import duoc.cl.dsy1102etcasogolazosur.model.Cliente;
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
import javafx.util.StringConverter;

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
    @FXML private ComboBox<Integer> cmbHoras;
    @FXML private ComboBox<Cliente> cmbCliente;
    @FXML private Button btnAvanzar;
    @FXML private TextField txtRut;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtNombre;
    @FXML private Button btnEliminarCliente;
    @FXML private Button btnRegistrarCliente;

    private final ClienteRepository clienteRepository = new ClienteRepository();
    private final NumberFormat formatoPesos = NumberFormat.getIntegerInstance(new Locale("es", "CL"));

    // Reserva que se está editando (null si se está registrando una nueva)
    private Reserva reservaEditando = null;

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(Reserva.CANCHAS));
        cmbHoras.setItems(FXCollections.observableArrayList(1, 2, 3));
        cmbPasto.setItems(FXCollections.observableArrayList(ReservaFutbol.TIPOS_PASTO));
        cmbSuperficie.setItems(FXCollections.observableArrayList(ReservaTenis.SUPERFICIES));
        cmbCliente.setConverter(new StringConverter<Cliente>() {
            @Override
            public String toString(Cliente c) {
                return c == null ? "" : c.getNombre() + " (" + c.getRut() + ")";
            }

            @Override
            public Cliente fromString(String texto) {
                return null;
            }
        });

        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colRut.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getRut()));
        colTelefono.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getTelefono()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getNombre()));
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipoChancha.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colHorasUso.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getHoras()));
        colEstado.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getEstado()));
        colCosto.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularCosto()));
        colCosto.setCellFactory(col -> new TableCell<Reserva, Integer>() {
            @Override
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : "$" + formatoPesos.format(item));
            }
        });
        tablaArriendos.setItems(reservas);
        tablaArriendos.setPlaceholder(new Label("No hay reservas registradas."));

        cmbTipo.setOnAction(e -> actualizarCamposSegunTipo());
        limpiarCampos();

        try {
            clienteRepository.cargar();
            cmbCliente.setItems(FXCollections.observableArrayList(clienteRepository.listar()));
            refrescarTabla();
            lblMensaje.setText("Listo. Hay " + reservas.size() + " reserva(s) registrada(s).");
        } catch (PersistenciaException e) {
            lblMensaje.setText("No se pudo conectar con la base de datos: " + e.getMessage());
        }
    }

    @FXML
    public void registrarArriendo() {
        try {
            String tipo = cmbTipo.getValue();
            Cliente cliente = cmbCliente.getValue();
            Integer horas = cmbHoras.getValue();
            String codigo = txtCodigo.getText();

            if (tipo == null) {
                mensaje.mostrarError("Seleccione el tipo de cancha.");
                return;
            }
            if (cliente == null) {
                mensaje.mostrarError("Seleccione un cliente.");
                return;
            }
            if (horas == null) {
                mensaje.mostrarError("Seleccione las horas de uso (entre 1 y 3).");
                return;
            }

            int idActual = (reservaEditando == null) ? 0 : reservaEditando.getId();
            if (codigo != null && reservaRepository.existeCodigo(codigo, idActual)) {
                mensaje.mostrarError("El código " + codigo.trim().toUpperCase() + " ya está registrado.");
                return;
            }

            Reserva reserva;
            if (Reserva.CANCHA_FUTBOL.equals(tipo)) {
                reserva = new ReservaFutbol(codigo, horas, cliente, cmbPasto.getValue(),
                        chlConArbitro.isSelected(), chkConluz.isSelected());
            } else {
                reserva = new ReservaTenis(codigo, horas, cliente, cmbSuperficie.getValue(),
                        chkRaquetas.isSelected());
            }

            if (reservaEditando == null) {
                reservaRepository.guardar(reserva);
                lblMensaje.setText("Reserva " + reserva.getCodigo() + " registrada. Costo: $"
                        + formatoPesos.format(reserva.calcularCosto()));
            } else {
                reserva.setId(reservaEditando.getId());
                reserva.setEstado(reservaEditando.getEstado());
                reservaRepository.editar(reserva);
                lblMensaje.setText("Reserva " + reserva.getCodigo() + " actualizada. Costo: $"
                        + formatoPesos.format(reserva.calcularCosto()));
            }
            refrescarTabla();
            limpiarCampos();
        } catch (IllegalArgumentException | PersistenciaException e) {
            mensaje.mostrarError(e.getMessage());
        }
    }

    @FXML
    public void editarArriendo() {
        Reserva seleccionada = tablaArriendos.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mensaje.mostrarError("Debe seleccionar una reserva para editar");
            return;
        }
        reservaEditando = seleccionada;
        txtCodigo.setText(seleccionada.getCodigo());
        cmbHoras.setValue(seleccionada.getHoras());
        cmbCliente.setValue(buscarCliente(seleccionada.getCliente().getRut()));
        if (seleccionada instanceof ReservaFutbol futbol) {
            cmbTipo.setValue(Reserva.CANCHA_FUTBOL);
            cmbPasto.setValue(futbol.getTipoPasto());
            chlConArbitro.setSelected(futbol.isConArbitro());
            chkConluz.setSelected(futbol.isConLuz());
        } else if (seleccionada instanceof ReservaTenis tenis) {
            cmbTipo.setValue(Reserva.CANCHA_TENIS);
            cmbSuperficie.setValue(tenis.getSuperficie());
            chkRaquetas.setSelected(tenis.isArriendaRaquetas());
        }
        actualizarCamposSegunTipo();
        cmbTipo.setDisable(true); // no se cambia el tipo de una reserva ya guardada
        btnRegistrar.setText("Guardar cambios");
        lblMensaje.setText("Editando la reserva " + seleccionada.getCodigo() + ".");
    }

    @FXML
    public void eliminarArriendo() {
        Reserva reservaSeleccionado = tablaArriendos.getSelectionModel().getSelectedItem();
        if (reservaSeleccionado == null) {
            mensaje.mostrarError("Debe seleccionar una reserva para eliminar");
            return;
        }
        if (!mensaje.confirmar("¿Eliminar la reserva " + reservaSeleccionado.getCodigo() + "?")) {
            return;
        }
        try {
            reservaRepository.eliminar(reservaSeleccionado);
            refrescarTabla();
            limpiarCampos();
            lblMensaje.setText("Reserva " + reservaSeleccionado.getCodigo() + " eliminada.");
        } catch (Exception e) {
            mensaje.mostrarError(e.getMessage());
        }
    }

    @FXML
    private void registrarCliente(){
        try {
            Cliente cliente = new Cliente(txtRut.getText(),txtNombre.getText(),txtTelefono.getText());
            if(txtRut.getText().isEmpty() || txtNombre.getText().isEmpty() || txtTelefono.getText().isEmpty()){
                mensaje.mostrarError("Ningun campo debe estar vacio");
                return;
            }
            if (clienteRepository.buscarPorRut(cliente.getRut()) != null){
                mensaje.mostrarError("Ya existe un cliente con el Rut " + cliente.getRut() + ".");
                return;
            }
            clienteRepository.guardar(cliente);

            cmbCliente.setItems(FXCollections.observableArrayList(clienteRepository.listar()));
            cmbCliente.setValue(buscarCliente(cliente.getRut()));
            limpiarCampos();
            lblMensaje.setText("Cliente " + cliente.getNombre() + " registrado");
        }catch (IllegalArgumentException | PersistenciaException e){
            mensaje.mostrarError(e.getMessage());
        }
    }

    @FXML
    private void eliminarCliente(){
        Cliente seleccionado = cmbCliente.getValue();
        if (seleccionado == null) {
            mensaje.mostrarError("Debe seleccionar un cliente para eliminar");
            return;
        }
        if(!mensaje.confirmar("Desea eliminar el cliente" + seleccionado.getNombre()+"?")){
            return;
        }
        try {
            clienteRepository.eliminar(seleccionado);
            lblMensaje.setText("Cliente " + seleccionado.getNombre() + " eliminado correctamente.");
            recargarClientes();
            limpiarCampos();
        }catch (IllegalArgumentException | PersistenciaException e){
            mensaje.mostrarError(e.getMessage());
        }
    }


    @FXML
    public void avanzarEstado() {
        Reserva seleccionada = tablaArriendos.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mensaje.mostrarError("Debe seleccionar una reserva para avanzar su estado");
            return;
        }
        try {
            seleccionada.avanzarEstado();
            reservaRepository.editar(seleccionada);
            refrescarTabla();
            lblMensaje.setText("La reserva " + seleccionada.getCodigo() + " ahora está " + seleccionada.getEstado() + ".");
        } catch (IllegalStateException | PersistenciaException e) {
            mensaje.mostrarError(e.getMessage());
        }
    }

    @FXML
    public void btnCancelar() {
        limpiarCampos();
        lblMensaje.setText("Edición cancelada.");
    }

    public void limpiarCampos() {
        reservaEditando = null;
        cmbTipo.setDisable(false);
        cmbTipo.setValue(null);
        cmbHoras.setValue(null);
        cmbCliente.setValue(null);
        cmbPasto.setValue(null);
        cmbSuperficie.setValue(null);
        txtCodigo.clear();
        chlConArbitro.setSelected(false);
        chkConluz.setSelected(false);
        chkRaquetas.setSelected(false);
        txtRut.clear();
        txtNombre.clear();
        txtTelefono.clear();
        btnRegistrar.setText("Registrar");
        actualizarCamposSegunTipo();
        tablaArriendos.getSelectionModel().clearSelection();
    }

    // ------------------------- métodos auxiliares -------------------------

    private void refrescarTabla() {
        reservaRepository.cargar();
        reservas.setAll(reservaRepository.listar());
    }

    private void recargarClientes(){
        clienteRepository.cargar();
        cmbCliente.setItems(FXCollections.observableArrayList(clienteRepository.listar()));;
    }

    private Cliente buscarCliente(String rut) {
        for (Cliente c : cmbCliente.getItems()) {
            if (c.getRut().equals(rut)) {
                return c;
            }
        }
        return null;
    }

    /** Habilita solo los campos que corresponden al tipo de cancha elegido. */
    private void actualizarCamposSegunTipo() {
        boolean esFutbol = Reserva.CANCHA_FUTBOL.equals(cmbTipo.getValue());
        boolean esTenis = Reserva.CANCHA_TENIS.equals(cmbTipo.getValue());
        cmbPasto.setDisable(!esFutbol);
        chlConArbitro.setDisable(!esFutbol);
        chkConluz.setDisable(!esFutbol);
        cmbSuperficie.setDisable(!esTenis);
        chkRaquetas.setDisable(!esTenis);
    }
}
