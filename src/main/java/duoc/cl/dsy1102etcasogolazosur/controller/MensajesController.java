package duoc.cl.dsy1102etcasogolazosur.controller;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class MensajesController {

    public void mostrarInfo(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensaje, ButtonType.OK);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    public void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensaje, ButtonType.OK);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    public boolean confirmar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje, ButtonType.YES, ButtonType.NO);
        alerta.setHeaderText(null);
        ButtonType yesButton = new ButtonType("Si");
        ButtonType noButton = new ButtonType("No");
        alerta.getButtonTypes().setAll(yesButton, noButton);
        return alerta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }
}
