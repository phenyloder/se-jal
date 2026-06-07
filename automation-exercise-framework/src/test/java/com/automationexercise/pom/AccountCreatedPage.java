package com.automationexercise.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountCreatedPage extends BasePage {
    private final By accountCreatedHeading = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountCreatedMessageVisible() {
        return isDisplayed(accountCreatedHeading);
    }

    public HomePage continueToHomePage() {
        click(continueButton);
        return new HomePage(driver);
    }
}
