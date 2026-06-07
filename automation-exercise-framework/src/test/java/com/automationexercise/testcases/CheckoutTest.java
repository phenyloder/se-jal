package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pom.CartPage;
import com.automationexercise.pom.CheckoutPage;
import com.automationexercise.pom.HomePage;
import com.automationexercise.pom.PaymentPage;
import com.automationexercise.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifyCheckoutPageShowsAddressAndOrderSummary() {
        HomePage homePage = new HomePage(driver).openSignupLoginPage()
                .login(BaseTest.validEmail, BaseTest.validPassword);
        CartPage cartPage = homePage.openProductsPage().searchProduct(TestData.PRODUCT_SEARCH_TEXT).addFirstProductAndOpenCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        Assert.assertTrue(checkoutPage.isCheckoutPageVisible(), "Checkout address and order summary should be visible");
    }

    @Test(groups = {"e2e", "regression"})
    public void verifyLoggedInUserCanPlaceOrderAndDownloadInvoice() {
        HomePage homePage = new HomePage(driver).openSignupLoginPage()
                .login(BaseTest.validEmail, BaseTest.validPassword);
        CartPage cartPage = homePage.openProductsPage().searchProduct(TestData.PRODUCT_SEARCH_TEXT).addFirstProductAndOpenCart();
        PaymentPage paymentPage = cartPage.proceedToCheckout().placeOrder("Please deliver between 10 AM and 6 PM");

        Assert.assertTrue(paymentPage.isPaymentFormVisible(), "Payment form should be visible");
        paymentPage.payWithCard(
                TestData.CARD_HOLDER_NAME,
                TestData.CARD_NUMBER,
                TestData.CARD_CVC,
                TestData.CARD_EXPIRY_MONTH,
                TestData.CARD_EXPIRY_YEAR
        );

        Assert.assertTrue(paymentPage.isOrderPlacedMessageVisible(), "Order placed message should be visible");
        Assert.assertTrue(paymentPage.isInvoiceDownloadAvailable(), "Download invoice option should be visible");
    }
}
