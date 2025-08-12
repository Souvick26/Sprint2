package com.cab.cucumber.pages;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ServicesPage extends BasePage {
    public ServicesPage(WebDriver driver, ExtentTest test) {
        super(driver, test);
    }
    @FindBy(linkText = "Services") private WebElement servicesLink;
    @FindBy(linkText = "Mini") private WebElement miniLink;
    @FindBy(linkText = "Micro") private WebElement microLink;
    @FindBy(linkText = "Sedan") private WebElement sedanLink;
    @FindBy(linkText = "Suv") private WebElement suvLink;
    @FindBy(tagName = "h1") private WebElement cabHeading;

    public void clickCabLink(String cabType) {
        String originalTab = driver.getWindowHandle();
        try {
            switch (cabType.toLowerCase()) {
                case "mini":
                    miniLink.click();
                    test.log(Status.INFO, "Clicked on Mini cab link");
                    logger.info("Clicked Mini cab");
                    break;
                case "micro":
                    microLink.click();
                    test.log(Status.INFO, "Clicked on Micro cab link");
                    logger.info("Clicked Micro cab");
                    break;
                case "sedan":
                    sedanLink.click();
                    test.log(Status.INFO, "Clicked on Sedan cab link");
                    logger.info("Clicked Sedan cab");
                    break;
                case "suv":
                    suvLink.click();
                    test.log(Status.INFO, "Clicked on Suv cab link");
                    logger.info("Clicked Suv cab");
                    break;
                default:
                    test.log(Status.FAIL, "Invalid cab type: " + cabType);
                    logger.error("Invalid cab type: " + cabType);
                    throw new IllegalArgumentException("Invalid cab type: " + cabType);
            }
            Set<String> allTabs = driver.getWindowHandles();
            for (String tab : allTabs) {
                if (!tab.equals(originalTab)) {
                    driver.switchTo().window(tab);
                    test.log(Status.INFO, "Switched to new tab for " + cabType + " cab");
                    logger.info("Switched to tab for: " + cabType);
                    break;
                }
            }
        } catch (Exception e) {
            logger.error("Error handling cab link: " + cabType, e);
        }
    }
    
    public boolean verifyCabDetailsContains(String expectedCabType) {
        String heading = cabHeading.getText();
        boolean result = heading.contains(expectedCabType);
        if (result) {
            test.log(Status.PASS, "Cab heading contains expected value: " + expectedCabType);
            logger.info("Verified cab heading: " + heading);
        } else {
            test.log(Status.FAIL, "Cab heading mismatch. Found: " + heading);
            logger.warn("Expected cab heading not found. Got: " + heading);
        }
        return result;
    }
}
