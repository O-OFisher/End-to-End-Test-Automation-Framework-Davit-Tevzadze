package com.automationexercise.api;

import com.automationexercise.base.BaseAPITest;
import com.automationexercise.utils.AllureAttachment;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

@Epic("API Testing")
@Feature("Product Search API")
public class API06_PostToSearchProductWithoutParameter extends BaseAPITest {

    @Test
    @Description("API 6: POST To Search Product without search_product parameter")
    @Severity(SeverityLevel.NORMAL)
    @Story("Should return 400 when search_product parameter is missing")
    public void testPostToSearchProductWithoutParameter() {
        Allure.step("Send POST request to /api/searchProduct without search_product parameter");
        Response response = given()
            .spec(requestSpec)
            .when()
            .post("/searchProduct")
            .then()
            .extract()
            .response();

        Allure.step("Verify response code is 400");
        Assert.assertEquals(response.getStatusCode(), 400, 
                           "Response code should be 400");

        Allure.step("Verify response message");
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("Bad request") || 
                         responseBody.contains("search_product parameter is missing"), 
                         "Response should contain bad request message");

        attachRequestResponse("POST /api/searchProduct (without parameter)", responseBody);
    }
}
