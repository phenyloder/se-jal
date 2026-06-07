package com.automationexercise.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {
    private final By productName = By.cssSelector(".product-information h2");
    private final By productCategory = By.xpath("//div[@class='product-information']/p[contains(.,'Category')]");
    private final By productPrice = By.cssSelector(".product-information span span");
    private final By productAvailability = By.xpath("//b[contains(.,'Availability')]");
    private final By quantityInput = By.id("quantity");
    private final By addToCartButton = By.cssSelector("button.cart");
    private final By viewCartLinkOnPopup = By.xpath("//u[contains(.,'View Cart')]");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean areProductDetailsVisible() {
        return isDisplayed(productName) && isDisplayed(productCategory)
                && isDisplayed(productPrice) && isDisplayed(productAvailability);
    }

    public CartPage addProductWithQuantityAndOpenCart(String quantity) {
        type(quantityInput, quantity);
        click(addToCartButton);
        click(viewCartLinkOnPopup);
        return new CartPage(driver);
    }
}
