package com.automationexercise.api;

import com.automationexercise.base.BaseAPITest;
import com.automationexercise.utils.AllureAttachment;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

@Epic("API Testing")
@Feature("Products API")
public class API01_GetAllProductsList extends BaseAPITest {

    @Test
    @Description("API 1: Get All Products List")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Should retrieve all products list successfully")
    public void testGetAllProductsList() {
        Allure.step("Send GET request to /api/productsList");
        Response response = given()
            .spec(requestSpec)
            .when()
            .get("/productsList")
            .then()
            .spec(responseSpec)
            .extract()
            .response();

        Allure.step("Verify response code is 200");
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Response code should be 200");

        Allure.step("Verify response contains products list");
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("products"), 
                         "Response should contain products");

        attachRequestResponse("GET /api/productsList", responseBody);
    }
}
