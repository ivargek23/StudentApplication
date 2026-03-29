package hr.algebra.clientapp.controller.course;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import hr.algebra.clientapp.dto.CourseResponseDto;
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
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.converter.IntegerStringConverter;
import lombok.Setter;

import java.net.URL;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ResourceBundle;

public class UpdateCourseController implements Initializable {
    private final HTTPCourseClientService service = new HTTPCourseClientServiceImpl();
    @FXML public CheckBox cbActive;
    @FXML private Label lblNameError;
    @FXML private Label lblCodeError;
    @FXML private Label lblCreditsError;
    @FXML private Label lblProfessorError;
    @FXML private CheckBox cbInactive;
    @FXML private CheckBox cbCancelled;
    @FXML private Button btnSaveChanges;
    @FXML private Button btnCancel;
    @Setter private Runnable onSuccess;
    @FXML private TextField tfName;
    @FXML private TextField tfCode;
    @FXML private TextField tfCredits;
    @FXML private TextField tfProfessor;
    @FXML private TextField tfEnrolledStudents;
    @FXML private TextArea taDescription;
    @FXML private GridPane gpUpdateCourse;
    @FXML private ChoiceBox<Semester> cbSemester = new ChoiceBox<>();
    private List<CheckBox> statusCheckboxes;
    private List<TextField> fields;
    private List<Label> errorLabels;
    private Long courseId;

    public void setCourse(CourseResponseDto selectedCourse) {
        this.courseId = selectedCourse.getId();

        tfName.setText(selectedCourse.getName());
        tfCode.setText(selectedCourse.getCode());
        tfCredits.setText(selectedCourse.getCredits().toString());
        tfProfessor.setText(selectedCourse.getProfessor());
        tfEnrolledStudents.setText(selectedCourse.getEnrolledStudents().toString());
        taDescription.setText(selectedCourse.getDescription());
        cbSemester.setValue(Semester.valueOf(selectedCourse.getSemester()));
        statusCheckboxes.forEach(checkbox -> checkbox.setSelected(selectedCourse.getStatus().equalsIgnoreCase(checkbox.getText())));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cbSemester.getItems().addAll(Semester.values());
        this.statusCheckboxes = List.of(cbActive, cbInactive, cbCancelled);
        disableNotSelectedCheckboxes();
        errorLabels = List.of(lblNameError, lblCodeError, lblCreditsError, lblProfessorError);
        fields = List.of(tfName, tfCode, tfCredits, tfProfessor);
        hideErrors();
        tfCredits.setTextFormatter(
                new TextFormatter<>(new IntegerStringConverter(), 1,
                        change -> change.getControlNewText().matches("\\d{0,2}") ? change : null)
        );
    }

    private void hideErrors() {
        errorLabels.forEach(error -> error.setVisible(false));
    }

    private void disableNotSelectedCheckboxes() {
        for (CheckBox checkbox : statusCheckboxes) {
            checkbox.setOnAction(event -> {
                if (checkbox.isSelected()) {
                    statusCheckboxes.forEach(cb -> {
                        if (!cb.equals(checkbox)) {
                            cb.setSelected(false);
                        }
                    });
                }
            });
        }
    }

    public void btnSaveChangesClick(ActionEvent actionEvent) {
        boolean isFormValid = validateFields();
        if (!isFormValid) return;

        boolean ok = MessageUtils.showAlert(Alert.AlertType.CONFIRMATION, "Save Changes", "Are you sure you want to save the changes?");
        if (!ok) return;

        CreateCourseDto dto = fillDtoData();
        if (!cbActive.isSelected()) {
            if (cbInactive.isSelected()) dto.setStatus(CourseStatus.INACTIVE);
            else if (cbCancelled.isSelected()) dto.setStatus(CourseStatus.CANCELLED);
        } else {
            dto.setStatus(CourseStatus.ACTIVE);
        }

        try {
            service.updateCourse(courseId, dto);
            MessageUtils.showAlert(Alert.AlertType.INFORMATION, "Update course", "Course updated successfully");
            if (onSuccess != null) onSuccess.run();
            ((Stage) gpUpdateCourse.getScene().getWindow()).close();
        } catch (NoSuchElementException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Update course", "Cannot find course with id: " + courseId);
        } catch (JsonMappingException | JsonParseException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Update course", "Error occurred while parsing JSON");
        }
        catch (Exception e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Update course", "Error occurred while updating course");
        }
    }

    private CreateCourseDto fillDtoData() {
        CreateCourseDto dto = new CreateCourseDto();
        dto.setName(tfName.getText().trim());
        dto.setCode(tfCode.getText().trim());
        dto.setDescription(taDescription.getText().trim().isEmpty() ? "" : taDescription.getText().trim());
        dto.setCredits(Integer.valueOf(tfCredits.getText().trim()));
        dto.setProfessor(tfProfessor.getText().trim());
        dto.setSemester(cbSemester.getValue());
        dto.setEnrolledStudents(Integer.valueOf(tfEnrolledStudents.getText().trim()));
        return dto;
    }

    private boolean validateFields() {
        hideErrors();
        fields.forEach(field -> {
            if (field.getText().isBlank()) {
                errorLabels.get(fields.indexOf(field)).setVisible(true);
            }
        });
        return errorLabels.stream().noneMatch(Label::isVisible);
    }

    public void onBtnCancelClick(ActionEvent actionEvent) {
        boolean ok = MessageUtils.showAlert(Alert.AlertType.CONFIRMATION, "Cancel Update", "Are you sure you want to cancel the update?");
        if (ok) ((Stage) gpUpdateCourse.getScene().getWindow()).close();
    }

    public void btnBackClick(ActionEvent actionEvent) {

    }
}
