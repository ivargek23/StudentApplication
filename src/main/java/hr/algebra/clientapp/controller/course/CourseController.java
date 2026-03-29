package hr.algebra.clientapp.controller.course;

import hr.algebra.clientapp.dto.CourseResponseDto;
import hr.algebra.clientapp.services.HTTPCourseClientService;
import hr.algebra.clientapp.services.HTTPCourseClientServiceImpl;
import hr.algebra.clientapp.utils.MessageUtils;
import hr.algebra.clientapp.utils.SceneUtils;
import hr.algebra.clientapp.utils.ViewUtils;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CourseController implements Initializable {
    private final HTTPCourseClientService service = new HTTPCourseClientServiceImpl();

    @FXML private MenuItem miChangeTheme;
    @FXML private MenuItem miClose;
    @FXML private TableView<CourseResponseDto> tvCourses;
    @FXML private Button btnUpdateCourse;
    @FXML private Button btnDeleteCourse;
    @FXML private Button btnSeeDetails;
    @FXML private Button btnCreateCourse;
    @FXML private MenuItem miAbout;
    @FXML private TableColumn<CourseResponseDto, String> code;
    @FXML private TableColumn<CourseResponseDto, String> name;
    @FXML private TableColumn<CourseResponseDto, Integer> credits;
    @FXML private TableColumn<CourseResponseDto, String> professor;
    @FXML private TableColumn<CourseResponseDto, String> semester;
    @FXML private TableColumn<CourseResponseDto, String> status;
    @FXML private ContextMenu cmCourses;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setCellValuesInCoursesTable();
        ViewUtils.setupTableSelection(tvCourses);
        tvCourses.getSelectionModel().selectLast();
        loadCoursesAsync();
        setContextMenu();
    }

    private void setContextMenu() {
        cmCourses.setStyle("-fx-background-color: #2b2b2b;");
        cmCourses.getItems().forEach(menuItem ->
                menuItem.setStyle("-fx-text-fill: white;"));
    }

    private void setCellValuesInCoursesTable() {
        code.setCellValueFactory(new PropertyValueFactory<>("code"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        credits.setCellValueFactory(new PropertyValueFactory<>("credits"));
        professor.setCellValueFactory(new PropertyValueFactory<>("professor"));
        semester.setCellValueFactory(new PropertyValueFactory<>("semester"));
        status.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadCoursesAsync() {
        Task<List<CourseResponseDto>> fetchCoursesTask = new Task<>() {

            @Override
            protected List<CourseResponseDto> call() throws Exception {
                return service.getAllCourses();
            }
        };

        fetchCoursesTask.setOnSucceeded(event -> {
            tvCourses.setItems(FXCollections.observableArrayList(fetchCoursesTask.getValue()));
            if (!tvCourses.getItems().isEmpty()) {
                tvCourses.getSelectionModel().selectLast();
            }
        });
        fetchCoursesTask.setOnFailed(event -> {
            Throwable throwable = fetchCoursesTask.getException();
            String message = throwable != null ? throwable.getMessage() : "Unknown error occurred";
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Error", message);
        });
        new Thread(fetchCoursesTask).start();
    }

    public void onAboutMenuItemClick(ActionEvent actionEvent) {
    }

    public void miChangeThemeClick(ActionEvent actionEvent) {
    }

    public void miCloseClick(ActionEvent actionEvent) {

    }

    public void onBtnSeeDetailsClick(ActionEvent actionEvent) throws IOException {
        CourseResponseDto selectedCourse = tvCourses.getSelectionModel().getSelectedItem();
        if (selectedCourse == null) return;

        CourseDetailsController controller = SceneUtils.setModalScene("/hr/algebra/clientapp/views/course-details.fxml", 700, 600, "Update course", btnSeeDetails.getScene().getWindow());
        controller.setCourse(selectedCourse);
        controller.setOnSuccess(this::loadCoursesAsync);

    }

    public void onBtnDeleteCourseClick(ActionEvent actionEvent) {
        CourseResponseDto selectedCourse = tvCourses.getSelectionModel().getSelectedItem();
        if (selectedCourse == null) return;
        boolean ok = MessageUtils.showAlert(Alert.AlertType.CONFIRMATION, "Delete course", "Are you sure you want to delete this course?");

        if (!ok) return;

        Task<Void> deleteCourseTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                service.deleteCourse(selectedCourse.getId());
                return null;
            }
        };
        deleteCourseTask.setOnSucceeded(event -> {
            MessageUtils.showAlert(Alert.AlertType.INFORMATION, "Delete course", "Course deleted successfully");
            loadCoursesAsync();
        });
        deleteCourseTask.setOnFailed(event -> {
            Throwable throwable = deleteCourseTask.getException();
            String message = throwable != null ? throwable.getMessage() : "Unknown error occurred";
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Delete course", message);
        });
        new Thread(deleteCourseTask).start();
    }

    public void onBtnUpdateCourseClick(ActionEvent actionEvent) throws IOException {
        CourseResponseDto selectedCourse = tvCourses.getSelectionModel().getSelectedItem();
        if (selectedCourse == null) return;

        UpdateCourseController controller = SceneUtils.setModalScene("/hr/algebra/clientapp/views/update-course-view.fxml", 700, 600, "Update course", btnUpdateCourse.getScene().getWindow());
        controller.setCourse(selectedCourse);
        controller.setOnSuccess(this::loadCoursesAsync);
    }

    public void onBtnCreateCourseClick(ActionEvent actionEvent) throws IOException {
        CreateCourseController controller = SceneUtils.setModalScene("/hr/algebra/clientapp/views/add-course-view.fxml", 750, 600, "Create new course", btnCreateCourse.getScene().getWindow());
        controller.setOnSuccess(this::loadCoursesAsync);
    }
}
