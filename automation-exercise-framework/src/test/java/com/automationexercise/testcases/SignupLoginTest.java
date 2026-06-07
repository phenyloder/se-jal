package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pom.AccountCreatedPage;
import com.automationexercise.pom.AccountInformationPage;
import com.automationexercise.pom.HomePage;
import com.automationexercise.pom.SignupLoginPage;
import com.automationexercise.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignupLoginTest extends BaseTest {

    @Test(groups = {"ui"})
    public void verifySignupAndLoginFormsAreVisible() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        Assert.assertTrue(signupLoginPage.isSignupFormVisible(), "Signup form should be visible");
        Assert.assertTrue(signupLoginPage.isLoginFormVisible(), "Login form should be visible");
    }

    @Test(groups = {"ui", "regression"})
    public void verifyAccountInformationFormIsVisibleAfterSignup() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        AccountInformationPage accountInformationPage = signupLoginPage.startSignup(TestData.SIGNUP_USER_NAME, TestData.uniqueEmail());
        Assert.assertTrue(accountInformationPage.isAccountInformationFormVisible(), "Account information form should be displayed");
    }

    @Test(groups = {"e2e", "regression"})
    public void verifyNewUserCanCreateAccount() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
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

        Assert.assertTrue(accountCreatedPage.isAccountCreatedMessageVisible(), "Account created message should be visible");
    }

    @Test(groups = {"negative", "regression"})
    public void verifyExistingEmailShowsSignupError() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        signupLoginPage.submitSignup(TestData.SIGNUP_USER_NAME, BaseTest.validEmail);
        Assert.assertTrue(signupLoginPage.isExistingEmailErrorVisible(), "Existing email error should be displayed");
    }

    @Test(groups = {"negative"})
    public void verifyBlankSignupDoesNotOpenAccountInformationPage() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        signupLoginPage.submitSignup("", "");
        Assert.assertTrue(signupLoginPage.isSignupFormVisible(), "User should stay on signup page for blank signup fields");
    }
}
