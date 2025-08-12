package com.cab.cucumber.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

public class BasePage {
    public WebDriver driver;
    public ExtentTest test;
    public Logger logger;

    public BasePage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        this.logger = LogManager.getLogger(this.getClass());
        PageFactory.initElements(driver, this);
    }
}
