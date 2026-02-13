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
public class API02_PostToAllProductsList extends BaseAPITest {

    @Test
    @Description("API 2: POST To All Products List")
    @Severity(SeverityLevel.NORMAL)
    @Story("Should return 405 when POST method is used on products list endpoint")
    public void testPostToAllProductsList() {
        Allure.step("Send POST request to /api/productsList");
        Response response = given()
            .spec(requestSpec)
            .when()
            .post("/productsList")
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

        attachRequestResponse("POST /api/productsList", responseBody);
    }
}
