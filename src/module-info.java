module java.fx {
    requires javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;

    opens app.basico;
    opens app.layout;
    opens app.fxml;
}