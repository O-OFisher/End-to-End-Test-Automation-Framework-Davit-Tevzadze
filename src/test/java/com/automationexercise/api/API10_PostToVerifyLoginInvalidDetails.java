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
public class API10_PostToVerifyLoginInvalidDetails extends BaseAPITest {

    @Test
    @Description("API 10: POST To Verify Login with invalid details")
    @Severity(SeverityLevel.NORMAL)
    @Story("Should return 404 when login with invalid credentials")
    public void testPostToVerifyLoginInvalidDetails() {
        Allure.step("Send POST request to /api/verifyLogin with invalid email and password");
        Response response = given()
            .spec(requestSpec)
            .formParam("email", "invalid@test.com")
            .formParam("password", "wrongpassword")
            .when()
            .post("/verifyLogin")
            .then()
            .extract()
            .response();

        Allure.step("Verify response code is 404");
        Assert.assertEquals(response.getStatusCode(), 404, 
                           "Response code should be 404");

        Allure.step("Verify response message");
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("User not found") || 
                         responseBody.contains("not found"), 
                         "Response should contain user not found message");

        attachRequestResponse("POST /api/verifyLogin (invalid details)", responseBody);
    }
}
