
package com.example.tests;

import com.example.base.BaseTest;
import com.example.utils.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class DeleteApiTest extends BaseTest {

    @Test
    public void deletePostTest() {

        Response response = RestAssured.given()
                .delete("/posts/1");

        ResponseValidator.validateStatusCode(response, 200);
    }
}
