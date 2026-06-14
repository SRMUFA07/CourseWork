module org.example.coursework {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens org.example.coursework.controller to javafx.fxml;
    exports org.example.coursework;
    exports org.example.coursework.controller;
    exports org.example.coursework.dao;
    exports org.example.coursework.database;
    exports org.example.coursework.model;
    exports org.example.coursework.service;
}
