@Services
Feature: Cab Service Details Verification

  Scenario Outline: Verify different cab type details
    Given Navigate to Service page
    When User clicks on "<cabType>" link
    Then "<expectedHeading>" details should be displayed

    Examples: 
      | cabType | expectedHeading |
      | Mini    | Mini Cars       |
      | Micro   | Micro Cars      |
      | Sedan   | Sedan Cars      |
      | Suv     | Suv Cars        |
