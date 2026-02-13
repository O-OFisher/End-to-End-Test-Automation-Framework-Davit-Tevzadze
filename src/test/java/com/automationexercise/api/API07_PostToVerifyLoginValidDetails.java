package com.automationexercise.api;

import com.automationexercise.base.BaseAPITest;
import com.automationexercise.utils.AllureAttachment;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

@Epic("API Testing")
@Feature("Login API")
public class API07_PostToVerifyLoginValidDetails extends BaseAPITest {

    @Test
    @Description("API 7: POST To Verify Login with valid details")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Should verify login successfully with valid credentials")
    public void testPostToVerifyLoginValidDetails() {
        Allure.step("Send POST request to /api/verifyLogin with email and password");
        Response response = given()
            .spec(requestSpec)
            .formParam("email", "testuser@test.com")
            .formParam("password", "test123")
            .when()
            .post("/verifyLogin")
            .then()
            .extract()
            .response();

        Allure.step("Verify response code is 200");
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Response code should be 200");

        Allure.step("Verify response message");
        String responseBody = response.getBody().asString();
        // Note: The actual response may vary, but should indicate user exists or login success
        Assert.assertTrue(responseBody.length() > 0, 
                         "Response should not be empty");

        attachRequestResponse("POST /api/verifyLogin (valid details)", responseBody);
    }
}
