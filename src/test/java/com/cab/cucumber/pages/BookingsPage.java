package com.cab.cucumber.pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.cab.cucumber.utils.Reports;

public class BookingsPage extends BasePage {
    public BookingsPage(WebDriver driver, ExtentTest test) {
        super(driver, test);
    }

    @FindBy(id = "fullname") WebElement fullName;
    @FindBy(id = "phonenumber") WebElement phoneNumber;
    @FindBy(id = "email") WebElement emailField;
    @FindBy(id = "long") WebElement tripLong;
    @FindBy(id = "local") WebElement tripLocal;
    @FindBy(id = "cabselect") WebElement cabSelect;
    @FindBy(id = "cabType") WebElement cabtype;
    @FindBy(id = "pickupdate") WebElement pickupDate;
    @FindBy(id = "pickuptime") WebElement pickupTime;
    @FindBy(id = "passenger") WebElement passengerDropdown;
    @FindBy(id = "oneway") WebElement tripTypeOneway;
    @FindBy(id = "roundtrip") WebElement tripTypeRoundtrip;
    @FindBy(id = "submitted") WebElement bookNowButton;
    @FindBy(id = "confirm") private WebElement summaryTable;

    // Error messages
    @FindBy(id = "invalidname") private WebElement nameError;
    @FindBy(id = "invalidemail") private WebElement emailError;
    @FindBy(id = "invalidphno") private WebElement phoneError;
    @FindBy(id = "invalidtrip") private WebElement tripError;
    @FindBy(id = "invalidcab") private WebElement cabTypeError;

    public void fillBookingForm(String name, String email, String phone, String passengerCount, String trip,
            String cabTypeValue, String carType, String date, String time, String tripType) {
        try {
            fullName.clear();
            fullName.sendKeys(name);
            emailField.clear();
            emailField.sendKeys(email);
            phoneNumber.clear();
            phoneNumber.sendKeys(phone);

            if (trip.equalsIgnoreCase("local")) {
                tripLocal.click();
            } else if (trip.equalsIgnoreCase("long")) {
                tripLong.click();
            }

            new Select(cabSelect).selectByVisibleText(cabTypeValue);
            new Select(cabtype).selectByVisibleText(carType);

            pickupDate.clear();
            pickupDate.sendKeys(date);

            pickupTime.clear();
            pickupTime.sendKeys(time);

            new Select(passengerDropdown).selectByVisibleText(passengerCount);

            if (tripType.equalsIgnoreCase("one way")) {
                tripTypeOneway.click();
            } else if (tripType.equalsIgnoreCase("round trip")) {
                tripTypeRoundtrip.click();
            }

            test.log(Status.PASS, "Filled booking form with provided data.");
            logger.info("Filled form with data: " + name + ", " + email + ", " + phone);
        } catch (Exception e) {
            test.log(Status.FAIL, "Failed to fill form: " + e.getMessage());
            logger.error("Error filling form", e);
        }
    }

    public void submitBooking() {
        try {
            bookNowButton.click();
            test.log(Status.INFO, "Clicked Book Now button.");
            logger.info("Clicked Book Now");
        } catch (Exception e) {
            test.log(Status.FAIL, "Failed to click Book Now button: " + e.getMessage());
            logger.error("Book Now click failed", e);
        }
    }

    public boolean verifyBookingSuccess() {
        try {
            boolean displayed = summaryTable.isDisplayed();
            test.log(displayed ? Status.PASS : Status.FAIL, "Booking summary visibility: " + displayed);
            logger.info("Booking success: " + displayed);
            return displayed;
        } catch (Exception e) {
            test.log(Status.FAIL, "Booking confirmation not displayed.");
            logger.error("Booking confirmation not visible", e);
            return false;
        }
    }

    public boolean verifyErrorMessage(String expected) {
        try {
            if (nameError.isDisplayed() && nameError.getText().contains(expected)) {
                test.log(Status.PASS, "Name error message validated: " + expected);
                logger.info("Name error validated");
                return true;
            }
            if (emailError.isDisplayed() && emailError.getText().contains(expected)) {
                test.log(Status.PASS, "Email error message validated: " + expected);
                logger.info("Email error validated");
                return true;
            }
            if (phoneError.isDisplayed() && phoneError.getText().contains(expected)) {
                test.log(Status.PASS, "Phone error message validated: " + expected);
                logger.info("Phone error validated");
                return true;
            }
        } catch (Exception e) {
            test.log(Status.WARNING, "Error element not visible or not found: " + e.getMessage());
            logger.warn("Error element not found", e);
        }
        return false;
    }

    public boolean verifyBookingShouldFail() throws IOException {
        try {
            if (summaryTable.isDisplayed()) {
                Reports.generateReport(driver, test, Status.FAIL, "❌ Booking succeeded unexpectedly! Summary is visible.");
                logger.error("Booking failed validation: Summary visible");
                return false;
            }
        } catch (Exception e) {
            Reports.generateReport(driver, test, Status.PASS, "✅ Booking failed as expected. Summary not visible.");
            logger.info("Booking failure confirmed");
            return true;
        }
        return false; 
    }
}
