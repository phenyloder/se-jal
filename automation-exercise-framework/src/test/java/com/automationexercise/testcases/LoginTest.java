package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pom.HomePage;
import com.automationexercise.pom.SignupLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"positive", "regression"})
    public void verifyValidUserCanLogin() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        HomePage homePage = signupLoginPage.login(BaseTest.validEmail, BaseTest.validPassword);
        Assert.assertTrue(homePage.loggedInText().contains("Logged in as"), "Logged in username should be visible");
    }

    @Test(groups = {"e2e", "regression"})
    public void verifyValidUserCanLoginAndLogout() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        HomePage homePage = signupLoginPage.login(BaseTest.validEmail, BaseTest.validPassword);
        SignupLoginPage loginPageAfterLogout = homePage.logout();
        Assert.assertTrue(loginPageAfterLogout.isLoginFormVisible(), "Login form should be visible after logout");
    }

    @Test(groups = {"negative", "regression"})
    public void verifyInvalidLoginShowsCorrectError() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        signupLoginPage.submitLogin("wrong.user@test.com", "wrong-password");
        Assert.assertTrue(signupLoginPage.isInvalidLoginErrorVisible(), "Invalid login error should be displayed");
    }

    @Test(groups = {"negative"})
    public void verifyBlankLoginDoesNotSubmit() {
        SignupLoginPage signupLoginPage = new HomePage(driver).openSignupLoginPage();
        signupLoginPage.submitLogin("", "");
        Assert.assertTrue(signupLoginPage.isLoginFormVisible(), "User should stay on login page for blank login fields");
    }
}
