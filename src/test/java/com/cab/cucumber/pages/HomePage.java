package com.cab.cucumber.pages;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.cab.cucumber.utils.Reports;

public class HomePage extends BasePage {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @FindBy(xpath = "//a[text() = 'Home']") WebElement home;
    @FindBy(xpath = "//a[text()='About']") WebElement about;
    @FindBy(xpath = "//a[text()='Services']") WebElement service;
    @FindBy(xpath = "//a[text()='Booking']") WebElement booking;
    @FindBy(xpath = "//a[text()='Contact']") WebElement contact;

    public HomePage(WebDriver driver, ExtentTest test) {
        super(driver, test);
    }

    public boolean clickService() throws IOException {
        try {
            WebElement a = wait.until(ExpectedConditions.elementToBeClickable(service));
            a.click();
            Reports.generateReport(driver, test, Status.PASS, "Service link clicked successfully");
            logger.info("Clicked Service link");
        } catch (Exception e) {
            Reports.generateReport(driver, test, Status.FAIL, "Service link Not Open");
            logger.error("Failed to click Service link", e);
            return false;
        }
        return true;
    }

    public boolean clickBooking() throws IOException {
        try {
            WebElement a = wait.until(ExpectedConditions.elementToBeClickable(booking));
            a.click();
            Reports.generateReport(driver, test, Status.PASS, "Booking link clicked successfully");
            logger.info("Clicked Booking link");
        } catch (Exception e) {
            Reports.generateReport(driver, test, Status.FAIL, "Booking link Not Open");
            logger.error("Failed to click Booking link", e);
            return false;
        }
        return true;
    }
}
