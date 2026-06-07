# Automation Exercise Selenium POM Framework

This framework is prepared for the Automation Exercise ecommerce use cases covering Home, Signup, Login, Products, Cart, Checkout, Payment, Contact Us, and full end-to-end shopping flow.

## Tech stack

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- WebDriverManager
- Page Object Model

## Package structure

```text
src/main/java/com/automationexercise
├── base
│   └── BrowserFactory.java
├── pages
│   ├── BasePage.java
│   ├── HomePage.java
│   ├── SignupLoginPage.java
│   ├── AccountInformationPage.java
│   ├── AccountCreatedPage.java
│   ├── ProductsPage.java
│   ├── ProductDetailsPage.java
│   ├── CartPage.java
│   ├── CheckoutPage.java
│   ├── PaymentPage.java
│   └── ContactUsPage.java
└── utils
    ├── ConfigReader.java
    └── TestData.java

src/test/java/com/automationexercise
├── base
│   └── BaseTest.java
└── tests
    ├── HomePageTest.java
    ├── SignupLoginTest.java
    ├── LoginTest.java
    ├── ProductPageTest.java
    ├── CartPageTest.java
    ├── CheckoutTest.java
    ├── ContactUsTest.java
    └── EndToEndShoppingTest.java
```

## Before running

Update these values in `src/test/resources/config.properties`:

```properties
validEmail=replace_with_registered_email@test.com
validPassword=replace_with_password
existingEmail=replace_with_existing_email@test.com
```

The registration tests create a unique email automatically.

## Run all tests

```bash
mvn clean test
```

## Run by group

```bash
mvn test -Dgroups=smoke
mvn test -Dgroups=regression
mvn test -Dgroups=e2e
mvn test -Dgroups=ui
mvn test -Dgroups=negative
```

## Notes

- Locators are kept inside page classes only.
- Test classes call page methods instead of directly using Selenium locators.
- Variable and method names are intentionally simple and readable.
- Some negative validations depend on how the live website handles HTML5 required fields, so those tests verify that the user stays on the same form when submission is blocked.
