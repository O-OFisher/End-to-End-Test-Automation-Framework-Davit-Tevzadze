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
public class API05_PostToSearchProduct extends BaseAPITest {

    @Test
    @Description("API 5: POST To Search Product")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Should search products successfully with valid search parameter")
    public void testPostToSearchProduct() {
        Allure.step("Send POST request to /api/searchProduct with search_product parameter");
        Response response = given()
            .spec(requestSpec)
            .formParam("search_product", "top")
            .when()
            .post("/searchProduct")
            .then()
            .spec(responseSpec)
            .extract()
            .response();

        Allure.step("Verify response code is 200");
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Response code should be 200");

        Allure.step("Verify response contains searched products list");
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains("products"), 
                         "Response should contain products");

        attachRequestResponse("POST /api/searchProduct?search_product=top", responseBody);
    }
}
