
package com.example.tests;

import com.example.base.BaseTest;
import com.example.utils.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class PatchApiTest extends BaseTest {

    @Test
    public void patchPostTest() {

        String requestBody = "{"
                + "\"title\":\"Partially Updated API Test\""
                + "}";

        Response response = RestAssured.given()
                .body(requestBody)
                .patch("/posts/1");

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseField(
                response, "title", "Partially Updated API Test");
        ResponseValidator.validateResponseField(response, "id", 1);
    }
}
