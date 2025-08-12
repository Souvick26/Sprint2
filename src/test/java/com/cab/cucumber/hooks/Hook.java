package com.cab.cucumber.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.cab.cucumber.utils.LaunchBrowser;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.AfterAll;

public class Hook extends LaunchBrowser {
    static ExtentSparkReporter spark;
    static ExtentReports extReports;
    public static ExtentTest test;

    @BeforeAll
    public static void beforeAll() {
        spark = new ExtentSparkReporter(".\\reports\\ExtentReport.html");
        extReports = new ExtentReports();
        extReports.attachReporter(spark);
    }

    @AfterAll
    public static void afterAll() {
        extReports.flush();
    }

    @Before
    public void before() {
        test = extReports.createTest("Taxi Service");
        launchBrowser();
    }

    @After
    public void quit() throws InterruptedException {
    	Thread.sleep(5000);
    	driver.quit();
    }
}