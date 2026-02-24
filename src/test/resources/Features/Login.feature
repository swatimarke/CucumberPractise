@xyz
Feature: Login Functionality
  Background:
    Given User should be on login page
    #When User enters valid credentials and click on login

@smoke @regression @defect1234
  Scenario: Valid_Login_TC01
    When User enters valid credentials and click on login
    Then User should be navigated to home page
    And user can verify the logout link


@sanity  @invalid
  Scenario: InValid_Login_TC02
    When User enters invalid credentials and click on login
    Then User should be navigated to login page
    And user can verify the error message

  @DF
  Scenario Outline: InValid_Login_TC03
    When User enters invalid credentials as username "<Userid>" and password "<password>"
    Then User should be navigated to login page
    And user can verify the error message
    Examples:
      | Userid | password |
      | admin1 | pwd1     |
      | admin2 | pwd2     |
      | admin3 | pwd3     |




