package com.temperature.steps;

import com.temperature.hooks.Hooks;
import com.temperature.pages.TemperatureConverterPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class TemperatureSteps {

    TemperatureConverterPage page = new TemperatureConverterPage(Hooks.driver);

    @Given("I navigate to the Temperature Converter application")
    public void i_navigate_to_app() {
        page.open("https://cognizant-internship-project1-v2.vercel.app/");
    }

    @When("I select the {string} unit")
    public void i_select_unit(String unit) {
        page.selectUnit(unit);
    }

    @When("I select the city {string}")
    public void i_select_city(String city) {
        page.selectCity(city);
    }

    @When("I enter {string} into the temperature field")
    public void i_enter_temp(String temp) {
        page.enterTemperature(temp);
    }

    @When("I click Calculate")
    public void i_click_calculate() {
        page.clickCalculate();
        try { Thread.sleep(500); } catch (InterruptedException e) {} 
    }

    @Then("the temperature error should be {string}")
    public void verify_temp_error(String expectedError) {
        Assert.assertEquals(page.getTemperatureError(), expectedError);
    }

    @Then("the temperature error should NOT be {string}")
    public void verify_temp_error_not_equal(String unexpectedError) {
        Assert.assertFalse(page.getTemperatureError().equals(unexpectedError),
                "Expected error to NOT be: " + unexpectedError);
    }

    @Then("the Celsius label should contain {string}")
    public void verify_celsius_label(String expectedText) {
        Assert.assertTrue(page.getCelsiusLabel().contains(expectedText),
                "Expected Celsius label to contain: " + expectedText);
    }

    @Then("the Fahrenheit label should contain {string}")
    public void verify_fahrenheit_label(String expectedText) {
        Assert.assertTrue(page.getFahrenheitLabel().contains(expectedText),
                "Expected Fahrenheit label to contain: " + expectedText);
    }

    @Then("the Kelvin label should contain {string}")
    public void verify_kelvin_label(String expectedText) {
        Assert.assertTrue(page.getKelvinLabel().contains(expectedText),
                "Expected Kelvin label to contain: " + expectedText);
    }

    @Then("the highlighted city temperature should contain {string}")
    public void verify_highlighted_city_temp(String expectedTemp) {
        Assert.assertTrue(page.getHighlightText().contains(expectedTemp),
                "Expected highlighted section to contain: " + expectedTemp);
    }

    @Then("the city card for {string} should contain {string}")
    public void verify_city_card_temp(String targetCity, String expectedTemp) {
        Assert.assertTrue(page.getCityCardTemperature(targetCity).contains(expectedTemp),
                "Expected city card for " + targetCity + " to contain: " + expectedTemp);
    }

    @Then("the temperature for target city {string} compared to base {string} should contain {string}")
    public void verify_city_offset(String targetCity, String baseCity, String expectedTemp) {
        String actualTemp;
        if (baseCity.equalsIgnoreCase(targetCity)) {
            actualTemp = page.getHighlightText(); 
        } else {
            actualTemp = page.getCityCardTemperature(targetCity);
        }
        Assert.assertTrue(actualTemp.contains(expectedTemp),
                "Expected " + expectedTemp + " for " + targetCity + ", got: " + actualTemp);
    }
}