Feature: Login to ParaBank

  Scenario: Successful Login
    Given I navigate to the ParaBank login page
    When I enter username "john"
    And I enter password "demo"
    And I click on Login
    Then I should see the home page