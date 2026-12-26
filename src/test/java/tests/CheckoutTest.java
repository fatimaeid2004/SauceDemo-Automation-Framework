
package tests;

import base.BaseTest;
import config.Config;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Allure;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("E-Commerce Application")
@Feature("Checkout")
public class CheckoutTest extends BaseTest {

    @Test
    @Story("Complete Checkout Information")
    @DisplayName("Verify Checkout Information")
    @Description("Verify that the user can enter checkout information and navigate to the overview page.")
    @Severity(SeverityLevel.CRITICAL)
    public void checkoutInformationTest() {

        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        Allure.step("Login with valid credentials", () -> {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(Config.STANDARD_USERNAME, Config.PASSWORD);
        });

        Allure.step("Add product to cart and open cart", () -> {
            ProductsPage productsPage = new ProductsPage(driver);
            productsPage.addProductToCart();
            productsPage.openShoppingCart();
        });

        Allure.step("Open Checkout page", () -> {
            CartPage cartPage = new CartPage(driver);
            cartPage.clickCheckout();
        });

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Allure.step("Enter checkout information", () -> {
            checkoutPage.enterFirstName(Config.FIRST_NAME);
            checkoutPage.enterLastName(Config.LAST_NAME);
            checkoutPage.enterPostalCode(Config.POSTAL_CODE);
        });

        Allure.step("Continue to Checkout Overview", () -> {
            checkoutPage.clickContinue();
        });

        Allure.step("Verify navigation to Checkout Overview", () -> {
            String actualTitle = driver.findElement(
                    org.openqa.selenium.By.className("title")
            ).getText();

            assertEquals("Checkout: Overview", actualTitle);
        });
    }

    @Test
    @Story("Cancel Checkout")
    @DisplayName("Verify Cancel Checkout")
    @Description("Verify that clicking Cancel returns the user to the shopping cart.")
    @Severity(SeverityLevel.NORMAL)
    public void cancelCheckoutTest() {

        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        Allure.step("Login with valid credentials", () -> {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(Config.STANDARD_USERNAME, Config.PASSWORD);
        });

        Allure.step("Add product to cart and open cart", () -> {
            ProductsPage productsPage = new ProductsPage(driver);
            productsPage.addProductToCart();
            productsPage.openShoppingCart();
        });

        Allure.step("Open Checkout page", () -> {
            CartPage cartPage = new CartPage(driver);
            cartPage.clickCheckout();
        });

        Allure.step("Cancel Checkout", () -> {
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            checkoutPage.clickCancel();
        });

        Allure.step("Verify return to shopping cart", () -> {
            String actualTitle = driver.findElement(
                    org.openqa.selenium.By.className("title")
            ).getText();

            assertEquals("Your Cart", actualTitle);
        });
    }

    @Test
    @Story("Validate Required First Name")
    @DisplayName("Verify Empty First Name")
    @Description("Verify that an error message appears when the First Name field is empty.")
    @Severity(SeverityLevel.NORMAL)
    public void emptyFirstNameTest() {

        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        Allure.step("Login with valid credentials", () -> {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(Config.STANDARD_USERNAME, Config.PASSWORD);
        });

        Allure.step("Add product to cart and open cart", () -> {
            ProductsPage productsPage = new ProductsPage(driver);
            productsPage.addProductToCart();
            productsPage.openShoppingCart();
        });

        Allure.step("Open Checkout page", () -> {
            CartPage cartPage = new CartPage(driver);
            cartPage.clickCheckout();
        });

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Allure.step("Enter remaining checkout information", () -> {
            checkoutPage.enterLastName(Config.LAST_NAME);
            checkoutPage.enterPostalCode(Config.POSTAL_CODE);
        });

        Allure.step("Continue without First Name", () -> {
            checkoutPage.clickContinue();
        });

        Allure.step("Verify First Name validation message", () -> {
            String actualError = driver.findElement(
                    org.openqa.selenium.By.cssSelector("[data-test='error']")
            ).getText();

            assertEquals("Error: First Name is required", actualError);
        });
    }

    @Test
    @Story("Validate Required Last Name")
    @DisplayName("Verify Empty Last Name")
    @Description("Verify that an error message appears when the Last Name field is empty.")
    @Severity(SeverityLevel.NORMAL)
    public void emptyLastNameTest() {

        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        Allure.step("Login with valid credentials", () -> {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(Config.STANDARD_USERNAME, Config.PASSWORD);
        });

        Allure.step("Add product to cart and open cart", () -> {
            ProductsPage productsPage = new ProductsPage(driver);
            productsPage.addProductToCart();
            productsPage.openShoppingCart();
        });

        Allure.step("Open Checkout page", () -> {
            CartPage cartPage = new CartPage(driver);
            cartPage.clickCheckout();
        });

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Allure.step("Enter remaining checkout information", () -> {
            checkoutPage.enterFirstName(Config.FIRST_NAME);
            checkoutPage.enterPostalCode(Config.POSTAL_CODE);
        });

        Allure.step("Continue without Last Name", () -> {
            checkoutPage.clickContinue();
        });

        Allure.step("Verify Last Name validation message", () -> {
            String actualError = driver.findElement(
                    org.openqa.selenium.By.cssSelector("[data-test='error']")
            ).getText();

            assertEquals("Error: Last Name is required", actualError);
        });
    }

    @Test
    @Story("Validate Required Postal Code")
    @DisplayName("Verify Empty Postal Code")
    @Description("Verify that an error message appears when the Postal Code field is empty.")
    @Severity(SeverityLevel.NORMAL)
    public void emptyPostalCodeTest() {

        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        Allure.step("Login with valid credentials", () -> {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(Config.STANDARD_USERNAME, Config.PASSWORD);
        });

        Allure.step("Add product to cart and open cart", () -> {
            ProductsPage productsPage = new ProductsPage(driver);
            productsPage.addProductToCart();
            productsPage.openShoppingCart();
        });

        Allure.step("Open Checkout page", () -> {
            CartPage cartPage = new CartPage(driver);
            cartPage.clickCheckout();
        });

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Allure.step("Enter remaining checkout information", () -> {
            checkoutPage.enterFirstName(Config.FIRST_NAME);
            checkoutPage.enterLastName(Config.LAST_NAME);
        });

        Allure.step("Continue without Postal Code", () -> {
            checkoutPage.clickContinue();
        });

        Allure.step("Verify Postal Code validation message", () -> {
            String actualError = driver.findElement(
                    org.openqa.selenium.By.cssSelector("[data-test='error']")
            ).getText();

            assertEquals("Error: Postal Code is required", actualError);
        });
    }
}



