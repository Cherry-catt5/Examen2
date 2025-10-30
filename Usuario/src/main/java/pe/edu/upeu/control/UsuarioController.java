package pe.edu.upeu.control;

import javafx.animation.PauseTransition;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.util.Callback;
import javafx.util.Duration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import pe.edu.upeu.emuns.Perfil;
import pe.edu.upeu.modelo.Usuario;
import pe.edu.upeu.servicio.UsuarioServicio;
import pe.edu.upeu.utils.Encriptador;

@Controller
public class UsuarioController {

    @FXML private ComboBox<Perfil> cbxPerfil;
    @FXML private TableView<Usuario> tableView;
    @FXML private TextField txtIdUsuario, txtUsuario, txtClave;
    @FXML private Label lblMensaje;

    ObservableList<Usuario> usuarios;
    TableColumn<Usuario, String> idUsuarioCol, usuarioCol, claveCol, perfilCol;
    TableColumn<Usuario, Void> opcionCol;
    @Autowired UsuarioServicio us;
    int indexE = -1;

    @FXML
    public void initialize() {
        cbxPerfil.getItems().setAll(Perfil.values());
        definirNombresColumnas();
        listarUsuarios();
        mostrarMensaje("", "");
    }

    public void definirNombresColumnas() {
        idUsuarioCol = new TableColumn<>("ID");
        usuarioCol = new TableColumn<>("Usuario");
        claveCol = new TableColumn<>("Clave");
        perfilCol = new TableColumn<>("Perfil");
        opcionCol = new TableColumn<>("Opciones");
        tableView.getColumns().addAll(idUsuarioCol, usuarioCol, claveCol, perfilCol, opcionCol);
    }

    public void agregarAccionBotones() {
        Callback<TableColumn<Usuario, Void>, TableCell<Usuario, Void>> cellFactory =
                param -> new TableCell<>() {
                    Button btnEditar = new Button("Editar");
                    Button btnEliminar = new Button("Eliminar");

                    {
                        btnEditar.setOnAction((event) -> {
                            Usuario usuario = getTableView().getItems().get(getIndex());
                            editarUsuario(usuario, getIndex());
                        });
                        btnEliminar.setOnAction((event) -> {
                            Usuario usuario = getTableView().getItems().get(getIndex());
                            eliminarUsuario(usuario.getIdUsuario());
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            HBox hBox = new HBox(btnEditar, btnEliminar);
                            hBox.setSpacing(10);
                            setGraphic(hBox);
                        }
                    }
                };
        opcionCol.setCellFactory(cellFactory);
    }

    public void editarUsuario(Usuario u, int index) {
        txtIdUsuario.setText(u.getIdUsuario());
        txtUsuario.setText(u.getUsuario());
        cbxPerfil.getSelectionModel().select(u.getPerfil());
        indexE = index;
    }

    public void listarUsuarios() {
        idUsuarioCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getIdUsuario()));
        usuarioCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getUsuario()));
        claveCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClave()));
        perfilCol.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getPerfil() != null ? c.getValue().getPerfil().toString() : "")
        );

        agregarAccionBotones();
        usuarios = FXCollections.observableArrayList(us.findAll());
        tableView.setItems(usuarios);
    }

    @FXML
    public void crearUsuario() {
        if (txtUsuario.getText().trim().isEmpty() ||
                cbxPerfil.getValue() == null) {

            mostrarMensaje("Complete todos los campos antes de continuar. >:(", "error");
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(txtIdUsuario.getText());
        usuario.setUsuario(txtUsuario.getText());
        usuario.setClave(Encriptador.encriptarSHA256(txtClave.getText()));
        usuario.setPerfil(cbxPerfil.getValue());

        if (indexE == -1) {
            us.save(usuario);
            mostrarMensaje("Contraseña encriptada y usuario registrado correctamente. :)", "success");
        } else {
            us.update(usuario);
            mostrarMensaje("Contraseña encriptada y usuario actualizado correctamente. :)", "success");
            indexE = -1;
        }


        limpiarFormulario();
        listarUsuarios();
    }

    public void eliminarUsuario(String idUsuario) {
        us.delete(idUsuario);
        listarUsuarios();
        mostrarMensaje("Usuario eliminado correctamente. :)", "success");
    }

    public void limpiarFormulario() {
        txtIdUsuario.clear();
        txtUsuario.clear();
        txtClave.clear();
        cbxPerfil.getSelectionModel().clearSelection();
    }
    private void mostrarMensaje(String mensaje, String tipo) {
        lblMensaje.setText(mensaje);
        if ("error".equals(tipo)) lblMensaje.setStyle("-fx-text-fill: red;");
        else if ("success".equals(tipo)) lblMensaje.setStyle("-fx-text-fill: green;");
        else lblMensaje.setStyle("-fx-text-fill: black;");

        PauseTransition pause = new PauseTransition(Duration.seconds(3));
        pause.setOnFinished(e -> lblMensaje.setText(""));
        pause.play();
    }
}

