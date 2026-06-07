package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pom.*;
import com.automationexercise.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndShoppingTest extends BaseTest {

    @Test(groups = {"e2e"})
    public void verifyNewUserCanRegisterLoginAddProductAndPlaceOrder() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should load correctly");

        SignupLoginPage signupLoginPage = homePage.openSignupLoginPage();
        AccountInformationPage accountInformationPage = signupLoginPage.startSignup(TestData.SIGNUP_USER_NAME, TestData.uniqueEmail());
        AccountCreatedPage accountCreatedPage = accountInformationPage.createAccount(
                TestData.FIRST_NAME,
                TestData.LAST_NAME,
                TestData.PASSWORD,
                TestData.ADDRESS,
                TestData.COUNTRY,
                TestData.STATE,
                TestData.CITY,
                TestData.ZIPCODE,
                TestData.MOBILE_NUMBER
        );
        Assert.assertTrue(accountCreatedPage.isAccountCreatedMessageVisible(), "Account should be created successfully");

        HomePage loggedInHomePage = accountCreatedPage.continueToHomePage();
        Assert.assertTrue(loggedInHomePage.loggedInText().contains("Logged in as"), "Logged in user name should be shown");

        CartPage cartPage = loggedInHomePage.openProductsPage()
                .searchProduct(TestData.PRODUCT_SEARCH_TEXT)
                .addFirstProductAndOpenCart();
        Assert.assertTrue(cartPage.isProductVisibleInCart(), "Product should be visible in cart");

        PaymentPage paymentPage = cartPage.proceedToCheckout().placeOrder("E2E order from automation framework");
        paymentPage.payWithCard(
                TestData.CARD_HOLDER_NAME,
                TestData.CARD_NUMBER,
                TestData.CARD_CVC,
                TestData.CARD_EXPIRY_MONTH,
                TestData.CARD_EXPIRY_YEAR
        );
        Assert.assertTrue(paymentPage.isOrderPlacedMessageVisible(), "Order should be placed successfully");
    }
}
