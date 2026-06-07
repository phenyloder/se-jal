package com.automationexercise.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private final By deliveryAddressBox = By.id("address_delivery");
    private final By billingAddressBox = By.id("address_invoice");
    private final By orderReviewTable = By.cssSelector(".cart_info");
    private final By commentBox = By.name("message");
    private final By placeOrderButton = By.xpath("//a[contains(.,'Place Order')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCheckoutPageVisible() {
        return isDisplayed(deliveryAddressBox) && isDisplayed(billingAddressBox) && isDisplayed(orderReviewTable);
    }

    public boolean areAddressDetailsVisible() {
        return isDisplayed(deliveryAddressBox) && isDisplayed(billingAddressBox);
    }

    public PaymentPage placeOrder(String orderComment) {
        type(commentBox, orderComment);
        click(placeOrderButton);
        return new PaymentPage(driver);
    }
}
