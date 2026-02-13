package com.automationexercise.api;

import com.automationexercise.base.BaseAPITest;
import com.automationexercise.utils.AllureAttachment;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

@Epic("API Testing")
@Feature("Brands API")
public class API04_PutToAllBrandsList extends BaseAPITest {

    @Test
    @Description("API 4: PUT To All Brands List")
    @Severity(SeverityLevel.NORMAL)
    @Story("Should return 405 when PUT method is used on brands list endpoint")
    public void testPutToAllBrandsList() {
        Allure.step("Send PUT request to /api/brandsList");
        Response response = given()
            .spec(requestSpec)
            .when()
            .put("/brandsList")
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

        attachRequestResponse("PUT /api/brandsList", responseBody);
    }
}
