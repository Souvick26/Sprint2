package com.cab.cucumber.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.MediaEntityBuilder;

import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class Reports {

    public static void generateReport(WebDriver driver, ExtentTest test, Status status, String stepMessage) throws IOException {
        if (status.equals(Status.PASS)) {
            test.log(status, stepMessage);
        } else if (status.equals(Status.FAIL)) {
            String screenShotPath = captureScreenshot(driver, stepMessage);
            if (screenShotPath != null) {
                test.log(status, stepMessage, MediaEntityBuilder.createScreenCaptureFromPath(screenShotPath).build());
            } else {
                test.log(status, stepMessage + " (Screenshot not available)");
            }
        }
    }

    public static String captureScreenshot(WebDriver driver, String errorMessage) {
        try {
            // Clean file name from illegal characters
            String sanitizedMessage = errorMessage.replaceAll("[\\\\/:*?\"<>|]", "_");

            // Screenshot directory inside project
            String dirPath = System.getProperty("user.dir") + File.separator + "Screenshots";
            File dir = new File(dirPath);
            if (!dir.exists()) dir.mkdirs();

            // Create file name with timestamp
            String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
            String filePath = dirPath + File.separator + sanitizedMessage + "_" + timestamp + ".png";

            // Take screenshot
            TakesScreenshot scrShot = (TakesScreenshot) driver;
            File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);

            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return filePath;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
