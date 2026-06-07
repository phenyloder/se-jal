package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pom.CartPage;
import com.automationexercise.pom.HomePage;
import com.automationexercise.pom.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartPageTest extends BaseTest {

    @Test(groups = {"ui"})
    public void verifyCartTableLayoutAfterAddingProduct() {
        CartPage cartPage = new HomePage(driver).openProductsPage().addFirstProductAndOpenCart();
        Assert.assertTrue(cartPage.isCartTableVisible(), "Cart table should be visible");
        Assert.assertTrue(cartPage.isProductVisibleInCart(), "Product image, name, price, quantity and total should be visible");
    }

    @Test(groups = {"regression"})
    public void verifyMultipleProductsCanBeAddedToCart() {
        ProductsPage productsPage = new HomePage(driver).openProductsPage().addTwoProductsToCart();
        CartPage cartPage = new HomePage(driver).openCartPage();
        Assert.assertTrue(cartPage.cartProductCount() >= 2, "Multiple products should be added to cart");
    }

    @Test(groups = {"regression"})
    public void verifyProductCanBeRemovedFromCart() {
        CartPage cartPage = new HomePage(driver).openProductsPage().addFirstProductAndOpenCart();
        cartPage.removeFirstProduct();
        Assert.assertTrue(cartPage.isEmptyCartMessageVisible(), "Cart should show empty message after product removal");
    }

    @Test(groups = {"regression"})
    public void verifyProductQuantityFromDetailsPage() {
        CartPage cartPage = new HomePage(driver).openProductsPage()
                .openFirstProductDetails()
                .addProductWithQuantityAndOpenCart("3");
        Assert.assertEquals(cartPage.firstProductQuantity(), "3", "Cart quantity should match selected quantity");
    }

    @Test(groups = {"negative"})
    public void verifyGuestUserIsAskedToLoginBeforeCheckout() {
        CartPage cartPage = new HomePage(driver).openProductsPage().addFirstProductAndOpenCart();
        Assert.assertTrue(cartPage.proceedToCheckoutAsGuest().isLoginFormVisible(), "Guest user should be redirected to login/signup before checkout");
    }
}
