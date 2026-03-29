package hr.algebra.clientapp.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import hr.algebra.clientapp.config.APIUrls;
import hr.algebra.clientapp.dto.CourseResponseDto;
import hr.algebra.clientapp.dto.CreateCourseDto;
import hr.algebra.clientapp.utils.HttpUtils;
import hr.algebra.clientapp.utils.MapperUtils;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.util.List;
import java.util.NoSuchElementException;

public class HTTPCourseClientServiceImpl implements HTTPCourseClientService {
    @Override
    public List<CourseResponseDto> getAllCourses() throws JsonProcessingException {
        HttpResponse<String> response = null;

        try {
            response = HttpUtils.sendGetRequest(APIUrls.COURSE_BASE_URL);
        } catch (HttpTimeoutException e) {
            throw new RuntimeException("Request timed out: " + APIUrls.COURSE_BASE_URL + e);
        }
        catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error while sending request to REST API: " + e);
        }
        return switch (response.statusCode()) {
            case 200 -> MapperUtils.fromJsonCourseList(response.body());
            case 404 -> throw new NoSuchElementException("Error 404: Nothing found at url: " + APIUrls.COURSE_BASE_URL);
            case 500 ->
                    throw new RuntimeException("Internal server error, not able to fetch data from url: " + APIUrls.COURSE_BASE_URL);
            default -> throw new RuntimeException("HTTP" + response.statusCode() + " from" + APIUrls.COURSE_BASE_URL);
        };
    }

    @Override
    public CourseResponseDto getCourseById(Long id) throws JsonProcessingException {
        String url = String.format(APIUrls.COURSE_BASE_URL + "/%d", id);
        HttpResponse<String> response = null;

        try {
            response = HttpUtils.sendGetRequest(url);
        } catch (HttpTimeoutException e) {
            throw new RuntimeException("Request timed out: " + url + e);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error while sending request to REST API: " + e);
        }
        return switch (response.statusCode()) {
            case 200 -> MapperUtils.fromJsonCourse(response.body());
            case 400 -> throw new IllegalArgumentException("Error 400: Bad request, check your input data");
            case 401 -> throw new IllegalArgumentException("Error 401: Unauthorized, check your credentials");
            case 404 -> throw new NoSuchElementException("Error 404: No course found with id: " + id + " at link: "  + url);
            case 500 ->
                    throw new RuntimeException("Internal server error, not able to fetch data from url: " + url);
            default -> throw new RuntimeException("HTTP" + response.statusCode() + " from" + url);
        };
    }

    @Override
    public CourseResponseDto createCourse(CreateCourseDto course) throws JsonProcessingException {
        HttpResponse<String> response = null;
        try {
            response = HttpUtils.sendPostRequest(APIUrls.COURSE_BASE_URL, MapperUtils.toJsonCourse(course));
        } catch (HttpTimeoutException e) {
            throw new RuntimeException("Request timed out: " + APIUrls.COURSE_BASE_URL + e);
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException("Error while sending request to REST API: " + e);
        }
        return switch (response.statusCode()) {
          case 200, 201 -> MapperUtils.fromJsonCourse(response.body());
          case 400 -> throw new IllegalArgumentException("Error 400: Bad request, check your input data");
          case 401 -> throw new IllegalArgumentException("Error 401: Unauthorized, check your credentials");
          case 500 ->
                  throw new RuntimeException("Internal server error, not able to create course: " + course.getName());
          default -> throw new RuntimeException("HTTP" + response.statusCode() + " from" + APIUrls.COURSE_BASE_URL);
        };
    }

    @Override
    public void deleteCourse(Long id) {
        HttpResponse<String> response = null;
        String url = APIUrls.COURSE_BASE_URL + "/" + id;
        try {
            response = HttpUtils.sendDeleteRequest(url);
        } catch (HttpTimeoutException e) {
            throw new RuntimeException("Request timed out: " + url + e);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error while sending request to REST API: " + e);
        }
        switch (response.statusCode()) {
            case 200, 204 -> System.out.println("Course deleted successfully");
            case 400 -> throw new IllegalArgumentException("Error 400: Bad request, check your input data");
            case 401 -> throw new IllegalArgumentException("Error 401: Unauthorized, check your credentials");
            case 404 -> throw new NoSuchElementException("Error 404: No course found with id: " + id);
            case 500 ->
                    throw new RuntimeException("Internal server error, not able to delete course with id: " + id);
            default -> throw new RuntimeException("HTTP" + response.statusCode() + " from" + APIUrls.COURSE_BASE_URL);
        };
    }

    @Override
    public CourseResponseDto updateCourse(Long id, CreateCourseDto course) throws JsonProcessingException {
        HttpResponse<String> response = null;
        try {
            String url = String.format(APIUrls.COURSE_BASE_URL + "/%d", id);
            response = HttpUtils.sendPutRequest(url, MapperUtils.toJsonCourse(course));
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }
        switch (response.statusCode()) {
            case 400 -> throw new IllegalArgumentException("Error 400: Bad request, check your input data");
            case 401 -> throw new IllegalArgumentException("Error 401: Unauthorized, check your credentials");
            case 404 -> throw new NoSuchElementException("Error 404: No course found with id: " + id);
            case 500 ->
                    throw new RuntimeException("Internal server error, not able to update course with id: " + id);
        };
        return MapperUtils.fromJsonCourse(response.body());
    }
}
