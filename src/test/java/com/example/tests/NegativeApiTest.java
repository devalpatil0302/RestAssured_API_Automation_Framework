
package com.example.tests;

import com.example.base.BaseTest;
import com.example.utils.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class NegativeApiTest extends BaseTest {

    @Test
    public void verifyInvalidPostIdTest() {

        Response response = RestAssured.given()
                .get("/posts/9999");

        ResponseValidator.validateStatusCode(response, 404);
    }
}
