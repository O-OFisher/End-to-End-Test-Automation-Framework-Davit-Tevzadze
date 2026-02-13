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
public class API03_GetAllBrandsList extends BaseAPITest {

    @Test
    @Description("API 3: Get All Brands List")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Should retrieve all brands list successfully")
    public void testGetAllBrandsList() {
        Allure.step("Send GET request to /api/brandsList");
        Response response = given()
            .spec(requestSpec)
            .when()
            .get("/brandsList")
            .then()
            .spec(responseSpec)
            .extract()
            .response();

        Allure.step("Verify response code is 200");
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Response code should be 200");

        Allure.step("Verify response contains brands list");
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("brands"), 
                         "Response should contain brands");

        attachRequestResponse("GET /api/brandsList", responseBody);
    }
}
