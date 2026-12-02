
package com.example.tests;

import com.example.base.BaseTest;
import com.example.utils.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class PutApiTest extends BaseTest {

    @Test
    public void updatePostTest() {

        String requestBody = "{"
                + "\"id\":1,"
                + "\"title\":\"Updated API Automation\","
                + "\"body\":\"Testing PUT request using Rest Assured\","
                + "\"userId\":1"
                + "}";

        Response response = RestAssured.given()
                .body(requestBody)
                .put("/posts/1");

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseField(
                response, "title", "Updated API Automation");
        ResponseValidator.validateResponseField(response, "id", 1);
    }
}
