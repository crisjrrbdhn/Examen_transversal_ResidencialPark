package com.residencialpark.residencialpark.views;

import com.residencialpark.residencialpark.Controller.DatabaseConnection;
import com.residencialpark.residencialpark.Model.Auto;
import com.residencialpark.residencialpark.Model.Camioneta;
import com.residencialpark.residencialpark.Model.Motocicleta;
import com.residencialpark.residencialpark.Model.Residente;
import com.residencialpark.residencialpark.Model.Vehiculo;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GestionVehiculos {
    public void PantallaVehiculos(Stage stage, Residente residente) {
        VBox vbFormulario = new VBox(7);
        vbFormulario.setPadding(new Insets(20));
        HBox hbPrincipal = new HBox();

        ObservableList<Vehiculo> listaVehiculos = FXCollections.observableArrayList();

        Label lblTitulo = new Label("Mi informacion");
        lblTitulo.setFont(new Font("Arial", 25));

        Label lblTituloForm = new Label("Agregar vehiculo");
        lblTituloForm.setFont(new Font("Arial", 25));

        Label lblVerLista = new Label("Lista de vehiculos");
        lblVerLista.setFont(new Font("Arial", 18));

        Label lblResidente = new Label("Residente: " + residente.getNombre() + " - Depto " + residente.getDepartamento());
        Label lblReglas = new Label("El primer vehiculo es gratis, el segundo y el tercero requieren contratar estacionamiento, son maximo 3 vehículos.");
        Label lblCantidad = new Label();
        Label lblCupos = new Label();

        Label lblId = new Label("ID");
        TextField txtId = new TextField();
        VBox vbId = new VBox(3);
        vbId.getChildren().addAll(lblId, txtId);
        txtId.setDisable(true);

        Label lblTipo = new Label("Seleccione el tipo de vehículo");
        ComboBox<String> cbTipo = new ComboBox<>();
        cbTipo.getItems().addAll("Auto", "Motocicleta", "Camioneta");
        cbTipo.setPromptText("Seleccione tipo");
        VBox vbTipo = new VBox(3);
        vbTipo.getChildren().addAll(lblTipo, cbTipo);

        Label lblPatente = new Label("Ingrese la patente");
        TextField txtPatente = new TextField();
        VBox vbPatente = new VBox(3);
        vbPatente.getChildren().addAll(lblPatente, txtPatente);

        Label lblMarca = new Label("Ingrese la marca");
        TextField txtMarca = new TextField();
        VBox vbMarca = new VBox(3);
        vbMarca.getChildren().addAll(lblMarca, txtMarca);

        Label lblModelo = new Label("Ingrese el modelo");
        TextField txtModelo = new TextField();
        VBox vbModelo = new VBox(3);
        vbModelo.getChildren().addAll(lblModelo, txtModelo);

        Label lblColor = new Label("Ingrese el color");
        TextField txtColor = new TextField();
        VBox vbColor = new VBox(3);
        vbColor.getChildren().addAll(lblColor, txtColor);

        Label lblPuertas = new Label("Número de puertas (Auto)");
        TextField txtPuertas = new TextField();
        VBox vbPuertas = new VBox(3);
        vbPuertas.getChildren().addAll(lblPuertas, txtPuertas);
        txtPuertas.setDisable(true);

        Label lblCilindrada = new Label("Cilindrada en cc (Motocicleta)");
        TextField txtCilindrada = new TextField();
        VBox vbCilindrada = new VBox(3);
        vbCilindrada.getChildren().addAll(lblCilindrada, txtCilindrada);
        txtCilindrada.setDisable(true);

        Label lblCarga = new Label("Capacidad de carga en kg (Camioneta)");
        TextField txtCarga = new TextField();
        VBox vbCarga = new VBox(3);
        vbCarga.getChildren().addAll(lblCarga, txtCarga);
        txtCarga.setDisable(true);

        Button btnAgregar = new Button("Agregar vehículo");
        Button btnLimpiar = new Button("Limpiar formulario");
        Button btnActualizar = new Button("Modificar vehículo");
        Button btnEliminar = new Button("Eliminar vehículo");
        Button btnMostrar = new Button("Mostrar datos");

        Label lblValConex = new Label();
        lblValConex.setWrapText(true);
        lblValConex.setMaxWidth(250);


        cbTipo.setOnAction(
                event -> {
                    String tipo = cbTipo.getValue();
                    txtPuertas.setText("");
                    txtCilindrada.setText("");
                    txtCarga.setText("");
                    txtPuertas.setDisable(true);
                    txtCilindrada.setDisable(true);
                    txtCarga.setDisable(true);
                    if (tipo != null) {
                        if (tipo.equals("Auto")) {
                            txtPuertas.setDisable(false);
                        } else if (tipo.equals("Motocicleta")) {
                            txtCilindrada.setDisable(false);
                        } else {
                            txtCarga.setDisable(false);
                        }
                    }
                }
        );

        TableView<Vehiculo> tbVehiculos = new TableView<>();
        tbVehiculos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tbVehiculos.setPrefWidth(800);
        tbVehiculos.setItems(listaVehiculos);

        TableColumn<Vehiculo, Integer> colID = new TableColumn<>("ID");
        colID.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));

        TableColumn<Vehiculo, String> colTipo = new TableColumn<>("TIPO");
        colTipo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getTipo()));

        TableColumn<Vehiculo, String> colPatente = new TableColumn<>("PATENTE");
        colPatente.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPatente()));

        TableColumn<Vehiculo, String> colMarca = new TableColumn<>("MARCA");
        colMarca.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getMarca()));

        TableColumn<Vehiculo, String> colModelo = new TableColumn<>("MODELO");
        colModelo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getModelo()));

        TableColumn<Vehiculo, String> colColor = new TableColumn<>("COLOR");
        colColor.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getColor()));

        TableColumn<Vehiculo, String> colDetalle = new TableColumn<>("DETALLE");
        colDetalle.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDetalle()));

        TableColumn<Vehiculo, Integer> colCosto = new TableColumn<>("COSTO PAGADO");
        colCosto.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCostoPagado()));

        tbVehiculos.getColumns().addAll(colID, colTipo, colPatente, colMarca, colModelo, colColor, colDetalle, colCosto);

        // MOSTRAR
        btnMostrar.setOnAction(
                event -> {
                    try (Connection con = DatabaseConnection.getConnection()) {
                        String sql;
                        PreparedStatement pst;
                        ResultSet rs;

                        sql = "SELECT * FROM VEHICULO WHERE ID_RESIDENTE = ?";
                        pst = con.prepareStatement(sql);
                        pst.setInt(1, residente.getId());
                        rs = pst.executeQuery();
                        listaVehiculos.clear();
                        while (rs.next()) {
                            Vehiculo vehiculoLista;
                            if (rs.getString("tipo").equals("Auto")) {
                                vehiculoLista = new Auto(
                                        rs.getString("patente"),
                                        rs.getString("marca"),
                                        rs.getString("modelo"),
                                        rs.getString("color"),
                                        rs.getInt("dato_especifico")
                                );
                            } else if (rs.getString("tipo").equals("Motocicleta")) {
                                vehiculoLista = new Motocicleta(
                                        rs.getString("patente"),
                                        rs.getString("marca"),
                                        rs.getString("modelo"),
                                        rs.getString("color"),
                                        rs.getInt("dato_especifico")
                                );
                            } else {
                                vehiculoLista = new Camioneta(
                                        rs.getString("patente"),
                                        rs.getString("marca"),
                                        rs.getString("modelo"),
                                        rs.getString("color"),
                                        rs.getInt("dato_especifico")
                                );
                            }
                            vehiculoLista.setId(rs.getInt("id_vehiculo"));
                            vehiculoLista.setCostoPagado(rs.getInt("costo"));
                            listaVehiculos.add(vehiculoLista);
                        }
                        lblCantidad.setText("Vehículos registrados: " + listaVehiculos.size() + " de 3");

                        sql = "SELECT CUPOS_DISPONIBLES FROM ESTACIONAMIENTO WHERE ID_ESTACIONAMIENTO = 1";
                        pst = con.prepareStatement(sql);
                        rs = pst.executeQuery();
                        rs.next();
                        lblCupos.setText("Cupos disponibles en el condominio: " + rs.getInt("cupos_disponibles"));
                        lblValConex.setText("Vehículos existentes");
                    } catch (Exception e) {
                        lblValConex.setText(e.getMessage());
                    }
                }
        );


        tbVehiculos.setOnMouseClicked(
                event -> {
                    Vehiculo vehiculo = tbVehiculos.getSelectionModel().getSelectedItem();
                    if (vehiculo != null) {
                        txtId.setText(String.valueOf(vehiculo.getId()));
                        cbTipo.setValue(vehiculo.getTipo());
                        cbTipo.setDisable(true);
                        txtPatente.setText(vehiculo.getPatente());
                        txtMarca.setText(vehiculo.getMarca());
                        txtModelo.setText(vehiculo.getModelo());
                        txtColor.setText(vehiculo.getColor());
                        if (vehiculo.getTipo().equals("Auto")) {
                            txtPuertas.setText(String.valueOf(vehiculo.getDatoEspecifico()));
                        } else if (vehiculo.getTipo().equals("Motocicleta")) {
                            txtCilindrada.setText(String.valueOf(vehiculo.getDatoEspecifico()));
                        } else {
                            txtCarga.setText(String.valueOf(vehiculo.getDatoEspecifico()));
                        }
                    }
                }
        );

        // LIMPIAR
        btnLimpiar.setOnAction(
                event -> {
                    txtId.setText("");
                    cbTipo.setValue(null);
                    cbTipo.setDisable(false);
                    txtPatente.setText("");
                    txtMarca.setText("");
                    txtModelo.setText("");
                    txtColor.setText("");
                    tbVehiculos.getSelectionModel().clearSelection();
                    lblValConex.setText("");
                }
        );

        // AGREGAR
        btnAgregar.setOnAction(
                event -> {
                    try (Connection con = DatabaseConnection.getConnection()) {
                        if (!txtId.getText().isEmpty()) {
                            lblValConex.setText("Presione 'Limpiar formulario' para agregar un vehículo nuevo");
                        } else if (cbTipo.getValue() == null) {
                            lblValConex.setText("Seleccione el tipo de vehiculo");
                        } else {
                            String sql = "SELECT COUNT(*) FROM VEHICULO WHERE ID_RESIDENTE = ?";
                            PreparedStatement pst = con.prepareStatement(sql);
                            pst.setInt(1, residente.getId());
                            ResultSet rs = pst.executeQuery();
                            rs.next();
                            int cantidad = rs.getInt(1);

                            if (cantidad >= 3) {
                                lblValConex.setText("Ya tiene el máximo de 3 vehículos registrados");
                            } else {
                                //Segun lo elegido en el combobox
                                Vehiculo vehiculo;
                                if (cbTipo.getValue().equals("Auto")) {
                                    vehiculo = new Auto(
                                            txtPatente.getText(),
                                            txtMarca.getText(),
                                            txtModelo.getText(),
                                            txtColor.getText(),
                                            Integer.parseInt(txtPuertas.getText().trim())
                                    );
                                } else if (cbTipo.getValue().equals("Motocicleta")) {
                                    vehiculo = new Motocicleta(
                                            txtPatente.getText(),
                                            txtMarca.getText(),
                                            txtModelo.getText(),
                                            txtColor.getText(),
                                            Integer.parseInt(txtCilindrada.getText().trim())
                                    );
                                } else {
                                    vehiculo = new Camioneta(
                                            txtPatente.getText(),
                                            txtMarca.getText(),
                                            txtModelo.getText(),
                                            txtColor.getText(),
                                            Integer.parseInt(txtCarga.getText().trim())
                                    );
                                }

                                if (cantidad == 0) {
                                    // Primer vehículo: gratis, se registra directo
                                    sql = "INSERT INTO VEHICULO(ID_RESIDENTE, TIPO, PATENTE, MARCA, MODELO, COLOR, DATO_ESPECIFICO, COSTO) VALUES (?,?,?,?,?,?,?,?)";
                                    pst = con.prepareStatement(sql);
                                    pst.setInt(1, residente.getId());
                                    pst.setString(2, vehiculo.getTipo());
                                    pst.setString(3, vehiculo.getPatente());
                                    pst.setString(4, vehiculo.getMarca());
                                    pst.setString(5, vehiculo.getModelo());
                                    pst.setString(6, vehiculo.getColor());
                                    pst.setInt(7, vehiculo.getDatoEspecifico());
                                    pst.setInt(8, 0);
                                    pst.executeUpdate();
                                    lblValConex.setText("Primer vehículo registrado gratis");

                                    txtId.setText("");
                                    cbTipo.setValue(null);
                                    cbTipo.setDisable(false);
                                    txtPatente.setText("");
                                    txtMarca.setText("");
                                    txtModelo.setText("");
                                    txtColor.setText("");
                                    sql = "SELECT * FROM VEHICULO WHERE ID_RESIDENTE = ?";
                                    pst = con.prepareStatement(sql);
                                    pst.setInt(1, residente.getId());
                                    rs = pst.executeQuery();
                                    listaVehiculos.clear();
                                    while (rs.next()) {
                                        Vehiculo vehiculoLista;
                                        if (rs.getString("tipo").equals("Auto")) {
                                            vehiculoLista = new Auto(
                                                    rs.getString("patente"),
                                                    rs.getString("marca"),
                                                    rs.getString("modelo"),
                                                    rs.getString("color"),
                                                    rs.getInt("dato_especifico")
                                            );
                                        } else if (rs.getString("tipo").equals("Motocicleta")) {
                                            vehiculoLista = new Motocicleta(
                                                    rs.getString("patente"),
                                                    rs.getString("marca"),
                                                    rs.getString("modelo"),
                                                    rs.getString("color"),
                                                    rs.getInt("dato_especifico")
                                            );
                                        } else {
                                            vehiculoLista = new Camioneta(
                                                    rs.getString("patente"),
                                                    rs.getString("marca"),
                                                    rs.getString("modelo"),
                                                    rs.getString("color"),
                                                    rs.getInt("dato_especifico")
                                            );
                                        }
                                        vehiculoLista.setId(rs.getInt("id_vehiculo"));
                                        vehiculoLista.setCostoPagado(rs.getInt("costo"));
                                        listaVehiculos.add(vehiculoLista);
                                    }
                                    lblCantidad.setText("Vehículos registrados: " + listaVehiculos.size() + " de 3");

                                    sql = "SELECT CUPOS_DISPONIBLES FROM ESTACIONAMIENTO WHERE ID_ESTACIONAMIENTO = 1";
                                    pst = con.prepareStatement(sql);
                                    rs = pst.executeQuery();
                                    rs.next();
                                    lblCupos.setText("Cupos disponibles en el condominio: " + rs.getInt("cupos_disponibles"));
                                } else {
                                    // Segundo o tercer vehículo: hay que contratar estacionamiento
                                    ContratarEstacionamiento contratar = new ContratarEstacionamiento();
                                    contratar.PantallaContratar(stage, residente, vehiculo);
                                }
                            }
                        }
                    } catch (NumberFormatException e) {
                        lblValConex.setText("Ingrese un número válido en el dato propio del vehículo");
                    } catch (Exception e) {
                        lblValConex.setText(e.getMessage());
                    }
                }
        );

        // actualizar los vehiculos
        btnActualizar.setOnAction(
                event -> {
                    try (Connection con = DatabaseConnection.getConnection()) {
                        if (txtId.getText().isEmpty()) {
                            lblValConex.setText("Seleccione un vehículo de la tabla");
                        } else {
                            // Se crea el objeto para validar los datos con las reglas del modelo
                            Vehiculo vehiculo;
                            if (cbTipo.getValue().equals("Auto")) {
                                vehiculo = new Auto(
                                        txtPatente.getText(),
                                        txtMarca.getText(),
                                        txtModelo.getText(),
                                        txtColor.getText(),
                                        Integer.parseInt(txtPuertas.getText().trim())
                                );
                            } else if (cbTipo.getValue().equals("Motocicleta")) {
                                vehiculo = new Motocicleta(
                                        txtPatente.getText(),
                                        txtMarca.getText(),
                                        txtModelo.getText(),
                                        txtColor.getText(),
                                        Integer.parseInt(txtCilindrada.getText().trim())
                                );
                            } else {
                                vehiculo = new Camioneta(
                                        txtPatente.getText(),
                                        txtMarca.getText(),
                                        txtModelo.getText(),
                                        txtColor.getText(),
                                        Integer.parseInt(txtCarga.getText().trim())
                                );
                            }

                            String sql = "UPDATE VEHICULO SET PATENTE=?, MARCA=?, MODELO=?, COLOR=?, DATO_ESPECIFICO=? WHERE ID_VEHICULO=? AND ID_RESIDENTE=?";
                            PreparedStatement pst = con.prepareStatement(sql);
                            pst.setString(1, vehiculo.getPatente());
                            pst.setString(2, vehiculo.getMarca());
                            pst.setString(3, vehiculo.getModelo());
                            pst.setString(4, vehiculo.getColor());
                            pst.setInt(5, vehiculo.getDatoEspecifico());
                            pst.setString(6, txtId.getText());
                            pst.setInt(7, residente.getId());
                            pst.executeUpdate();
                            lblValConex.setText("Vehículo modificado correctamente");

                            txtId.setText("");
                            cbTipo.setValue(null); // al quedar vacío el ComboBox, se desactivan solos los campos del tipo
                            cbTipo.setDisable(false);
                            txtPatente.setText("");
                            txtMarca.setText("");
                            txtModelo.setText("");
                            txtColor.setText("");
                            tbVehiculos.getSelectionModel().clearSelection();

                            ResultSet rs;
                            sql = "SELECT * FROM VEHICULO WHERE ID_RESIDENTE = ?";
                            pst = con.prepareStatement(sql);
                            pst.setInt(1, residente.getId());
                            rs = pst.executeQuery();
                            listaVehiculos.clear();
                            while (rs.next()) {
                                Vehiculo vehiculoLista;
                                if (rs.getString("tipo").equals("Auto")) {
                                    vehiculoLista = new Auto(
                                            rs.getString("patente"),
                                            rs.getString("marca"),
                                            rs.getString("modelo"),
                                            rs.getString("color"),
                                            rs.getInt("dato_especifico")
                                    );
                                } else if (rs.getString("tipo").equals("Motocicleta")) {
                                    vehiculoLista = new Motocicleta(
                                            rs.getString("patente"),
                                            rs.getString("marca"),
                                            rs.getString("modelo"),
                                            rs.getString("color"),
                                            rs.getInt("dato_especifico")
                                    );
                                } else {
                                    vehiculoLista = new Camioneta(
                                            rs.getString("patente"),
                                            rs.getString("marca"),
                                            rs.getString("modelo"),
                                            rs.getString("color"),
                                            rs.getInt("dato_especifico")
                                    );
                                }
                                vehiculoLista.setId(rs.getInt("id_vehiculo"));
                                vehiculoLista.setCostoPagado(rs.getInt("costo"));
                                listaVehiculos.add(vehiculoLista);
                            }
                            lblCantidad.setText("Vehículos registrados: " + listaVehiculos.size() + " de 3");

                            sql = "SELECT CUPOS_DISPONIBLES FROM ESTACIONAMIENTO WHERE ID_ESTACIONAMIENTO = 1";
                            pst = con.prepareStatement(sql);
                            rs = pst.executeQuery();
                            rs.next();
                            lblCupos.setText("Cupos disponibles en el condominio: " + rs.getInt("cupos_disponibles"));
                        }
                    } catch (NumberFormatException e) {
                        lblValConex.setText("Ingrese un número válido en el dato propio del vehículo");
                    } catch (Exception e) {
                        lblValConex.setText(e.getMessage());
                    }
                }
        );

        // borrar (si el vehículo había pagado estacionamiento, se devuelve el cupo)
        btnEliminar.setOnAction(
                event -> {
                    try (Connection con = DatabaseConnection.getConnection()) {
                        Vehiculo seleccionado = tbVehiculos.getSelectionModel().getSelectedItem();
                        if (seleccionado == null) {
                            lblValConex.setText("Seleccione un vehículo de la tabla");
                        } else {
                            String sql = "DELETE FROM VEHICULO WHERE ID_VEHICULO = ? AND ID_RESIDENTE = ?";
                            PreparedStatement pst = con.prepareStatement(sql);
                            pst.setInt(1, seleccionado.getId());
                            pst.setInt(2, residente.getId());
                            pst.executeUpdate();

                            if (seleccionado.getCostoPagado() > 0) {
                                sql = "UPDATE ESTACIONAMIENTO SET CUPOS_DISPONIBLES = CUPOS_DISPONIBLES + 1 WHERE ID_ESTACIONAMIENTO = 1";
                                pst = con.prepareStatement(sql);
                                pst.executeUpdate();
                            }
                            lblValConex.setText("Vehículo eliminado correctamente");

                            txtId.setText("");
                            cbTipo.setValue(null);
                            cbTipo.setDisable(false);
                            txtPatente.setText("");
                            txtMarca.setText("");
                            txtModelo.setText("");
                            txtColor.setText("");
                            tbVehiculos.getSelectionModel().clearSelection();

                            ResultSet rs;
                            sql = "SELECT * FROM VEHICULO WHERE ID_RESIDENTE = ?";
                            pst = con.prepareStatement(sql);
                            pst.setInt(1, residente.getId());
                            rs = pst.executeQuery();
                            listaVehiculos.clear();
                            while (rs.next()) {
                                Vehiculo vehiculoLista;
                                if (rs.getString("tipo").equals("Auto")) {
                                    vehiculoLista = new Auto(
                                            rs.getString("patente"),
                                            rs.getString("marca"),
                                            rs.getString("modelo"),
                                            rs.getString("color"),
                                            rs.getInt("dato_especifico")
                                    );
                                } else if (rs.getString("tipo").equals("Motocicleta")) {
                                    vehiculoLista = new Motocicleta(
                                            rs.getString("patente"),
                                            rs.getString("marca"),
                                            rs.getString("modelo"),
                                            rs.getString("color"),
                                            rs.getInt("dato_especifico")
                                    );
                                } else {
                                    vehiculoLista = new Camioneta(
                                            rs.getString("patente"),
                                            rs.getString("marca"),
                                            rs.getString("modelo"),
                                            rs.getString("color"),
                                            rs.getInt("dato_especifico")
                                    );
                                }
                                vehiculoLista.setId(rs.getInt("id_vehiculo"));
                                vehiculoLista.setCostoPagado(rs.getInt("costo"));
                                listaVehiculos.add(vehiculoLista);
                            }
                            lblCantidad.setText("Vehículos registrados: " + listaVehiculos.size() + " de 3");

                            sql = "SELECT CUPOS_DISPONIBLES FROM ESTACIONAMIENTO WHERE ID_ESTACIONAMIENTO = 1";
                            pst = con.prepareStatement(sql);
                            rs = pst.executeQuery();
                            rs.next();
                            lblCupos.setText("Cupos disponibles en el condominio: " + rs.getInt("cupos_disponibles"));
                        }
                    } catch (Exception e) {
                        lblValConex.setText(e.getMessage());
                    }
                }
        );

        // Carga inicial de la tabla y de los cupos
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql;
            PreparedStatement pst;
            ResultSet rs;

            sql = "SELECT * FROM VEHICULO WHERE ID_RESIDENTE = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1, residente.getId());
            rs = pst.executeQuery();
            listaVehiculos.clear();
            while (rs.next()) {
                Vehiculo vehiculoLista;
                if (rs.getString("tipo").equals("Auto")) {
                    vehiculoLista = new Auto(
                            rs.getString("patente"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getString("color"),
                            rs.getInt("dato_especifico")
                    );
                } else if (rs.getString("tipo").equals("Motocicleta")) {
                    vehiculoLista = new Motocicleta(
                            rs.getString("patente"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getString("color"),
                            rs.getInt("dato_especifico")
                    );
                } else {
                    vehiculoLista = new Camioneta(
                            rs.getString("patente"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getString("color"),
                            rs.getInt("dato_especifico")
                    );
                }
                vehiculoLista.setId(rs.getInt("id_vehiculo"));
                vehiculoLista.setCostoPagado(rs.getInt("costo"));
                listaVehiculos.add(vehiculoLista);
            }
            lblCantidad.setText("Vehículos registrados: " + listaVehiculos.size() + " de 3");

            sql = "SELECT CUPOS_DISPONIBLES FROM ESTACIONAMIENTO WHERE ID_ESTACIONAMIENTO = 1";
            pst = con.prepareStatement(sql);
            rs = pst.executeQuery();
            rs.next();
            lblCupos.setText("Cupos disponibles en el condominio: " + rs.getInt("cupos_disponibles"));
        } catch (Exception e) {
            lblValConex.setText(e.getMessage());
        }

        HBox hbBotonesForm = new HBox(7);
        hbBotonesForm.getChildren().addAll(btnAgregar, btnLimpiar);

        HBox hbBotones = new HBox(7);
        hbBotones.getChildren().addAll(btnMostrar, btnActualizar, btnEliminar);

        VBox vbTablaBot = new VBox(10);
        vbTablaBot.setPadding(new Insets(20));
        vbTablaBot.getChildren().addAll(
                lblTitulo,
                lblResidente,
                lblReglas,
                lblCantidad,
                lblCupos,
                lblVerLista,
                tbVehiculos,
                hbBotones);

        vbFormulario.getChildren().addAll(
                lblTituloForm,
                vbId,
                vbTipo,
                vbPatente,
                vbMarca,
                vbModelo,
                vbColor,
                vbPuertas,
                vbCilindrada,
                vbCarga,
                hbBotonesForm,
                lblValConex);

        hbPrincipal.getChildren().addAll(vbFormulario, vbTablaBot);

        Scene scene = new Scene(hbPrincipal, 1100, 650);
        stage.setScene(scene);
        stage.setTitle("ResidencialPark - Gestion de vehiculos");
        stage.show();
    }
}
