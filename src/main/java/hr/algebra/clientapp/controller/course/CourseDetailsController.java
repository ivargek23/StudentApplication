package hr.algebra.clientapp.controller.course;

import hr.algebra.clientapp.dto.CourseResponseDto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import lombok.Setter;

public class CourseDetailsController {

    @FXML private TextField tfName;
    @FXML private TextField tfCode;
    @FXML private TextArea taDescription;
    @FXML private TextField tfCredits;
    @FXML private TextField tfProfessor;
    @FXML private TextField tfSemester;
    @FXML private TextField tfEnrolledStudents;
    @FXML private TextField tfStatus;
    @FXML private GridPane gpCourseDetails;
    @FXML private Label lblTitle;
    @FXML private Button btnBack;
    @Setter
    private Runnable onSuccess;


    public void setCourse(CourseResponseDto selectedCourse) {
        tfName.setText(selectedCourse.getName());
        tfCode.setText(selectedCourse.getCode());
        taDescription.setText(selectedCourse.getDescription());
        tfCredits.setText(selectedCourse.getCredits().toString());
        tfProfessor.setText(selectedCourse.getProfessor());
        tfSemester.setText(selectedCourse.getSemester());
        tfEnrolledStudents.setText(selectedCourse.getEnrolledStudents().toString());
        tfStatus.setText(selectedCourse.getStatus());
    }

    public void btnBackClick(ActionEvent actionEvent) {
        this.onSuccess.run();
        ((Stage) gpCourseDetails.getScene().getWindow()).close();
    }
}
