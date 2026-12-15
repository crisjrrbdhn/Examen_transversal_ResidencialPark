package com.residencialpark.residencialpark.views;

import com.residencialpark.residencialpark.Controller.DatabaseConnection;
import com.residencialpark.residencialpark.Model.Residente;
import com.residencialpark.residencialpark.Model.Vehiculo;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ContratarEstacionamiento {
    public void PantallaContratar(Stage stage, Residente residente, Vehiculo vehiculo) {
        VBox vbPrincipal = new VBox(12);
        vbPrincipal.setPadding(new Insets(35));

        Label lblTitulo = new Label("Contratar estacionamiento");
        lblTitulo.setFont(new Font("Arial", 25));

        Label lblInfo = new Label("Para registrar este vehículo debe contratar un estacionamiento adicional.");
        lblInfo.setWrapText(true);
        lblInfo.setMaxWidth(400);

        // calcularTarifa() es distinto según el tipo de vehículo (polimorfismo)
        int tarifa = vehiculo.calcularTarifa();

        Label lblTipo = new Label("Tipo de vehículo: " + vehiculo.getTipo());
        Label lblPatente = new Label("Patente: " + vehiculo.getPatente());
        Label lblMarcaModelo = new Label("Marca y modelo: " + vehiculo.getMarca() + " " + vehiculo.getModelo());
        Label lblTarifa = new Label("Tarifa mensual adicional: $" + tarifa);
        Label lblCupos = new Label();

        Label lblTotal = new Label("Total a pagar: $" + tarifa);
        lblTotal.setFont(new Font("Arial", 20));

        Label lblMensaje = new Label();
        lblMensaje.setWrapText(true);
        lblMensaje.setMaxWidth(400);

        Button btnConfirmar = new Button("Confirmar contratación");
        Button btnVolver = new Button("Cancelar y volver");

        // Se muestran los cupos disponibles antes de confirmar
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "SELECT CUPOS_DISPONIBLES FROM ESTACIONAMIENTO WHERE ID_ESTACIONAMIENTO = 1";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            rs.next();
            int cupos = rs.getInt("cupos_disponibles");
            lblCupos.setText("Cupos disponibles: " + cupos);
            if (cupos <= 0) {
                btnConfirmar.setDisable(true);
                lblMensaje.setText("No hay cupos disponibles, no se puede contratar.");
            }
        } catch (Exception e) {
            lblMensaje.setText(e.getMessage());
        }

        btnConfirmar.setOnAction(
                event -> {
                    try (Connection con = DatabaseConnection.getConnection()) {
                        // 1. Verificar que haya cupos
                        String sql = "SELECT CUPOS_DISPONIBLES FROM ESTACIONAMIENTO WHERE ID_ESTACIONAMIENTO = 1";
                        PreparedStatement pst = con.prepareStatement(sql);
                        ResultSet rs = pst.executeQuery();
                        rs.next();
                        int cupos = rs.getInt("cupos_disponibles");

                        if (cupos <= 0) {
                            btnConfirmar.setDisable(true);
                            lblCupos.setText("Cupos disponibles: 0");
                            lblMensaje.setText("No hay cupos disponibles, no se puede contratar.");
                        } else {
                            // 2. Registrar el vehículo con el costo pagado
                            sql = "INSERT INTO VEHICULO(ID_RESIDENTE, TIPO, PATENTE, MARCA, MODELO, COLOR, DATO_ESPECIFICO, COSTO) VALUES (?,?,?,?,?,?,?,?)";
                            pst = con.prepareStatement(sql);
                            pst.setInt(1, residente.getId());
                            pst.setString(2, vehiculo.getTipo());
                            pst.setString(3, vehiculo.getPatente());
                            pst.setString(4, vehiculo.getMarca());
                            pst.setString(5, vehiculo.getModelo());
                            pst.setString(6, vehiculo.getColor());
                            pst.setInt(7, vehiculo.getDatoEspecifico());
                            pst.setInt(8, tarifa);
                            pst.executeUpdate();

                            // 3. Descontar un cupo (descuento de stock)
                            sql = "UPDATE ESTACIONAMIENTO SET CUPOS_DISPONIBLES = CUPOS_DISPONIBLES - 1 WHERE ID_ESTACIONAMIENTO = 1";
                            pst = con.prepareStatement(sql);
                            pst.executeUpdate();

                            // 4. Guardar la contratación
                            sql = "INSERT INTO CONTRATACION(ID_RESIDENTE, PATENTE, TIPO, MONTO) VALUES (?,?,?,?)";
                            pst = con.prepareStatement(sql);
                            pst.setInt(1, residente.getId());
                            pst.setString(2, vehiculo.getPatente());
                            pst.setString(3, vehiculo.getTipo());
                            pst.setInt(4, tarifa);
                            pst.executeUpdate();

                            lblCupos.setText("Cupos disponibles: " + (cupos - 1));
                            lblMensaje.setText("Contratación confirmada. Total pagado: $" + tarifa + ". Vehículo registrado correctamente.");
                            btnConfirmar.setDisable(true);
                            btnVolver.setText("Volver a mis vehículos");
                        }
                    } catch (Exception e) {
                        lblMensaje.setText(e.getMessage());
                    }
                }
        );

        btnVolver.setOnAction(
                event -> {
                    GestionVehiculos gestionVehiculos = new GestionVehiculos();
                    gestionVehiculos.PantallaVehiculos(stage, residente);
                }
        );

        HBox hbBotones = new HBox(10);
        hbBotones.getChildren().addAll(btnConfirmar, btnVolver);

        vbPrincipal.getChildren().addAll(
                lblTitulo,
                lblInfo,
                lblTipo,
                lblPatente,
                lblMarcaModelo,
                lblTarifa,
                lblCupos,
                lblTotal,
                hbBotones,
                lblMensaje);

        Scene scene = new Scene(vbPrincipal, 500, 520);
        stage.setScene(scene);
        stage.setTitle("ResidencialPark - Contratar estacionamiento");
        stage.show();
    }
}
