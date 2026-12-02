
package com.example.tests;

import com.example.base.BaseTest;
import com.example.utils.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class GetApiTest extends BaseTest {

    @Test
    public void getPostTest() {

        Response response = RestAssured.given()
                .get("/posts/1");

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseField(response, "id", 1);
        ResponseValidator.validateResponseField(response, "userId", 1);
    }
}
