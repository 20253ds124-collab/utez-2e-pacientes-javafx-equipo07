module com.example.biblioteca {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.biblioteca to javafx.fxml;
    exports com.example.biblioteca;
}