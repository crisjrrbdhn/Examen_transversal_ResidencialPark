package com.residencialpark.residencialpark;

import com.residencialpark.residencialpark.Controller.DatabaseConnection;
import com.residencialpark.residencialpark.Model.Residente;
import com.residencialpark.residencialpark.views.GestionVehiculos;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        VBox vbPrincipal = new VBox(10);

        Label lblTitulo = new Label("Iniciar sesión");
        lblTitulo.setFont(new Font("Arial", 25));
        lblTitulo.setPadding(new Insets(0,0,0,50));

        Label lblValidacion = new Label();

        Label lblUsuario = new Label("Usuario");
        TextField txtUsuario = new TextField();
        VBox vbUsuario = new VBox(5);
        vbUsuario.getChildren().addAll(lblUsuario, txtUsuario);

        Label lblContraseña = new Label("Contraseña");
        PasswordField pswContraseña = new PasswordField();
        VBox vbContraseña = new VBox(5);
        vbContraseña.getChildren().addAll(lblContraseña, pswContraseña);

        Button btnIngresar = new Button("Ingresar");
        btnIngresar.setOnAction(
                event -> {
                    try (Connection con = DatabaseConnection.getConnection()) {
                        String sql = "SELECT * FROM RESIDENTE WHERE USUARIO = ? AND CLAVE = ?";
                        PreparedStatement pst = con.prepareStatement(sql);
                        pst.setString(1, txtUsuario.getText());
                        pst.setString(2, pswContraseña.getText());
                        ResultSet rs = pst.executeQuery();
                        if (rs.next()) {
                            Residente residente = new Residente(
                                    rs.getInt("id_residente"),
                                    rs.getString("nombre"),
                                    rs.getString("departamento")
                            );
                            GestionVehiculos gestionVehiculos = new GestionVehiculos();
                            gestionVehiculos.PantallaVehiculos(stage, residente);
                        } else {
                            txtUsuario.setText("");
                            pswContraseña.setText("");
                            lblValidacion.setText("Credenciales incorrectas");
                        }
                    } catch (Exception e) {
                        lblValidacion.setText(e.getMessage());
                    }
                }
        );

        Label lblValConex = new Label();
        try (Connection con = DatabaseConnection.getConnection()) {
            lblValConex.setText("Conectado con éxito a SQL");
        } catch (SQLException e) {
            lblValConex.setText(e.getMessage());
        }

        vbPrincipal.setPadding(new Insets(50));
        vbPrincipal.getChildren().addAll(lblTitulo, vbUsuario, vbContraseña, btnIngresar, lblValidacion, lblValConex);
        Scene scene = new Scene(vbPrincipal, 400, 520);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }
}
