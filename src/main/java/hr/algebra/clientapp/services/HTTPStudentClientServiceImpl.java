package hr.algebra.clientapp.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.config.APIUrls;
import hr.algebra.clientapp.dto.CreateStudentDto;
import hr.algebra.clientapp.dto.UpdateStudentDto;
import hr.algebra.clientapp.model.Student;
import hr.algebra.clientapp.utils.HttpUtils;
import hr.algebra.clientapp.utils.MapperUtils;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.NoSuchElementException;

public class HTTPStudentClientServiceImpl implements HTTPStudentClientService {

    @Override
    public List<Student> getALlStudents() throws JsonProcessingException {

        HttpResponse<String> response = null;
        try {
            response = HttpUtils.sendGetRequest(APIUrls.GET_ALL_STUDENTS);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error while sending request to REST API: " + e);
        }
        switch (response.statusCode()) {
            case 404: throw new NoSuchElementException("Error 404: Nothing found at url: " + APIUrls.GET_ALL_STUDENTS);
            case 500: throw new RuntimeException("Internal server error, not able to fetch data from url: " + APIUrls.GET_ALL_STUDENTS);
        }
        return MapperUtils.fromJsonList(response.body());
    }

    @Override
    public Student getStudentById(Long id) throws JsonProcessingException {
        String url = String.format(APIUrls.GET_STUDENT_BY_ID, id);
        HttpResponse<String> response = null;
        try {
            response = HttpUtils.sendGetRequest(url);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error while sending request to REST API: " + e);
        }

        switch (response.statusCode()) {
            case 404: throw new NoSuchElementException("Error 404: No student found with id: " + id + " at link: "  + url);
            case 500: throw new RuntimeException("Internal server error, not able to fetch data from url: " + url);
        }
        return MapperUtils.fromJson(response.body());
    }

    @Override
    public Student createStudent(CreateStudentDto studentToCreate) throws JsonProcessingException {
        HttpResponse<String> response = null;
        Student student = new Student(studentToCreate.getId(), studentToCreate.getName(), studentToCreate.getAge(), studentToCreate.getEmail());
        try {
            response = HttpUtils.sendPostRequest(APIUrls.ADD_STUDENT, MapperUtils.toJson(student));
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }
        switch (response.statusCode()) {
            case 400: throw new IllegalArgumentException("Error 400: Bad request, check your input data");
            case 404: throw new NoSuchElementException("Error 404: No student found with id: " + student.getId());
            case 500: throw new RuntimeException("Internal server error, not able to create student with id: " + student.getId());
        }
        return MapperUtils.fromJson(response.body());
    }

    @Override
    public void deleteStudent(Long id) {
        HttpResponse<String> response = null;
        try {
            String url = String.format(APIUrls.GET_STUDENT_BY_ID, id);
            response = HttpUtils.sendDeleteRequest(url);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        switch (response.statusCode()) {
            case 404: throw new NoSuchElementException("Error 404: No student found with id: " + id);
            case 500: throw new RuntimeException("Internal server error, not able to delete student with id: " + id);
        }
    }

    @Override
    public Student updateStudent(Long id, UpdateStudentDto student) throws JsonProcessingException {
        HttpResponse<String> response = null;
        try {
            Student s = new Student(id, student.getName(), student.getAge(), student.getEmail());
            String url = String.format(APIUrls.UPDATE_STUDENT, id);
            response = HttpUtils.sendPutRequest(url, MapperUtils.toJson(s));
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }
        switch (response.statusCode()) {
            case 404: throw new NoSuchElementException("Error 404: No student found with id: " + id);
            case 500: throw new RuntimeException("Internal server error, not able to update student with id: " + id);
        }
        return MapperUtils.fromJson(response.body());
    }
}
