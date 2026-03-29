package hr.algebra.clientapp.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.dto.CreateStudentDto;
import hr.algebra.clientapp.dto.UpdateStudentDto;
import hr.algebra.clientapp.model.Student;

import java.io.IOException;
import java.util.List;

public interface HTTPStudentClientService {
    List<Student> getALlStudents() throws IOException, InterruptedException;
    Student getStudentById(Long id) throws JsonProcessingException;
    Student createStudent(CreateStudentDto student) throws JsonProcessingException;
    void deleteStudent(Long id);
    Student updateStudent(Long id, UpdateStudentDto student) throws JsonProcessingException;
}
