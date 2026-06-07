package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pom.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(groups = {"e2e", "smoke"})
    public void verifyHomePageLoadsCorrectly() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be displayed after application launch");
    }

    @Test(groups = {"ui"})
    public void verifyHomePageMainSectionsAreVisible() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isFeaturedProductsSectionVisible(), "Featured products section should be visible");
        Assert.assertTrue(homePage.isRecommendedItemsSectionVisible(), "Recommended items section should be visible");
    }

    @Test(groups = {"regression"})
    public void verifyProductsNavigationFromHomePage() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.openProductsPage().isProductsPageVisible(), "Products page should open from navigation menu");
        Assert.assertTrue(driver.getCurrentUrl().contains("/products"), "Products URL should be opened");
    }

    @Test(groups = {"regression"})
    public void verifyCartNavigationFromHomePage() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.openCartPage().currentUrl().contains("/view_cart"), "Cart page should open from navigation menu");
    }

    @Test(groups = {"regression"})
    public void verifySignupLoginNavigationFromHomePage() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.openSignupLoginPage().isLoginFormVisible(), "Login page should open from navigation menu");
    }
}
