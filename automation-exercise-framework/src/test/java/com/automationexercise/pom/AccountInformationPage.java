package com.automationexercise.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountInformationPage extends BasePage {
    private final By accountInfoHeading = By.xpath("//b[contains(.,'Enter Account Information')]");
    private final By titleMrRadioButton = By.id("id_gender1");
    private final By titleMrsRadioButton = By.id("id_gender2");
    private final By passwordInput = By.id("password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By addressInput = By.id("address1");
    private final By countryDropdown = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileNumberInput = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public AccountInformationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountInformationFormVisible() {
        return isDisplayed(accountInfoHeading) && isDisplayed(titleMrRadioButton) && isDisplayed(titleMrsRadioButton)
                && isDisplayed(passwordInput) && isDisplayed(dayDropdown) && isDisplayed(monthDropdown)
                && isDisplayed(yearDropdown) && isDisplayed(firstNameInput) && isDisplayed(lastNameInput)
                && isDisplayed(addressInput) && isDisplayed(createAccountButton);
    }

    public AccountCreatedPage createAccount(String firstName, String lastName, String password, String address,
                                            String country, String state, String city, String zipcode,
                                            String mobileNumber) {
        click(titleMrsRadioButton);
        type(passwordInput, password);
        selectByVisibleText(dayDropdown, "10");
        selectByVisibleText(monthDropdown, "May");
        selectByVisibleText(yearDropdown, "1995");
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(addressInput, address);
        selectByVisibleText(countryDropdown, country);
        type(stateInput, state);
        type(cityInput, city);
        type(zipcodeInput, zipcode);
        type(mobileNumberInput, mobileNumber);
        click(createAccountButton);
        return new AccountCreatedPage(driver);
    }

    public void submitEmptyRegistrationForm() {
        click(createAccountButton);
    }
}
