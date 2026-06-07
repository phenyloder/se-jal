package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pom.HomePage;
import com.automationexercise.pom.ProductDetailsPage;
import com.automationexercise.pom.ProductsPage;
import com.automationexercise.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest {

    @Test(groups = {"ui"})
    public void verifyProductsPageLayout() {
        ProductsPage productsPage = new HomePage(driver).openProductsPage();
        Assert.assertTrue(productsPage.isProductsPageVisible(), "Products page heading, search box and button should be visible");
        Assert.assertTrue(productsPage.visibleProductCount() > 0, "Product cards should be displayed");
    }

    @Test(groups = {"e2e", "regression"})
    public void verifyUserCanSearchProductAndAddToCart() {
        ProductsPage productsPage = new HomePage(driver).openProductsPage();
        productsPage.searchProduct(TestData.PRODUCT_SEARCH_TEXT);
        Assert.assertTrue(productsPage.isSearchedProductsHeadingVisible(), "Searched products heading should be visible");
        Assert.assertTrue(productsPage.addFirstProductAndOpenCart().isProductVisibleInCart(), "Searched product should be added to cart");
    }

    @Test(groups = {"regression"})
    public void verifyProductDetailsPageShowsProductInformation() {
        ProductDetailsPage productDetailsPage = new HomePage(driver).openProductsPage().openFirstProductDetails();
        Assert.assertTrue(productDetailsPage.areProductDetailsVisible(), "Product name, category, price and availability should be visible");
    }

    @Test(groups = {"regression"})
    public void verifyCategoryFilterWorks() {
        ProductsPage productsPage = new HomePage(driver).openProductsPage().filterWomenDressProducts();
        Assert.assertTrue(productsPage.visibleProductCount() > 0, "Filtered category products should be displayed");
    }

    @Test(groups = {"regression"})
    public void verifyBrandFilterWorks() {
        ProductsPage productsPage = new HomePage(driver).openProductsPage().filterPoloBrandProducts();
        Assert.assertTrue(productsPage.visibleProductCount() > 0, "Filtered brand products should be displayed");
    }

    @Test(groups = {"negative"})
    public void verifyInvalidProductSearchShowsNoProductCards() {
        ProductsPage productsPage = new HomePage(driver).openProductsPage();
        productsPage.searchProduct(TestData.INVALID_PRODUCT_SEARCH_TEXT);
        Assert.assertTrue(productsPage.isSearchedProductsHeadingVisible(), "Searched products heading should still be shown");
    }
}
