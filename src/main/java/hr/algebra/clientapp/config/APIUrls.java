package hr.algebra.clientapp.config;

public class APIUrls {
    private APIUrls() {}

    private static final String PORT = "8081";

    public static final String STUDENT_BASE_URL = "http://localhost:" + PORT + "/student";
    public static final String GET_ALL_STUDENTS = STUDENT_BASE_URL;
    public static final String GET_STUDENT_BY_ID = STUDENT_BASE_URL + "/%s";
    public static final String ADD_STUDENT = STUDENT_BASE_URL;
    public static final String UPDATE_STUDENT = STUDENT_BASE_URL + "/%s";
    public static final String DELETE_STUDENT = STUDENT_BASE_URL + "/%s";

    public static final String COURSE_BASE_URL = "http://localhost:" + PORT + "/api/course";
}
