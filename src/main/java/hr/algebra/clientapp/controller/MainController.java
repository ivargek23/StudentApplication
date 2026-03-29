package hr.algebra.clientapp.controller;

import hr.algebra.clientapp.utils.MessageUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TabPane;

public class MainController {
    @FXML
    private MenuItem miChangeTheme;
    @FXML private MenuItem miClose;
    @FXML private MenuBar mbContainer;
    @FXML private MenuItem miAbout;
    @FXML private TabPane tpContainer;
    public void miCloseClick(ActionEvent actionEvent) {
        System.exit(0);
    }

    public void miChangeThemeClick(ActionEvent actionEvent) {
        Scene scene = tpContainer.getScene();
        scene.getStylesheets().add(getClass().getResource("/hr/algebra/clientapp/style/dark-theme.css").toExternalForm());
    }

    public void onAboutMenuItemClick(ActionEvent actionEvent) {
        MessageUtils.showAlert(Alert.AlertType.INFORMATION, "About", "This is a simple CRUD application about students");
    }
}
