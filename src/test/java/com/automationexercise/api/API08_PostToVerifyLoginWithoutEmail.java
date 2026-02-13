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
public class API08_PostToVerifyLoginWithoutEmail extends BaseAPITest {

    @Test
    @Description("API 8: POST To Verify Login without email parameter")
    @Severity(SeverityLevel.NORMAL)
    @Story("Should return 400 when email parameter is missing")
    public void testPostToVerifyLoginWithoutEmail() {
        Allure.step("Send POST request to /api/verifyLogin without email parameter");
        Response response = given()
            .spec(requestSpec)
            .formParam("password", "test123")
            .when()
            .post("/verifyLogin")
            .then()
            .extract()
            .response();

        Allure.step("Verify response code is 400");
        Assert.assertEquals(response.getStatusCode(), 400, 
                           "Response code should be 400");

        Allure.step("Verify response message");
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("Bad request") || 
                         responseBody.contains("email or password parameter is missing"), 
                         "Response should contain bad request message");

        attachRequestResponse("POST /api/verifyLogin (without email)", responseBody);
    }
}
