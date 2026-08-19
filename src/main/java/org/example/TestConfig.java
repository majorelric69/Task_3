package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TestConfig {
    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";
    private static String accessToken;

    public static void initRestAssured() {
        RestAssured.baseURI = BASE_URL;
    }

    public static Response registerTestUser(String email, String password, String name) {
        UserRegistrationRequest userRequest = new UserRegistrationRequest(email, password, name);
        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .body(userRequest)
                .post("/api/auth/register");

        accessToken = response.jsonPath().getString("accessToken");
        return response;
    }

    public static String generateTestEmail() {
        return "testuser" + System.currentTimeMillis() + "@test.com";
    }

    public static String getAccessToken() {
        return accessToken;
    }

    public static Response deleteTestUser() {
        if (accessToken == null || accessToken.isEmpty()) {
            throw new IllegalStateException("Нет токена для удаления пользователя");
        }
        return RestAssured.given()
                .header("Authorization", accessToken)
                .delete("/api/auth/user");
    }

    public static void clearToken() {
        accessToken = null;
    }
    public static Response loginUser(String email, String password) {
        UserRegistrationRequest loginRequest = new UserRegistrationRequest(email, password, null);
        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .body(loginRequest)
                .post("/api/auth/login");

        accessToken = response.jsonPath().getString("accessToken");
        return response;
    }
}
