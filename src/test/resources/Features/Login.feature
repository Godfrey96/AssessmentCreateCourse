@login
Feature: Login

  @ValidLogin
  Scenario: Login to Ndosi Automation Website and open the admin panel
    Given I am on home page
    And I click login button
    And I enter email mogau@gmail.com
    And I enter password @123456789
    When I click submit button
    Then I should be logged in successfully
    When I click the menu option
    And I click the admin panel option
    Then I should be taken to the admin panel
    When I click the course option
#