package hr.algebra.clientapp.controller;

import hr.algebra.clientapp.utils.SceneUtils;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class WelcomeController {
    @FXML public Image ivImg;
    @FXML
    private Label welcomeText;

    @FXML
    private VBox welcome_page;

    @FXML
    private Button btnContinue;
    @FXML
    ImageView ivWorkspace;

    @FXML
    protected void onHelloButtonClick() throws IOException {
        Stage currentStage = (Stage) btnContinue.getScene().getWindow();
        currentStage.close();
        SceneUtils.setScene("/hr/algebra/clientapp/views/main-view.fxml", 800, 700, "Main page");
    }
}
