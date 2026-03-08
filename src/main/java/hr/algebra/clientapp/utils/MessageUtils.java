package hr.algebra.clientapp.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class MessageUtils {
    private MessageUtils() {}


    public static boolean showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
        return alert.getResult() == ButtonType.OK;
    }
}
