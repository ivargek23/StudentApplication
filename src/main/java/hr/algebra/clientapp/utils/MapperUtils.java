package hr.algebra.clientapp.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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
}
