@Smoke
Feature: Create ServiceCode

  Scenario Outline: Successfully create a new service code
    Given the service code creation API is available
    When  the user creates a service code with identifier "<svcCodeMod>"
    Then the response status should be 200
    And responseSource should be "sys"
    And the response should contain success message

    Examples:
      | svcCodeMod   |
      | Covid.19.005 |
      | Covid.19.006 |
