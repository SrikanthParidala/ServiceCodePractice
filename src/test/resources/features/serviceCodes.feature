Feature: Fetch all the ServiceCodes

  Scenario: Retrieve all active service codes successfully
    Given ServiceCodes API is available
    When the client requests all service codes
    Then the response status should be 200
    And responseSource should be "sys"
    And the response should contain Service codes
