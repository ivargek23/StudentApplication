package hr.algebra.clientapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import hr.algebra.clientapp.model.enums.CourseStatus;
import hr.algebra.clientapp.model.enums.Semester;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Course {
    private Long id;
    private String name;
    private String code;
    private String description;
    private Integer credits;
    private String professor;
    private Semester semester;
    private Integer enrolledStudents;
    private CourseStatus status;
}
