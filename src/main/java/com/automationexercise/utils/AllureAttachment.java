package com.automationexercise.utils;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

public class AllureAttachment {
    
    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] attachScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static void attachScreenshotToAllure(WebDriver driver, String name) {
        Allure.addAttachment(name, new ByteArrayInputStream(
            ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)
        ));
    }

    @Attachment(value = "Request", type = "text/plain")
    public static String attachRequest(String request) {
        return request;
    }

    @Attachment(value = "Response", type = "text/plain")
    public static String attachResponse(String response) {
        return response;
    }

    public static void attachTextToAllure(String name, String content) {
        Allure.addAttachment(name, content);
    }
}
