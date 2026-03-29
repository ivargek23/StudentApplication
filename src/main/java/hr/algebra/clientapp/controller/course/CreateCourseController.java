package hr.algebra.clientapp.controller.course;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.dto.CreateCourseDto;
import hr.algebra.clientapp.model.enums.CourseStatus;
import hr.algebra.clientapp.model.enums.Semester;
import hr.algebra.clientapp.services.HTTPCourseClientService;
import hr.algebra.clientapp.services.HTTPCourseClientServiceImpl;
import hr.algebra.clientapp.utils.MessageUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lombok.Setter;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class CreateCourseController implements Initializable {

    private final HTTPCourseClientService service = new HTTPCourseClientServiceImpl();

    @FXML private Label lblEnrolledStudentsError;
    @FXML private Label lblProfessorError;
    @FXML private Label lblDescriptionError;
    @FXML private Label lblCodeError;
    @FXML private Label lblNameError;
    @FXML private Label lblTitle;
    @FXML private VBox vbCreateCourseContainer;
    @FXML private TextField tfName;
    @FXML private TextField tfCode;
    @FXML private TextArea taDescription;
    @FXML private ComboBox<Integer> cbCredits;
    @FXML private TextField tfProfessor;
    @FXML private ComboBox<Semester> cbSemester;
    @FXML private TextField tfEnrolledStudents;
    @FXML private VBox vbStatus;
    @FXML private CheckBox cbItemActive;
    @FXML private CheckBox cbItemInactive;
    @FXML private CheckBox cbItemCancelled;
    @FXML private Button btnSaveCourse;
    @FXML private Button btnCancel;
    @FXML private HBox vbStatuses;
    @FXML private HBox hbActions;
    private List<TextInputControl> textFields;
    private List<Label> errorLabels;
    @Setter
    private Runnable onSuccess;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        textFields = List.of(tfName, tfCode, taDescription, tfProfessor, tfEnrolledStudents);
        errorLabels = List.of(lblNameError, lblCodeError, lblDescriptionError, lblProfessorError, lblEnrolledStudentsError);
        hideErrorLabels();
        cbCredits.getItems().addAll(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        cbCredits.setValue(1);
        cbSemester.getItems().addAll(Semester.values());
        cbSemester.setValue(Semester.SUMMER);
        cbItemActive.setSelected(true);
    }

    private void hideErrorLabels() {
        errorLabels.forEach(error -> error.setVisible(false));
    }

    public void onBtnSaveCourseClick(ActionEvent actionEvent) {
        boolean isFormValid = validateFields();
        if (!isFormValid) return;

        CourseStatus status = cbItemActive.isSelected() ? CourseStatus.ACTIVE : (cbItemInactive.isSelected() ? CourseStatus.INACTIVE : CourseStatus.CANCELLED);

        CreateCourseDto dto = new CreateCourseDto(
                tfName.getText().trim(),
                tfCode.getText().trim(),
                taDescription.getText().trim(),
                cbCredits.getValue(),
                tfProfessor.getText().trim(),
                cbSemester.getValue(),
                Integer.valueOf(tfEnrolledStudents.getText().trim()),
                status
        );

        try {
            service.createCourse(dto);
            MessageUtils.showAlert(Alert.AlertType.INFORMATION, "Create course", "Course created successfully");
            if (onSuccess != null) onSuccess.run();
            vbCreateCourseContainer.getScene().getWindow().hide();
        } catch (JsonProcessingException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Error", "Error occurred while creating course" + e.getMessage());
        }
    }

    private boolean validateFields() {
        hideErrorLabels();
        textFields.forEach(field -> {
            if (field.getText().isBlank()) {
                errorLabels.get(textFields.indexOf(field)).setVisible(true);
            }
        });
        return errorLabels.stream().noneMatch(Label::isVisible);
    }

    public void onBtnCancelClick(ActionEvent actionEvent) {
        MessageUtils.showAlert(Alert.AlertType.CONFIRMATION, "Cancel", "Are you sure you want to cancel the course creation?");
        ((Stage) vbCreateCourseContainer.getScene().getWindow()).close();
    }

}
