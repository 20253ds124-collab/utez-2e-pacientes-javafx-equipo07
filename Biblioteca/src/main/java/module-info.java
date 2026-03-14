module com.example.biblioteca {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.biblioteca to javafx.fxml;
    opens com.example.biblioteca.controllers to javafx.fxml;
    opens com.example.biblioteca.services to javafx.fxml;
    opens com.example.biblioteca.repositories to javafx.fxml;


    exports com.example.biblioteca;
    exports com.example.biblioteca.controllers;
    exports com.example.biblioteca.repositories;
    exports com.example.biblioteca.services;

}