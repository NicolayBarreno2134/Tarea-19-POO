package proyectos.proyecto19.controlador;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import proyectos.proyecto19.dao.PacienteDAOImpl;
import proyectos.proyecto19.modelo.Paciente;

import java.sql.SQLException;
import java.time.LocalDate;

public class PacienteController {
    // Campos del formulario
    @FXML private TextField txtCedula;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;
    @FXML private DatePicker datePickerfechaNacimiento;
    @FXML private RadioButton rbMasculino;
    @FXML private RadioButton rbFemenino;
    @FXML private RadioButton rbNoBinario;
    @FXML private ComboBox<String> comboBoxTipoSangre;
    @FXML private TextArea txtAlergias;
    @FXML private CheckBox checkActivo;

    // Botones
    @FXML private Button btnGuardar;
    @FXML private Button btnActualizar;
    @FXML private Button btnEliminar;
    @FXML private Button btnLimpiar;

    // Tabla
    @FXML private TableView<Paciente> tblPacientes;
    @FXML private TableColumn<Paciente, String> colCedula;
    @FXML private TableColumn<Paciente, String> colNombres;
    @FXML private TableColumn<Paciente, String> colApellidos;
    @FXML private TableColumn<Paciente, String> colTelefono;
    @FXML private TableColumn<Paciente, String> colEmail;
    @FXML private TableColumn<Paciente, LocalDate> colFechaNacimiento;
    @FXML private TableColumn<Paciente, String> colGenero;
    @FXML private TableColumn<Paciente, String> colTipoSangre;
    @FXML private TableColumn<Paciente, String> colAlergias;
    @FXML private TableColumn<Paciente, Boolean> colActivo;

    private final PacienteDAOImpl pacienteDAO = new PacienteDAOImpl();
    private final ObservableList<Paciente> listaPacientes = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colCedula.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("cedula"));
        colNombres.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nombres"));
        colApellidos.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("apellidos"));
        colTelefono.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("telefono"));
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));
        colFechaNacimiento.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("fechaNacimiento"));
        colGenero.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("genero"));
        colTipoSangre.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("tipoSangre"));
        colAlergias.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("alergias"));
        colActivo.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("activo"));

        comboBoxTipoSangre.setItems(FXCollections.observableArrayList("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"));
        cargarPacientes();
    }

    private void cargarPacientes() {
        listaPacientes.clear();
        try {
            listaPacientes.addAll(pacienteDAO.listar());
            tblPacientes.setItems(listaPacientes);
        } catch (SQLException e) {
            mostrarAlerta("Error al cargar pacientes: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void guardar() {
        if (!validarFormulario()) return;
        try {
            // Verificar si la cédula ya existe
            if (pacienteDAO.buscarPorCedula(txtCedula.getText()) != null) {
                mostrarAlerta("Ya existe un paciente con esa cédula.", Alert.AlertType.WARNING);
                return;
            }

            Paciente paciente = obtenerDatosFormulario();
            pacienteDAO.insertar(paciente);
            mostrarAlerta("Paciente guardado correctamente.", Alert.AlertType.INFORMATION);
            cargarPacientes();
            limpiar();
        } catch (Exception e) {
            mostrarAlerta("Error al guardar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void actualizar() {
        if (!validarFormulario()) return;
        try {
            Paciente paciente = obtenerDatosFormulario();
            pacienteDAO.actualizar(paciente);
            mostrarAlerta("Paciente actualizado correctamente.", Alert.AlertType.INFORMATION);
            cargarPacientes();
            limpiar();
        } catch (Exception e) {
            mostrarAlerta("Error al actualizar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminar() {
        Paciente seleccionado = tblPacientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Seleccione un paciente para eliminar.", Alert.AlertType.WARNING);
            return;
        }
        try {
            pacienteDAO.eliminar(seleccionado.getCedula());
            mostrarAlerta("Paciente eliminado correctamente.", Alert.AlertType.INFORMATION);
            cargarPacientes();
        } catch (Exception e) {
            mostrarAlerta("Error al eliminar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiar() {
        txtCedula.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        datePickerfechaNacimiento.setValue(null);
        rbMasculino.setSelected(false);
        rbFemenino.setSelected(false);
        rbNoBinario.setSelected(false);
        comboBoxTipoSangre.setValue(null);
        txtAlergias.clear();
        checkActivo.setSelected(false);
    }

    private Paciente obtenerDatosFormulario() {
        String genero = rbMasculino.isSelected() ? "Masculino" :
                rbFemenino.isSelected() ? "Femenino" :
                        rbNoBinario.isSelected() ? "No Binario" : "";
        return new Paciente(
                txtCedula.getText(),
                txtNombre.getText(),
                txtApellido.getText(),
                datePickerfechaNacimiento.getValue(),
                genero,
                txtTelefono.getText(),
                txtCorreo.getText(),
                comboBoxTipoSangre.getValue(),
                txtAlergias.getText(),
                checkActivo.isSelected()
        );
    }

    // 🔍 Validaciones según la tabla
    private boolean validarFormulario() {
        String cedula = txtCedula.getText();
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String telefono = txtTelefono.getText();
        String correo = txtCorreo.getText();
        LocalDate fecha = datePickerfechaNacimiento.getValue();
        String genero = rbMasculino.isSelected() ? "Masculino" :
                rbFemenino.isSelected() ? "Femenino" :
                        rbNoBinario.isSelected() ? "No Binario" : null;
        String tipoSangre = comboBoxTipoSangre.getValue();
        String alergias = txtAlergias.getText();

        if (!cedula.matches("\\d{10}")) {
            mostrarAlerta("La cédula debe tener exactamente 10 dígitos.", Alert.AlertType.WARNING);
            return false;
        }
        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+") || nombre.isEmpty()) {
            mostrarAlerta("El nombre no puede estar vacío ni contener números.", Alert.AlertType.WARNING);
            return false;
        }
        if (!apellido.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+") || apellido.isEmpty()) {
            mostrarAlerta("El apellido no puede estar vacío ni contener números.", Alert.AlertType.WARNING);
            return false;
        }
        if (!telefono.matches("^(09|02)\\d{8}$")) {
            mostrarAlerta("El teléfono debe tener 10 dígitos y comenzar con 09 o 02.", Alert.AlertType.WARNING);
            return false;
        }
        if (!correo.isEmpty() && !correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            mostrarAlerta("El correo electrónico no tiene un formato válido.", Alert.AlertType.WARNING);
            return false;
        }
        if (fecha == null || fecha.isAfter(LocalDate.now())) {
            mostrarAlerta("La fecha de nacimiento no puede ser futura.", Alert.AlertType.WARNING);
            return false;
        }
        if (genero == null) {
            mostrarAlerta("Debe seleccionar un género.", Alert.AlertType.WARNING);
            return false;
        }
        if (tipoSangre == null) {
            mostrarAlerta("Debe seleccionar el tipo de sangre.", Alert.AlertType.WARNING);
            return false;
        }
        if (alergias.length() > 300) {
            mostrarAlerta("El campo alergias no puede superar 300 caracteres.", Alert.AlertType.WARNING);
            return false;
        }
        return true;
    }

    private void mostrarAlerta(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle("Sistema de Pacientes");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
