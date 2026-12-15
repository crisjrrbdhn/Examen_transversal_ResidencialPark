module com.residencialpark.residencialpark {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens com.residencialpark.residencialpark to javafx.fxml;
    exports com.residencialpark.residencialpark;
}
