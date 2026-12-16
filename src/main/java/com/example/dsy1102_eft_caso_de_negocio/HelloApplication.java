package com.example.dsy1102_eft_caso_de_negocio;

import com.example.dsy1102_eft_caso_de_negocio.Controller.EquipoDAO;
import com.example.dsy1102_eft_caso_de_negocio.Controller.EquipoRepository;
import com.example.dsy1102_eft_caso_de_negocio.Controller.ProveedorDAO;
import com.example.dsy1102_eft_caso_de_negocio.Controller.ProveedorRepository;
import com.example.dsy1102_eft_caso_de_negocio.Model.*;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.w3c.dom.Text;

import java.io.IOException;

public class HelloApplication extends Application {

    private final ProveedorRepository provRepo = new ProveedorRepository(new ProveedorDAO());
    private final EquipoRepository equipoRepo = new EquipoRepository(new EquipoDAO());

    @Override
    public void start(Stage stage) throws IOException {

        ObservableList<EquipoBasquet> listaEquipos = FXCollections.observableArrayList();
        ObservableList<Proveedor> listaProveedores = FXCollections.observableArrayList();
        TableView<EquipoBasquet> tabla = new TableView<>();

        TableColumn<EquipoBasquet, String> colCodigo = new TableColumn<>("Codigo");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));

        TableColumn<EquipoBasquet, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<EquipoBasquet, String> colMarca = new TableColumn<>("Marca");
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));

        TableColumn<EquipoBasquet, Double> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioFinal"));

        TableColumn<EquipoBasquet, Integer> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        TableColumn<EquipoBasquet, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        tabla.getColumns().addAll(colCodigo, colNombre, colMarca, colPrecio, colStock, colEstado);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        listaEquipos.setAll(equipoRepo.listarTodos());
        listaProveedores.setAll(provRepo.listarTodos());
        tabla.setItems(listaEquipos);

        Label lblTipo = new Label("Tipo Equipo");
        ComboBox<String> cbTipo = new ComboBox<>(FXCollections.observableArrayList("Balon","Aro","Accesorio"));
        cbTipo.setValue("Balon");

        Label lblCodigo = new Label("Codigo ej: BSK-001");
        TextField txtCodigo = new TextField();

        Label lblNombre = new Label("Nombre");
        TextField txtNombre = new TextField();
        Label lblVNombre = new Label();
        txtNombre.setOnKeyTyped(event -> {
            if (txtNombre.getText().length() < 2 || txtNombre.getText().length() > 40)
                lblVNombre.setText("Error, nombre entre 2 y 40 caracteres");
            else
                lblVNombre.setText("");
        });

        Label lblMarca = new Label("Marca");
        ComboBox<String> cbMarca = new ComboBox<>();
        cbMarca.getItems().addAll("Spalding", "Wilson", "Molten", "SKLZ");
        cbMarca.setValue("Spalding");


        Label lblPrecio = new Label("Precio Base");
        TextField txtPrecio = new TextField();
        Label lblVPrecio = new Label();
        txtPrecio.setOnKeyTyped(event -> {
            if (Integer.parseInt(txtPrecio.getText()) < 5000 || Integer.parseInt(txtPrecio.getText()) > 500000)
                lblVPrecio.setText("Error, precio entre 5000 y 500000");
            else
                lblVPrecio.setText("");
        });

        Label lblStock = new Label("Stock");
        TextField txtStock = new TextField();
        Label lblVStock = new Label();
        txtStock.setOnKeyTyped(event -> {
            if (Integer.parseInt(txtStock.getText()) < 0 || Integer.parseInt(txtStock.getText()) > 200 )
                lblVStock.setText("Error, stock entre 0 y 200");
            else
                lblVStock.setText("");
        });

        Label lblEstado = new Label("Estado");
        ComboBox<String> cbEstado = new ComboBox<>(FXCollections.observableArrayList("Registrado","En bodega","En vitrina", "Vendido"));
        cbEstado.setValue("Registrado");

        Label lblProv = new Label("Proveedor");
        ComboBox<Proveedor> cbProv = new ComboBox<>(listaProveedores);

        Label lblTamano = new Label("Tamaño Balon");
        RadioButton rb5 = new RadioButton("5");
        RadioButton rb6 = new RadioButton("6");
        RadioButton rb7 = new RadioButton("7");
        ToggleGroup tgTamano = new ToggleGroup();
        rb5.setToggleGroup(tgTamano);
        rb6.setToggleGroup(tgTamano);
        rb7.setToggleGroup(tgTamano);
        rb7.setSelected(true);
        HBox hbTamano = new HBox(10, rb5, rb6, rb7);

        Label lblSuperficie = new Label("Superficie");
        RadioButton rbIndoor = new RadioButton("Indoor");
        RadioButton rbOutdoor = new RadioButton("Outdoor");
        ToggleGroup tgSuperficie = new ToggleGroup();
        rbIndoor.setToggleGroup(tgSuperficie);
        rbOutdoor.setToggleGroup(tgSuperficie);
        rbIndoor.setSelected(true);
        HBox hbSuperficie = new HBox(10, rbIndoor, rbOutdoor);

        Label lblMaterial = new Label("Material Tablero");
        RadioButton rbAcrilico = new RadioButton("Acrilico");
        RadioButton rbPoli = new RadioButton("Policarbonato");
        ToggleGroup tgMaterial = new ToggleGroup();
        rbAcrilico.setToggleGroup(tgMaterial);
        rbPoli.setToggleGroup(tgMaterial);
        rbAcrilico.setSelected(true);
        HBox hbMaterial = new HBox(10, rbAcrilico, rbPoli);

        CheckBox chkRegulable = new CheckBox("Regulable");

        Label lblTipoAcc = new Label("Tipo Accesorio");
        ComboBox<String> cbTipoAcc = new ComboBox<>();
        cbTipoAcc.getItems().addAll("Conos", "Escalera de agilidad", "Gafas de dribleo");
        cbTipoAcc.setValue("Conos");

        Label lblPiezas = new Label("Cantidad Piezas (1-50)");
        TextField txtPiezas = new TextField();
        Label lblVPiezas = new Label();
        txtPiezas.setOnKeyTyped(event -> {
            if (Integer.parseInt(txtPiezas.getText()) < 1 || Integer.parseInt(txtPiezas.getText()) > 50)
                lblVPiezas.setText("Error, piezas entre 1 y 50");
            else
                lblVPiezas.setText("");
        });

        hbMaterial.setDisable(true);
        chkRegulable.setDisable(true);
        cbTipoAcc.setDisable(true);
        txtPiezas.setDisable(true);

        cbTipo.setOnAction(event -> {
            String t = cbTipo.getValue();
            hbTamano.setDisable(!"Balon".equals(t));
            hbSuperficie.setDisable(!"Balon".equals(t));
            hbMaterial.setDisable(!"Aro".equals(t));
            chkRegulable.setDisable(!"Aro".equals(t));
            cbTipoAcc.setDisable(!"Accesorio".equals(t));
            txtPiezas.setDisable(!"Accesorio".equals(t));
        });

        VBox boxForm = new VBox(5,
                lblTipo,
                cbTipo,
                lblCodigo,
                txtCodigo,
                lblNombre,
                txtNombre,
                lblVNombre,
                lblMarca,
                cbMarca,
                lblPrecio,
                txtPrecio,
                lblVPrecio,
                lblStock,
                txtStock,
                lblVStock,
                lblEstado,
                cbEstado,
                lblProv,
                cbProv,
                lblTamano,
                hbTamano,
                lblSuperficie,
                hbSuperficie,
                lblMaterial,
                hbMaterial,
                chkRegulable,
                lblTipoAcc,
                cbTipoAcc,
                lblPiezas,
                txtPiezas,
                lblVPiezas
        );
        boxForm.setPadding(new Insets(10));

        tabla.setOnMouseClicked(event -> {
            EquipoBasquet eq = tabla.getSelectionModel().getSelectedItem();
            if (eq != null){
                txtCodigo.setText(eq.getCodigo());
                txtNombre.setText(eq.getNombre());
                cbMarca.setValue(eq.getMarca());
                txtPrecio.setText(String.valueOf(eq.getPrecioBase()));
                txtStock.setText(String.valueOf(eq.getStock()));
                cbEstado.setValue(eq.getEstado());
                for (Proveedor p : listaProveedores){
                    if (p.getRut().equals(eq.getRutProveedor())){
                        cbProv.setValue(p);
                        break;
                    }
                }
            }
        });


        Button btnAgregar = new Button("Agregar");
        Button btnUpdate = new Button("Actualizar");
        Button btnDelete = new Button("Eliminar");

        btnAgregar.setOnAction(event -> {
            try {
                String tipo = cbTipo.getValue();
                Proveedor prov = cbProv.getValue();
                if (txtCodigo.getText().isEmpty() || txtNombre.getText().isEmpty() || prov == null){
                    new Alert(Alert.AlertType.WARNING, "Rellena todos los campos y selecciona un proveedor").show();
                    return;
                }
                if (equipoRepo.contarPorProveedor(prov.getRut()) >= 5){
                    new Alert(Alert.AlertType.WARNING, "El proveedor ya tiene el máximo de 5 articulos").show();
                    return;
                }
                if (!"Vendido".equals(cbEstado.getValue())){
                    int activos = equipoRepo.contarActivosPorTipo(tipo);
                    if (("Balon".equals(tipo) && activos >= 15) ||
                            ("Aro".equals(tipo) && activos >= 6) ||
                            ("Accesorio".equals(tipo) && activos >= 20)
                    ) {
                        new Alert(Alert.AlertType.WARNING, "Capacidad máxima alcanzada para "+ tipo).show();
                        return;
                    }
                }

                int precio = Integer.parseInt(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());
                boolean exito;

                if ("Balon".equals(tipo)){
                    int numBalon = Integer.parseInt(((RadioButton) tgTamano.getSelectedToggle()).getText());
                    String sup = ((RadioButton) tgSuperficie.getSelectedToggle()).getText();
                    exito = equipoRepo.guardarBalon(new BalonOficial(
                            txtCodigo.getText(),
                            txtNombre.getText(),
                            cbMarca.getValue(),
                            precio,
                            stock,
                            cbEstado.getValue(),
                            prov.getRut(),
                            numBalon,
                            sup
                    ));
                } else if ("Aro".equals(tipo)) {
                    String mat = ((RadioButton) tgMaterial.getSelectedToggle()).getText();
                    exito = equipoRepo.guardarAro(new AroTablero(
                            txtCodigo.getText(),
                            txtNombre.getText(),
                            cbMarca.getValue(),
                            precio,
                            stock,
                            cbEstado.getValue(),
                            prov.getRut(),
                            mat,
                            chkRegulable.isSelected()
                    ));
                } else {
                    exito = equipoRepo.guardarAccesorio(new AccesorioEntrenamiento(
                            txtCodigo.getText(),
                            txtNombre.getText(),
                            cbMarca.getValue(),
                            precio,
                            stock,
                            cbEstado.getValue(),
                            prov.getRut(),
                            cbTipoAcc.getValue(),
                            Integer.parseInt(txtPiezas.getText())
                    ));
                }
                if (exito){
                    listaEquipos.setAll(equipoRepo.listarTodos());
                    txtCodigo.setText("");
                    txtNombre.setText("");
                    txtPrecio.setText("");
                    txtStock.setText("");
                    txtPiezas.setText("");
                } else {
                    new Alert(Alert.AlertType.WARNING, "No se pudo guardar con los datos actuales").show();
                }
            } catch (Exception e){
                new Alert(Alert.AlertType.ERROR, "Error en los datos ingresados").show();
            }
        });

        btnUpdate.setOnAction(event -> {
            EquipoBasquet eq = tabla.getSelectionModel().getSelectedItem();
            if (eq == null){
                new Alert(Alert.AlertType.WARNING, "Selecciona un equipo de la tabla primero").show();
                return;
            }
            try {
                eq.setNombre(txtNombre.getText());
                eq.setMarca(cbMarca.getValue());
                eq.setPrecioBase(Integer.parseInt(txtPrecio.getText()));
                eq.setStock(Integer.parseInt(txtStock.getText()));
                eq.setEstado(cbEstado.getValue());
                if (cbProv.getValue() != null){
                    eq.setRutProveedor(cbProv.getValue().getRut());
                }
                if (equipoRepo.actualizar(eq)){
                    listaEquipos.setAll(equipoRepo.listarTodos());
                    txtCodigo.clear();
                    txtNombre.clear();
                    txtPrecio.clear();
                    txtStock.clear();
                }
            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Error, no se pudo actualizar");
            }
        });

        btnDelete.setOnAction(event -> {
            EquipoBasquet eq = tabla.getSelectionModel().getSelectedItem();
            if (eq == null){
                new Alert(Alert.AlertType.WARNING, "Selecciona un equipo de la tabla primero").show();
                return;
            }
            if (equipoRepo.eliminar(eq.getCodigo())){
                listaEquipos.setAll(equipoRepo.listarTodos());
                txtCodigo.clear();
                txtNombre.clear();
                txtPrecio.clear();
                txtStock.clear();
            }
        });

        Label lblTituloProv = new Label("Nuevo Proveedor");

        Label lblRutProv = new Label("Rut (ej: 23674846-4)");
        TextField txtRutProv = new TextField();
        Label lblVRutProv = new Label();
        txtRutProv.setOnKeyTyped(event -> {
            if (txtRutProv.getText().length() != 10)
                lblVRutProv.setText("Error, deben haber 10 caracteres");
            else
                lblVRutProv.setText("");
        });

        Label lblNombreProv = new Label("Nombre");
        TextField txtNombreProv = new TextField();

        Label lblTelProv = new Label("Telefono");
        TextField txtTelProv = new TextField();
        Label lblVTelProv = new Label();
        txtTelProv.setOnKeyTyped(event -> {
            if (txtTelProv.getText().length() != 9)
                lblVTelProv.setText("Error, deben haber 9 numeros");
            else
                lblVTelProv.setText("");
        });

        Button btnAgregarProv = new Button("Agregar Proveedor");
        btnAgregarProv.setOnAction(event -> {
            if (!lblVRutProv.getText().isEmpty() || !lblVTelProv.getText().isEmpty()
            || txtRutProv.getText().isEmpty() || txtNombreProv.getText().isEmpty()
            || txtTelProv.getText().isEmpty()){
                new Alert(Alert.AlertType.WARNING, "Revisa que los datos esten rellenados").show();
                return;
            }
            Proveedor nuevoP = new Proveedor(txtRutProv.getText(), txtNombreProv.getText(), txtTelProv.getText());
            if (provRepo.guardar(nuevoP)){
                listaProveedores.setAll(provRepo.listarTodos());
                txtRutProv.setText("");
                txtNombreProv.setText("");
                txtTelProv.setText("");
            }else {
                new Alert(Alert.AlertType.WARNING, "No se pudo guardar el proveedor").show();
            }
        });

        VBox boxFormProv = new VBox(5,
                lblTituloProv,
                lblRutProv,
                txtRutProv,
                lblVRutProv,
                lblNombreProv,
                txtNombreProv,
                lblTelProv,
                txtTelProv,
                lblVTelProv,
                btnAgregarProv
        );
        boxFormProv.setPadding(new Insets(10));

        HBox boxBotones = new HBox(10, btnAgregar, btnUpdate, btnDelete);

        VBox container = new VBox(10, tabla, boxBotones);
        container.setPadding(new Insets(15));

        HBox root = new HBox(15, container, boxForm, boxFormProv);

        Scene scene = new Scene(root, 1280, 860);
        stage.setTitle("HoopsTraining Pro");
        stage.setScene(scene);
        stage.show();
    }
}
