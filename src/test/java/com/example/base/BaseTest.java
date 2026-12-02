
package com.example.base;

import com.example.utils.RequestSpecUtils;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public void setup() {

        RestAssured.requestSpecification =
                RequestSpecUtils.getRequestSpecification();
    }
}
