package proyectos.proyecto19;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/proyectos/proyecto19/vista/paciente.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 970, 740);
        stage.setTitle("SISTEMA PACIENTES QUITO");
        stage.setScene(scene);
        stage.show();
    }
}
