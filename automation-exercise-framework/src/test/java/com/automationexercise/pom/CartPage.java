package com.automationexercise.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private final By cartTable = By.id("cart_info");
    private final By cartRows = By.cssSelector("#cart_info_table tbody tr");
    private final By firstProductImage = By.cssSelector(".cart_product img");
    private final By firstProductName = By.cssSelector(".cart_description h4 a");
    private final By firstProductPrice = By.cssSelector(".cart_price p");
    private final By firstProductQuantity = By.cssSelector(".cart_quantity button");
    private final By firstProductTotal = By.cssSelector(".cart_total_price");
    private final By firstDeleteButton = By.cssSelector(".cart_quantity_delete");
    private final By proceedToCheckoutButton = By.xpath("//a[contains(.,'Proceed To Checkout')]");
    private final By registerLoginLinkOnCheckoutPopup = By.xpath("//u[contains(.,'Register / Login')]");
    private final By emptyCartMessage = By.xpath("//*[contains(.,'Cart is empty')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartTableVisible() {
        return isDisplayed(cartTable);
    }

    public boolean isProductVisibleInCart() {
        return isDisplayed(firstProductImage) && isDisplayed(firstProductName)
                && isDisplayed(firstProductPrice) && isDisplayed(firstProductQuantity) && isDisplayed(firstProductTotal);
    }

    public int cartProductCount() {
        return visibleElements(cartRows).size();
    }

    public String firstProductQuantity() {
        return textOf(firstProductQuantity);
    }

    public void removeFirstProduct() {
        click(firstDeleteButton);
    }

    public CheckoutPage proceedToCheckout() {
        click(proceedToCheckoutButton);
        return new CheckoutPage(driver);
    }

    public SignupLoginPage proceedToCheckoutAsGuest() {
        click(proceedToCheckoutButton);
        click(registerLoginLinkOnCheckoutPopup);
        return new SignupLoginPage(driver);
    }

    public boolean isEmptyCartMessageVisible() {
        return isDisplayed(emptyCartMessage);
    }
}
