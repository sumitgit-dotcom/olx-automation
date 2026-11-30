Feature: OLX Post Ad Login Flow

  @PostAd
  Scenario: Enter phone number to login while posting an ad
    Given I navigate to the OLX India home page
    When I click on the Post Ads button
    And I click on Continue with Phone button
    And I enter the phone number "8871220199"
    Then I click on the Next button