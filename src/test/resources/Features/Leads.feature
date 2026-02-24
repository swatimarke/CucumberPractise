@xyz
Feature: All lead functionality

    @lead @chetana
    Scenario: Create_lead_with_mandatory_fields_TC04
      Given User should be on login page
      When User enters valid credentials and click on login
      When user click on new lead link
      And user enters lastname and company and click on save button
      Then lead should be created successfully

    @swati
    Scenario: Multi_lead_creation_TC05
        Given User should be on login page
        When User enters valid credentials and click on login
        And click on new lead and fill mandatory info and save and validate lead creation
          | lastname | company  |
          | Shah     | BJP      |
          | Gandhi   | Congress |
          | Pawar    | NCP      |
      And click on logout and close the browser