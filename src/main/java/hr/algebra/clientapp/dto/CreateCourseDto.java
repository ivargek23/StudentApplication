package hr.algebra.clientapp.dto;

import hr.algebra.clientapp.model.enums.CourseStatus;
import hr.algebra.clientapp.model.enums.Semester;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCourseDto {

    private String name;
    private String code;
    private String description;
    private Integer credits;
    private String professor;
    private Semester semester;
    private Integer enrolledStudents;
    private CourseStatus status;
}

