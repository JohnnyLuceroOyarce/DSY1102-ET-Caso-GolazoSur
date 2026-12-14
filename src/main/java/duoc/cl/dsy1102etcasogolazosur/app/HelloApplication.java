package duoc.cl.dsy1102etcasogolazosur.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/duoc/cl/dsy1102etcasogolazosur/hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1230, 570);
        stage.setTitle("Registro de Arriendos de canchas GolazoSur");
        stage.setScene(scene);
        stage.show();
    }
}
