package hr.algebra.clientapp.config;

public class APIUrls {
    private APIUrls() {}

    private static final String PORT = "8081";

    public static final String BASE_URL = "http://localhost:" + PORT + "/student";
    public static final String GET_ALL_STUDENTS = BASE_URL;
    public static final String GET_STUDENT_BY_ID = BASE_URL + "/%s";
    public static final String ADD_STUDENT = BASE_URL;
    public static final String UPDATE_STUDENT = BASE_URL + "/%s";
    public static final String DELETE_STUDENT = BASE_URL + "/%s";
}
