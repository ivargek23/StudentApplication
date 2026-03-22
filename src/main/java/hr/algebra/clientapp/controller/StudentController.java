package hr.algebra.clientapp.controller;

import hr.algebra.clientapp.model.Student;
import hr.algebra.clientapp.services.HTTPClientService;
import hr.algebra.clientapp.services.HTTPClientServiceImpl;
import hr.algebra.clientapp.utils.MessageUtils;
import hr.algebra.clientapp.utils.SceneUtils;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class StudentController implements Initializable {
    private final HTTPClientService service = new HTTPClientServiceImpl();
    @FXML private Label errorLabel;
    @FXML private Button btnAdd;
    @FXML private Button btnUpdate;
    @FXML private Button btnDelete;
    @FXML private TableView<Student> studentsTable;
    @FXML private TableColumn<Student, Long> id;
    @FXML private TableColumn<Student, String> name;
    @FXML private TableColumn<Student, Integer> age;
    @FXML private TableColumn<Student, String> email;
    @FXML private Button btnFetch;
    @FXML private ProgressBar progressBar;
    @FXML private Label lblLoading;
    @FXML private MenuItem miChangeTheme;
    @FXML private MenuItem miClose;
    @FXML private MenuBar mbContainer;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setCellValuesInStudentsTable();
        setupTableSelection();
        loadStudentsAsync();
    }

    private void setCellValuesInStudentsTable() {
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        age.setCellValueFactory(new PropertyValueFactory<>("age"));
        email.setCellValueFactory(new PropertyValueFactory<>("email"));
    }

    private void setupTableSelection() {
        studentsTable.setEditable(true);
        studentsTable.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        btnUpdate.setDisable(true);
        btnDelete.setDisable(true);

        studentsTable
                .getSelectionModel()
                .selectedItemProperty()
                .addListener((observableValue, oldValue, newValue) -> {
                    boolean isSelected = newValue != null;
                    btnUpdate.setDisable(!isSelected);
                    btnDelete.setDisable(!isSelected);
                });
    }

    private void loadStudentsAsync() {
        showLoadingAnimation(true);
        Task<List<Student>> fetchStudentsTask = new Task<>() {
            @Override
            protected List<Student> call() throws Exception {
                Thread.sleep(2000);
                return service.getALlStudents();
            }
        };

        fetchStudentsTask.setOnSucceeded(event -> {
            studentsTable.setItems(
                    FXCollections.observableArrayList(fetchStudentsTask.getValue())
            );
            studentsTable.getSelectionModel().clearSelection();

            if (!studentsTable.getItems().isEmpty()) {
                studentsTable.getSelectionModel().selectLast();
                studentsTable.scrollTo(studentsTable.getItems().size() - 1);
            }
            showLoadingAnimation(false);
        });

        fetchStudentsTask.setOnFailed(event -> {
            Throwable throwable = fetchStudentsTask.getException();
            String message = throwable != null ? throwable.getMessage() : "Unknown error occurred";
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Error", message);
            showLoadingAnimation(false);
        });
        new Thread(fetchStudentsTask).start();
    }

    private void showLoadingAnimation(boolean loading) {
        btnFetch.setDisable(loading);
        progressBar.setVisible(loading);
        lblLoading.setVisible(loading);
        if (loading) {
            progressBar.setProgress(ProgressIndicator.INDETERMINATE_PROGRESS);
        }
    }

    @FXML
    public void onBtnFetchClick(ActionEvent actionEvent) {
        studentsTable.getItems().clear();
        loadStudentsAsync();
    }

    @FXML
    protected void onAddStudentButtonClick() throws IOException {
        AddStudentController controller = SceneUtils.setModalScene("/hr/algebra/clientapp/views/add-student.fxml", 600, 400, "Add Student", studentsTable.getScene().getWindow());

        controller.setOnSuccess(this::loadStudentsAsync);
    }

    @FXML
    public void onBtnUpdateClick(ActionEvent actionEvent) throws IOException {
        Student selectedStudent = studentsTable.getSelectionModel().getSelectedItem();
        if (selectedStudent == null) return;

        UpdateStudentController controller = SceneUtils.setModalScene("/hr/algebra/clientapp/views/update-student-view.fxml", 600, 400, "Update Student", btnUpdate.getScene().getWindow());
        controller.setStudent(selectedStudent);
        controller.setOnSuccess(this::loadStudentsAsync);
    }

    @FXML
    public void deleteStudent(ActionEvent actionEvent) {
        Student selectedStudent = studentsTable.getSelectionModel().getSelectedItem();
        if (selectedStudent == null) return;

        boolean ok = MessageUtils.showAlert(Alert.AlertType.CONFIRMATION, "Delete student", "Are you sure you want to delete this student?");
        if (!ok) return;
        Task<Void> deleteStudentTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                service.deleteStudent(selectedStudent.getId());
                return null;
            }
        };
        deleteStudentTask.setOnSucceeded(event -> {
            MessageUtils.showAlert(Alert.AlertType.INFORMATION, "Delete Student", "Student deleted successfully");

            loadStudentsAsync();
        });

        deleteStudentTask.setOnFailed(event -> {
            Throwable throwable = deleteStudentTask.getException();
            String message = throwable != null ? throwable.getMessage() : "Unknown error occurred";
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Delete Student", message);
        });
        new Thread(deleteStudentTask).start();
    }

    @FXML
    public void onAboutMenuItemClick(ActionEvent actionEvent) {
        MessageUtils.showAlert(Alert.AlertType.INFORMATION, "About", "This is a simple CRUD application about students");
    }

    public void miCloseClick(ActionEvent actionEvent) {
        System.exit(0);
    }

    @FXML
    public void miChangeThemeClick(ActionEvent actionEvent) {
        Scene scene = studentsTable.getScene();
        scene.getStylesheets().add(getClass().getResource("/hr/algebra/clientapp/style/dark-theme.css").toExternalForm());
    }
}
