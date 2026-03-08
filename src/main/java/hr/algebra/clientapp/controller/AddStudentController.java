package hr.algebra.clientapp.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.dto.CreateStudentDto;
import hr.algebra.clientapp.model.Student;
import hr.algebra.clientapp.services.HTTPClientService;
import hr.algebra.clientapp.services.HTTPClientServiceImpl;
import hr.algebra.clientapp.utils.MessageUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class AddStudentController {
    private final HTTPClientService service = new HTTPClientServiceImpl();
    private Runnable onSuccess;

    @FXML
    private GridPane addStudentForm;

    @FXML
    private Button btnAddStudent;

    @FXML
    private TextField tfId;

    @FXML
    private Label lblIdError;

    @FXML
    private TextField tfName;

    @FXML
    private Label lblNameError;

    @FXML
    private Slider sliderAge;

    @FXML
    private TextField tfEmail;

    @FXML
    private Label lblEmailError;

    List<TextField> fields;
    List<Label> errors;
    @FXML
    public void initialize() {
        fields = Arrays.asList(tfId, tfName, tfEmail);
        errors = Arrays.asList(lblIdError, lblNameError, lblEmailError);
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
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Add student", "Error occurred while adding student");
        } catch (RuntimeException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Add student", "Internal server error, try again later");
        }
    }

    private boolean validateFields() {
        boolean isValid = true;
        for (int i = 0; i < fields.size(); i++) {
            if (fields.get(i) == null || fields.get(i).getText().isEmpty()) {
                errors.get(i).setVisible(true);
                isValid = false;
            }
            else if (!tfEmail.getText().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                errors.get(2).setVisible(true);
                isValid = false;
            } else if (!tfId.getText().matches("^[0-9]+$")) {
                errors.get(0).setVisible(true);
                isValid = false;
            }
        }
        return isValid;
    }

    public void setOnSuccess(Runnable onSuccess) {
        this.onSuccess = onSuccess;
    }
}
