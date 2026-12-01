@electronics @budget-filter @regression @only-this-test
Feature: OLX Electronics & Appliances - Washing Machine Budget Filter

  Scenario: Apply budget range filter 0-15000 on Washing Machines
    Given I am on the OLX home page
    When I navigate to Electronics & Appliances and select Washing Machines
    And I apply the budget filter for 0 to 15000
    Then the budget range filter should be applied successfully
    And I print the output displaying on the next page