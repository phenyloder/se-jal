package com.automationexercise.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {
    private final By nameOnCardInput = By.name("name_on_card");
    private final By cardNumberInput = By.name("card_number");
    private final By cvcInput = By.name("cvc");
    private final By expiryMonthInput = By.name("expiry_month");
    private final By expiryYearInput = By.name("expiry_year");
    private final By payAndConfirmButton = By.id("submit");
    private final By orderPlacedHeading = By.cssSelector("h2[data-qa='order-placed']");
    private final By downloadInvoiceButton = By.xpath("//a[contains(.,'Download Invoice')]");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPaymentFormVisible() {
        return isDisplayed(nameOnCardInput) && isDisplayed(cardNumberInput)
                && isDisplayed(cvcInput) && isDisplayed(expiryMonthInput)
                && isDisplayed(expiryYearInput) && isDisplayed(payAndConfirmButton);
    }

    public PaymentPage payWithCard(String cardHolderName, String cardNumber, String cvc, String expiryMonth, String expiryYear) {
        type(nameOnCardInput, cardHolderName);
        type(cardNumberInput, cardNumber);
        type(cvcInput, cvc);
        type(expiryMonthInput, expiryMonth);
        type(expiryYearInput, expiryYear);
        click(payAndConfirmButton);
        return this;
    }

    public boolean isOrderPlacedMessageVisible() {
        return isDisplayed(orderPlacedHeading);
    }

    public boolean isInvoiceDownloadAvailable() {
        return isDisplayed(downloadInvoiceButton);
    }

    public HomePage continueToHomePage() {
        click(continueButton);
        return new HomePage(driver);
    }
}
