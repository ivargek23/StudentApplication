package hr.algebra.clientapp.utils;

import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableView;

public class ViewUtils {
    private ViewUtils() {}

    public static void setupTableSelection(TableView<?> tableView) {
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.getSelectionModel().selectLast();
    }
}
