package hr.algebra.clientapp.controller.student;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.dto.CreateStudentDto;
import hr.algebra.clientapp.model.Student;
import hr.algebra.clientapp.services.HTTPStudentClientService;
import hr.algebra.clientapp.services.HTTPStudentClientServiceImpl;
import hr.algebra.clientapp.utils.MessageUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import lombok.Setter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class AddStudentController {
    private final HTTPStudentClientService service = new HTTPStudentClientServiceImpl();
    @Setter private Runnable onSuccess;
    @FXML private GridPane addStudentForm;
    @FXML private Button btnAddStudent;
    @FXML private TextField tfId;
    @FXML private Label lblIdError;
    @FXML private TextField tfName;
    @FXML private Label lblNameError;
    @FXML private Slider sliderAge;
    @FXML private TextField tfEmail;
    @FXML private Label lblEmailError;

    List<TextField> fields;
    List<Label> errors;
    @FXML
    public void initialize() {
        fields = Arrays.asList(tfId, tfName, tfEmail);
        errors = Arrays.asList(lblIdError, lblNameError, lblEmailError);
        hideErrorFields(errors);
    }

    private void hideErrorFields(List<Label> errors) {
        errors.forEach(error -> error.setVisible(false));
    }

    public void addNewStudent(ActionEvent actionEvent) throws JsonProcessingException, RuntimeException {
        boolean isFormValid = validateFields();
        if (!isFormValid) return;

        CreateStudentDto dto = new CreateStudentDto(Long.valueOf(tfId.getText()),
                tfName.getText().strip(), (int) sliderAge.getValue(), tfEmail.getText().strip());
        try {
            Student createdStudent = service.createStudent(dto);
            boolean added = MessageUtils.showAlert(Alert.AlertType.INFORMATION, "Add student", "Student added successfully");
            if (onSuccess != null) onSuccess.run();
            ((Stage) btnAddStudent.getScene().getWindow()).close();
        } catch (NoSuchElementException | IOException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Error", "Error occurred while adding student" + e.getMessage());
        } catch (RuntimeException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Error", "Internal server error, try again later" + e.getMessage());
        }
    }

    private boolean validateFields() {
        boolean isValid = true;

        hideErrorFields(errors);
        for (int i = 0; i < fields.size(); i++) {
            if (fields.get(i) == null || fields.get(i).getText().isEmpty()) {
                errors.get(i).setVisible(true);
                isValid = false;
            }
        }
        if (!tfEmail.getText().isEmpty() && !tfEmail.getText().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errors.get(2).setVisible(true);
            isValid = false;
        }
        if (!tfId.getText().isEmpty() &&
                !tfId.getText().matches("\\d+")) {
            lblIdError.setVisible(true);
            isValid = false;
        }
        return isValid;
    }
}
