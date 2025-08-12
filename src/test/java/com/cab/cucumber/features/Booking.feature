@Bookings
Feature: Booking Functionality Validation

  @Valid
  Scenario: Booking with row 0 from Excel data
    Given User reads booking data from Excel sheet "Sheet1" and row 0
    When User fills the form using Excel data
    And User submits the booking
    Then Booking should be successful

  @Missing
  Scenario Outline: Booking with missing required fields
    Given User is on the booking page
    When User fills the booking form with "<name>", "<email>", "<phone>", "<passengerCount>", "<trip>", "<cabType>", "<carType>", "<date>", "<time>", "<tripType>"
    And User submits the booking
    Then Error message "<error>" should be displayed

    Examples: 
      | name  | email         | phone      | passengerCount | trip  | cabType | carType | date       | time  | tripType   | error                         |
      |       | test@mail.com | 9999988888 |              1 | local | Sedan   | AC      | 2025-08-01 | 09:00 | one way    | Please enter the name         |
      |Souvick|               | 8888777766 |              1 | local | Micro   | Non-Ac  | 2025-08-01 | 09:00 | one way    | Please enter the email        |
      | IP    | IP@a.com      |            |              2 | long  | Suv     | AC      | 2025-08-01 | 09:00 | round trip | Please enter the Phone number |

  @Invalid
  Scenario Outline: Booking with invalid data
    Given User is on the booking page
    When User fills the booking form with "<name>", "<email>", "<phone>", "<passengerCount>", "<trip>", "<cabType>", "<carType>", "<date>", "<time>", "<tripType>"
    And User submits the booking
    Then Booking should fail

    Examples: 
      | name  | email       | phone      | passengerCount | trip  | cabType | carType | date       | time  | tripType   |
      |   123 | IP@test.com | 9856741526 |              2 | local | Sedan   | AC      | 2025-08-05 | 12:00 | one way    |
      |Souvick| ab          | 9999999999 |              2 | long  | Suv     | Non-Ac  | 2025-08-06 | 15:00 | round trip |
      | IP123 | IP@test.com |        123 |              2 | long  | Mini    | AC      | 2025-08-07 | 01:00 | round trip |
