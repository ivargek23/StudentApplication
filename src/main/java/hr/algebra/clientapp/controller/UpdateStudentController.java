package hr.algebra.clientapp.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.dto.UpdateStudentDto;
import hr.algebra.clientapp.model.Student;
import hr.algebra.clientapp.services.HTTPClientService;
import hr.algebra.clientapp.services.HTTPClientServiceImpl;
import hr.algebra.clientapp.utils.MessageUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.converter.IntegerStringConverter;
import lombok.Setter;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ResourceBundle;

public class UpdateStudentController implements Initializable {

    private final HTTPClientService service = new HTTPClientServiceImpl();
    public Label lblNameError;
    public Label lblEmailError;
    @FXML public Label lblAgeError;
    @Setter
    private Runnable onSuccess;
    @FXML public Label lblId;
    @FXML public Label lblName;
    @FXML public Label lblAge;
    @FXML public Label lblEmail;
    @FXML private GridPane updateStudentForm;
    @FXML private TextField tfId;
    @FXML private TextField tfName;
    @FXML private Slider sliderAge;
    @FXML private TextField tfEmail;
    @FXML private Button btnUpdate;
    @FXML private Button btnCancel;
    @FXML private TextField tfAge;
    List<TextField> fields;
    List<Label> errors;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fields = Arrays.asList(tfName, tfEmail, tfAge);
        errors = Arrays.asList(lblNameError, lblEmailError, lblAgeError);
        hideErrorFields(errors);
        tfAge.setTextFormatter(
                new TextFormatter<>(new IntegerStringConverter(), 18,
                        change -> change.getControlNewText().matches("\\d{0,2}") ? change : null
                )
        );
    }

    private void hideErrorFields(List<Label> errors) {
        errors.forEach(error -> error.setVisible(false));
    }

    public void setStudent(Student selectedStudent) {
        tfId.setText(selectedStudent.getId().toString());
        tfId.setDisable(true);
        tfName.setText(selectedStudent.getName());
        //sliderAge.setValue(selectedStudent.getAge());
        tfAge.setText(selectedStudent.getAge().toString());
        tfEmail.setText(selectedStudent.getEmail());
    }

    public void btnCancelUpdateClick(ActionEvent actionEvent) throws IOException {
        boolean ok = MessageUtils.showAlert(Alert.AlertType.CONFIRMATION, "Cancel Update", "Are you sure you want to cancel the update?");
        if (ok) ((Stage) updateStudentForm.getScene().getWindow()).close();
    }

    public void btnUpdateClick(ActionEvent actionEvent) throws JsonProcessingException {
        UpdateStudentDto student = new UpdateStudentDto();
        boolean isFormValid = validateFields();
        if (!isFormValid) return;
        Long studentId = (tfId.getText().isEmpty() ? 0 : Long.parseLong(tfId.getText()));
        student.setName(tfName.getText());
        int age = Integer.parseInt(tfAge.getText());
        if (age < 18 || age > 75) {
            lblAgeError.setText("Age must be between 18 and 75");
        }
        student.setAge(Integer.parseInt(tfAge.getText()));
       // student.setAge((int) sliderAge.getValue());
        student.setEmail(tfEmail.getText());

        try {
            service.updateStudent(studentId, student);
            MessageUtils.showAlert(Alert.AlertType.INFORMATION, "Update student", "Student updated successfully");

            if (onSuccess != null) onSuccess.run();
            ((Stage) updateStudentForm.getScene().getWindow()).close();

        } catch (NoSuchElementException | IOException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Update student", "Error occurred while updating student");
        } catch (RuntimeException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Internal server error", "There was an internal server error, try again later:" + e.getMessage());
        }
    }

    private boolean validateFields() {
        boolean isValid = true;

        hideErrorFields(errors);
        if (tfEmail.getText().isEmpty()) {
            lblEmailError.setVisible(true);
            isValid = false;
            return isValid;
        }
        if (tfName.getText().isEmpty()) {
            lblNameError.setVisible(true);
            isValid = false;
        }

        if (!tfEmail.getText().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            //MessageUtils.showAlert(Alert.AlertType.ERROR, "Update student", "Invalid email format");
            lblEmailError.setText("Invalid email format");
            lblEmailError.setVisible(true);
            isValid = false;
        }
        return isValid;
    }

}
