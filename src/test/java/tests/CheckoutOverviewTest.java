

package tests;

import base.BaseTest;
import config.Config;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.CheckoutOverviewPage;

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
@Feature("Checkout Overview")
public class CheckoutOverviewTest extends BaseTest {

    @Test
    @Story("View Checkout Overview")
    @DisplayName("Verify Checkout Overview Details")
    @Description("Verify that the checkout overview displays the correct product name and total price.")
    @Severity(SeverityLevel.CRITICAL)
    public void checkoutOverviewTest() {

        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        Allure.step("Login with valid credentials", () -> {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(
                    Config.STANDARD_USERNAME,
                    Config.PASSWORD
            );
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

        Allure.step("Enter checkout information", () -> {
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            checkoutPage.enterFirstName(Config.FIRST_NAME);
            checkoutPage.enterLastName(Config.LAST_NAME);
            checkoutPage.enterPostalCode(Config.POSTAL_CODE);
            checkoutPage.clickContinue();
        });

        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(driver);

        Allure.step("Verify product name", () -> {
            assertEquals(
                    "Sauce Labs Backpack",
                    overviewPage.getProductName()
            );
        });

        Allure.step("Verify checkout total", () -> {
            assertEquals(
                    "Total: $32.39",
                    overviewPage.getSummaryTotal()
            );
        });
    }

    @Test
    @Story("Finish Checkout")
    @DisplayName("Verify Successful Checkout")
    @Description("Verify that clicking Finish completes the checkout process.")
    @Severity(SeverityLevel.CRITICAL)
    public void finishCheckoutTest() {

        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        Allure.step("Login with valid credentials", () -> {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(
                    Config.STANDARD_USERNAME,
                    Config.PASSWORD
            );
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

        Allure.step("Enter checkout information", () -> {
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            checkoutPage.enterFirstName(Config.FIRST_NAME);
            checkoutPage.enterLastName(Config.LAST_NAME);
            checkoutPage.enterPostalCode(Config.POSTAL_CODE);
            checkoutPage.clickContinue();
        });

        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(driver);

        Allure.step("Finish checkout", () -> {
            overviewPage.clickFinish();
        });

        Allure.step("Verify checkout completion", () -> {
            String actualTitle = driver.findElement(
                    org.openqa.selenium.By.className("title")
            ).getText();

            assertEquals("Checkout: Complete!", actualTitle);
        });
    }
}



