
package com.example.tests;

import com.example.base.BaseTest;
import com.example.utils.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class PostApiTest extends BaseTest {

    @Test
    public void createPostTest() {

        String requestBody = "{"
                + "\"title\":\"API Automation Testing\","
                + "\"body\":\"Learning Rest Assured with Java\","
                + "\"userId\":1"
                + "}";

        Response response = RestAssured.given()
                .body(requestBody)
                .post("/posts");

        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateResponseField(
                response, "title", "API Automation Testing");
        ResponseValidator.validateResponseField(response, "userId", 1);
    }
}
