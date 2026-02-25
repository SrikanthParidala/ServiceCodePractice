@Smoke
Feature: Retrieve ServiceCode Details

  Scenario Outline: Retrieve ServiceCode Details by providing identifier with limit
    Given the ServiceCodeDetails API is available
    When the user retrieves service code  with identifier "<identifier>"
    And limits the results to <limit>
    Then the response status should be 200
    And the system should return the matching service code details
    And the number of returned records should not exceed <limit>

    Examples:
      | identifier | limit |
      | Covid      | 5     |
      | Covid      | 2     |
