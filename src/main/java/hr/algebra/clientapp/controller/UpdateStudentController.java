package hr.algebra.clientapp.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.dto.UpdateStudentDto;
import hr.algebra.clientapp.model.Student;
import hr.algebra.clientapp.services.HTTPClientService;
import hr.algebra.clientapp.services.HTTPClientServiceImpl;
import hr.algebra.clientapp.utils.MessageUtils;
import hr.algebra.clientapp.utils.SceneUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import lombok.Setter;

import java.io.IOException;
import java.util.NoSuchElementException;

public class UpdateStudentController {

    private final HTTPClientService service = new HTTPClientServiceImpl();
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


    public void setStudent(Student selectedStudent) {
        tfId.setText(selectedStudent.getId().toString());
        tfName.setText(selectedStudent.getName());
        sliderAge.setValue(selectedStudent.getAge());
        tfEmail.setText(selectedStudent.getEmail());
    }

    public void btnCancelUpdateClick(ActionEvent actionEvent) throws IOException {
        boolean ok = MessageUtils.showAlert(Alert.AlertType.CONFIRMATION, "Cancel Update", "Are you sure you want to cancel the update?");
        if (ok) SceneUtils.setScene("/hr/algebra/clientapp/views/all-students-view.fxml", 600, 400, "All students");
    }

    public void btnUpdateClick(ActionEvent actionEvent) throws JsonProcessingException {
        UpdateStudentDto student = new UpdateStudentDto();
        Long studentId = (tfId.getText().isEmpty() ? 0 : Long.parseLong(tfId.getText()));
        student.setName(tfName.getText());
        student.setAge((int) sliderAge.getValue());
        student.setEmail(tfEmail.getText());

        try {
            service.updateStudent(studentId, student);
            MessageUtils.showAlert(Alert.AlertType.INFORMATION, "Update student", "Student updated successfully");

            if (onSuccess != null) onSuccess.run();
            ((Stage) updateStudentForm.getScene().getWindow()).close();

        } catch (NoSuchElementException | IOException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Update student", "Error occurred while updating student");
        } catch (RuntimeException e) {
            MessageUtils.showAlert(Alert.AlertType.ERROR, "Update student", e.getMessage());
        }
    }

}
