package com.temperature.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class TemperatureConverterPage {

    private WebDriver driver;

    // ----- Unit radio buttons -----
    @FindBy(id = "celsius")
    private WebElement radioCelsius;

    @FindBy(id = "fahrenheit")
    private WebElement radioFahrenheit;

    @FindBy(id = "kelvin")
    private WebElement radioKelvin;

    // ----- Temperature input + error -----
    @FindBy(id = "temperature")
    private WebElement temperatureInput;

    @FindBy(id = "temperror")
    private WebElement tempError;

    // ----- City dropdown + error -----
    @FindBy(id = "city")
    private WebElement cityDropdown;

    @FindBy(id = "cityerror")
    private WebElement cityError;

    // ----- Result labels for C / F / K -----
    @FindBy(id = "unitLabel1")
    private WebElement unitLabelC;   

    @FindBy(id = "unitLabel2")
    private WebElement unitLabelF;   

    @FindBy(id = "unitLabel3")
    private WebElement unitLabelK;   

    // ----- Calculate button -----
    @FindBy(id = "calculateBtn")
    private WebElement calculateButton;

    // ----- Highlighted selected city area -----
    @FindBy(id = "highlightSection")
    private WebElement highlightSection;

    // ----- Other cities -----
    @FindBy(css = "#cityContainer .city-card")
    private List<WebElement> cityCards;

    public TemperatureConverterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ========== Navigation ==========
    public void open(String url) {
        driver.get(url);
    }

    // ========== Actions ==========
    public void selectUnit(String unit) {
        // Using JS Executor to bypass the <span> overlapping the radio buttons
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        switch (unit.toUpperCase()) {
            case "C":
                js.executeScript("arguments[0].click();", radioCelsius);
                break;
            case "F":
                js.executeScript("arguments[0].click();", radioFahrenheit);
                break;
            case "K":
                js.executeScript("arguments[0].click();", radioKelvin);
                break;
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unit);
        }
    }

    public void enterTemperature(String value) {
        temperatureInput.clear();
        temperatureInput.sendKeys(value);
    }

    public void selectCity(String cityName) {
        Select select = new Select(cityDropdown);
        select.selectByVisibleText(cityName);
    }

    public void clickCalculate() {
        calculateButton.click();
    }

    // ========== Getters for validation ==========
    public String getTemperatureError() {
        return tempError.getText().trim();
    }

    public String getCityError() {
        return cityError.getText().trim();
    }

    public String getCelsiusLabel() {
        return unitLabelC.getText().trim();
    }

    public String getFahrenheitLabel() {
        return unitLabelF.getText().trim();
    }

    public String getKelvinLabel() {
        return unitLabelK.getText().trim();
    }

    public String getHighlightText() {
        return highlightSection.getText().trim();
    }

    public String getCityCardTemperature(String cityName) {
        for (WebElement card : cityCards) {
            String name = card.getAttribute("data-city");
            // Safety check to prevent NullPointerExceptions
            if (name != null && name.trim().equalsIgnoreCase(cityName)) {
                WebElement tempElement = card.findElement(By.cssSelector(".city-temp"));
                return tempElement.getText().trim();
            }
        }
        return "";
    }
}