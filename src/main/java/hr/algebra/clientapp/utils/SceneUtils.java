package hr.algebra.clientapp.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class SceneUtils {
    private SceneUtils() {}


    public static void setScene(String viewUrl, int width, int height, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneUtils.class.getResource(viewUrl));
        Scene scene = new Scene(loader.load(), width, height);
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

    public static <T> T setModalScene(String viewUrl, int width, int height, String title, Window window) throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneUtils.class.getResource(viewUrl));
        Scene scene = new Scene(loader.load(), width, height);
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(scene);
        stage.initOwner(window);
        stage.initModality(Modality.WINDOW_MODAL);
        stage.show();
        return loader.getController();
    }
}
