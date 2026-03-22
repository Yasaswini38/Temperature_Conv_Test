Feature: Temperature Converter Validations
  As a user, I want to convert temperatures and view city offsets.

  Background:
    Given I navigate to the Temperature Converter application

  # --- Functional Tests (Mapped from TemperatureConverterTest.java) ---

  Scenario: TC_011 - Empty field submission
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "" into the temperature field
    And I click Calculate
    Then the temperature error should be "Please enter temperature value!"

  Scenario: TC_012 - Scientific notation 'e' submission
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "2e5" into the temperature field
    And I click Calculate
    Then the temperature error should NOT be "Please enter temperature value!"

  Scenario: TC_016 - Decimal input validation
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "25.5" into the temperature field
    And I click Calculate
    Then the Celsius label should contain "25.00"

  Scenario: TC_021 - Absolute Zero boundary validation
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "-273.15" into the temperature field
    And I click Calculate
    Then the temperature error should be ""
    And the Celsius label should contain "-273.15"

  Scenario: TC_028 - Upper Boundary Overflow
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "1000.01" into the temperature field
    And I click Calculate
    Then the temperature error should be "Temperature is too high! Please enter correct value"

  Scenario: TC_041 - Celsius to Fahrenheit conversion
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "30" into the temperature field
    And I click Calculate
    Then the Fahrenheit label should contain "86.00"
    And the Kelvin label should contain "303.15"

  Scenario: TC_071 - Chennai standalone offset validation
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "30" into the temperature field
    And I click Calculate
    Then the highlighted city temperature should contain "30.00"

  Scenario: TC_072 - Mumbai standalone offset validation
    When I select the "C" unit
    And I select the city "Chennai"
    And I enter "30" into the temperature field
    And I click Calculate
    Then the city card for "Mumbai" should contain "28.00"

  # --- Data-Driven Tests (Mapped from CityOffsetDataDrivenTest.java) ---

  Scenario Outline: Data-driven verification of city temperature offsets
    When I select the "<Unit>" unit
    And I select the city "<BaseCity>"
    And I enter "<BaseTemp>" into the temperature field
    And I click Calculate
    Then the temperature for target city "<TargetCity>" compared to base "<BaseCity>" should contain "<ExpectedCityTemp>"

    Examples:
      | Unit | BaseTemp | BaseCity | TargetCity | ExpectedCityTemp |
      | C    | 30       | Chennai  | Chennai    | 30.00            |
      | C    | 30       | Chennai  | Mumbai     | 28.00            |
      | C    | 30       | Chennai  | Delhi      | 28.00            |
      | C    | 30       | Chennai  | Pune       | 31.00            |