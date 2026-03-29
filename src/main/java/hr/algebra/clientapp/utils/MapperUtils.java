package hr.algebra.clientapp.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import hr.algebra.clientapp.dto.CourseResponseDto;
import hr.algebra.clientapp.dto.CreateCourseDto;
import hr.algebra.clientapp.model.Student;

import java.util.List;

public class MapperUtils {
    private static final ObjectMapper mapper = new ObjectMapper();

    private MapperUtils() {}

    public static String toJson(Student student) throws JsonProcessingException {
        return mapper.writeValueAsString(student);
    }

    public static Student fromJson(String json) throws JsonProcessingException {
        return mapper.readValue(json, Student.class);
    }

    public static List<Student> fromJsonList(String json) throws JsonProcessingException {
        return mapper.readValue(json, mapper.getTypeFactory().constructCollectionType(List.class, Student.class));
    }

    public static String toJsonCourse(CreateCourseDto course) throws JsonProcessingException {
        return mapper.writeValueAsString(course);
    }

    public static CourseResponseDto fromJsonCourse(String json) throws JsonProcessingException {
        return mapper.readValue(json, CourseResponseDto.class);
    }

    public static List<CourseResponseDto> fromJsonCourseList(String json) throws JsonProcessingException {
        return mapper.readValue(json, mapper.getTypeFactory().constructCollectionType(List.class, CourseResponseDto.class));
    }
}
