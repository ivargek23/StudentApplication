package hr.algebra.clientapp.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.dto.CourseResponseDto;
import hr.algebra.clientapp.dto.CreateCourseDto;

import java.util.List;

public interface HTTPCourseClientService {
    List<CourseResponseDto> getAllCourses() throws JsonProcessingException;
    CourseResponseDto getCourseById(Long id) throws JsonProcessingException;
    CourseResponseDto createCourse(CreateCourseDto course) throws JsonProcessingException;
    void deleteCourse(Long id);
    CourseResponseDto updateCourse(Long id, CreateCourseDto course) throws JsonProcessingException;
}
