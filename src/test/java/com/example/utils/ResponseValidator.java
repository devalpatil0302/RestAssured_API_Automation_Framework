
package com.example.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Status code validation failed"
        );
    }

    public static void validateResponseField(
            Response response,
            String jsonPath,
            Object expectedValue) {

        Assert.assertEquals(
                response.jsonPath().get(jsonPath),
                expectedValue,
                "Response field validation failed: " + jsonPath
        );
    }
}
