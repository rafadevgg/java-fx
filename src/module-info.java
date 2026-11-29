module java.fx {
    requires javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;
    opens app.basico;
    opens app.layout;
    opens app.fxml;
}