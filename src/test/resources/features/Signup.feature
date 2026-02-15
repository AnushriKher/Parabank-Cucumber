Feature: Signup for ParaBank

  Scenario: Successful Signup
    Given I navigate to the ParaBank signup page
    When I enter first name "John"
    And I enter last name "Doe"
    And I enter address "123 Test Street"
    And I enter city "Test City"
    And I enter state "Test State"
    And I enter zip code "12345"
    And I enter phone "1234567890"
    And I enter SSN "123-45-6789"
    And I enter signup username "johndoe"
    And I enter signup password "password123"
    And I enter confirm password "password123"
    And I click on Register
    Then I should see the success message
