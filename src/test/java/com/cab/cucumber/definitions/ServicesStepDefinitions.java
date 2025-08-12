package com.cab.cucumber.definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import com.aventstack.extentreports.ExtentTest;
import com.cab.cucumber.hooks.Hook;
// Import your custom page objects
import com.cab.cucumber.pages.HomePage;
import com.cab.cucumber.pages.ServicesPage;

public class ServicesStepDefinitions {
    public WebDriver driver = Hook.driver;
    HomePage obj;
    ServicesPage serviceObj;
    ExtentTest test = Hook.test;

    @Given("Navigate to Service page")
    public void NavigateToServicePage() throws IOException {
        obj = new HomePage(driver, test);
        Assert.assertTrue(obj.clickService());
    }

    @When("User clicks on {string} link")
    public void clickOnMiniServiceLink(String type) {
        serviceObj = new ServicesPage(driver, test);
        serviceObj.clickCabLink(type);
    }

    @Then("{string} details should be displayed")
    public void VerifyMiniDetails(String type) throws IOException {
    		serviceObj = new ServicesPage(driver, test);
        Assert.assertTrue(serviceObj.verifyCabDetailsContains(type));
    }
}