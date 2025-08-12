package com.cab.cucumber.definitions;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.cab.cucumber.hooks.Hook;
import com.cab.cucumber.pages.BookingsPage;
import com.cab.cucumber.pages.HomePage;
import com.cab.cucumber.utils.ExcelUtil;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookingStepDefinitions {
	public WebDriver driver = Hook.driver;
	HomePage obj;
	ExtentTest test = Hook.test;
	BookingsPage booking = new BookingsPage(driver, test);
	 List<Map<String, String>> data;
	    Map<String, String> testRow;

	@Given("User is on the booking page")
	public void user_is_on_the_booking_page() throws IOException {
		obj = new HomePage(driver, test);
		Assert.assertTrue(obj.clickBooking());
	}

	@When("User fills the booking form with {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void user_fills_the_booking_form(String name, String email, String phone, String passengerCount,
                                            String trip, String cabType, String carType,
                                            String date, String time, String tripType) throws IOException {
        booking.fillBookingForm(name, email, phone, passengerCount, trip, cabType, carType, date, time, tripType);
    }
	
	 @And("User submits the booking")
	    public void user_submits_the_booking() {
	        booking.submitBooking();
	    }
	 
	 @Then("Booking should be successful")
	    public void booking_should_be_successful() throws IOException {
	        Assert.assertTrue(booking.verifyBookingSuccess(), "Booking summary was not displayed.");
	    }

	    @Then("Error message {string} should be displayed")
	    public void error_message_should_be_displayed(String expectedMessage) throws IOException {
	        Assert.assertTrue(booking.verifyErrorMessage(expectedMessage), "Expected error message not found: " + expectedMessage);
	    }
	    
	    @Then("Booking should fail")
	    public void booking_should_fail() throws IOException {
	        boolean failedAsExpected = booking.verifyBookingShouldFail();
	        Assert.assertTrue(failedAsExpected, "Booking did not fail as expected!");
	    }
    
	    @When("User reads booking data from Excel sheet {string} and row {int}")
	    public void user_reads_excel_data(String sheet, Integer rowNum) {
	        driver.get("https://webapps.tekstac.com/SeleniumApp2/CallTaxiService/booking.html");

	        data = ExcelUtil.getData(sheet);

	        if (data == null || data.isEmpty()) {
	            throw new RuntimeException("❌ No data found in Excel sheet: " + sheet);
	        }

	        if (rowNum < 0 || rowNum >= data.size()) {
	            throw new IndexOutOfBoundsException("❌ Row " + rowNum + " is out of bounds. Sheet '" + sheet + "' has " + data.size() + " data rows (0-based index).");
	        }

	        testRow = data.get(rowNum);
	    }
	    
	    
	    @When("User fills the form using Excel data")
	    public void user_fills_form_excel() {
	        if (testRow == null) {
	            throw new RuntimeException(" Test row data is null. Ensure 'user_reads_excel_data' step executed correctly.");
	        }

	        booking.fillBookingForm(
	        	    testRow.get("name"),
	        	    testRow.get("email"),
	        	    testRow.get("phone"),
	        	    testRow.get("passengerCount"),
	        	    testRow.get("trip"),
	        	    testRow.get("cabType"),
	        	    testRow.get("carType"),
	        	    testRow.get("date"),
	        	    testRow.get("time"),
	        	    testRow.get("tripType")
	        	);
	    }
}
