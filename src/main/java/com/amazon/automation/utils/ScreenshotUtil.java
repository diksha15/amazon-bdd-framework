package com.amazon.automation.utils;

import io.qameta.allure.Attachment;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    private static final String SCREENSHOT_PATH = "target/screenshots/";

    // Capture screenshot and save to folder
    public static String captureScreenshot(WebDriver driver) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotName = "screenshot_" + timestamp + ".png";
        String filePath = SCREENSHOT_PATH + screenshotName;

        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            FileUtils.copyFile(srcFile, destFile);

            // Attach screenshot to Allure report
            attachToAllure(destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return filePath;
    }

    // Attach screenshot to Allure
    @Attachment(value = "Screenshot", type = "image/png")
    private static byte[] attachToAllure(File screenshot) {
        try {
            return FileUtils.readFileToByteArray(screenshot);
        } catch (IOException e) {
            e.printStackTrace();
            return new byte[0];
        }
    }
}