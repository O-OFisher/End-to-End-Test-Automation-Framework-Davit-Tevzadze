package com.automationexercise.base;

import com.automationexercise.utils.AllureAttachment;
import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

public class BaseAPITest {
    protected static final String BASE_URL = "https://automationexercise.com/api";
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        
        requestSpec = new RequestSpecBuilder()
            .setBaseUri(BASE_URL)
            .setContentType(ContentType.URLENC)
            .addFilter(new RequestLoggingFilter())
            .addFilter(new ResponseLoggingFilter())
            .build();

        responseSpec = new ResponseSpecBuilder()
            .expectContentType(ContentType.JSON)
            .build();
    }

    protected void attachRequestResponse(String request, String response) {
        Allure.step("API Request: " + request);
        Allure.step("API Response: " + response);
        AllureAttachment.attachTextToAllure("Request", request);
        AllureAttachment.attachTextToAllure("Response", response);
    }
}
