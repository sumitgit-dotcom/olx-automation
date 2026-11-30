Feature: OLX Search Functionality

  @SearchTest
  Scenario: Search for flats and apartments and print the results
    Given I navigate to the OLX India home page
    When I type "flats" in the search box
    And I click on the search icon
    Then I print the output displaying on the next page