module proyectos.proyecto19 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens proyectos.proyecto19 to javafx.fxml;
    exports proyectos.proyecto19;
    exports proyectos.proyecto19.controlador;
    exports proyectos.proyecto19.modelo;
    exports proyectos.proyecto19.dao;
    opens proyectos.proyecto19.modelo to javafx.base;
    opens proyectos.proyecto19.controlador to javafx.fxml;
}