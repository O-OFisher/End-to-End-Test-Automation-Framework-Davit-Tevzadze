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
public class API09_DeleteToVerifyLogin extends BaseAPITest {

    @Test
    @Description("API 9: DELETE To Verify Login")
    @Severity(SeverityLevel.NORMAL)
    @Story("Should return 405 when DELETE method is used on login endpoint")
    public void testDeleteToVerifyLogin() {
        Allure.step("Send DELETE request to /api/verifyLogin");
        Response response = given()
            .spec(requestSpec)
            .when()
            .delete("/verifyLogin")
            .then()
            .extract()
            .response();

        Allure.step("Verify response code is 405");
        Assert.assertEquals(response.getStatusCode(), 405, 
                           "Response code should be 405");

        Allure.step("Verify response message");
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("This request method is not supported"), 
                         "Response should contain method not supported message");

        attachRequestResponse("DELETE /api/verifyLogin", responseBody);
    }
}
