package cl.duoc.hotelgalactico.controller;
import cl.duoc.hotelgalactico.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Button btnRegistrar;

    @FXML
    private CheckBox chkAccesosExclusivos;

    @FXML
    private CheckBox chkJacuzzi;

    @FXML
    private CheckBox chkNave;

    @FXML
    private ComboBox<Habitacion> cmbTipoHabitacion;

    @FXML
    private TableColumn<Reservas, Number> colCosto;

    @FXML
    private TableColumn<Reservas, Number> colDias;

    @FXML
    private TableColumn<Reservas, Number> colHabitacion;

    @FXML
    private TableColumn<Reservas, String> colNave;

    @FXML
    private TableColumn<Reservas, String> colNombre;

    @FXML
    private TableView<String> tablaReservas;

    @FXML
    private TextField txtCapacidad;

    @FXML
    private TextField txtCodigoNave;

    @FXML
    private TextField txtGalaRut;

    @FXML
    private TextField txtNoches;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtNumeroHabitacion;

}
