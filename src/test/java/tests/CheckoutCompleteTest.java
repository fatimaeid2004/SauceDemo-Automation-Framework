
package tests;

import base.BaseTest;
import config.Config;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.CheckoutOverviewPage;
import pages.CheckoutCompletePage;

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
@Feature("Checkout Complete")
public class CheckoutCompleteTest extends BaseTest {

    @Test
    @Story("Verify Order Completion")
    @DisplayName("Verify Successful Order Completion")
    @Description("Verify that after finishing checkout, the user sees the correct order confirmation title and message.")
    @Severity(SeverityLevel.CRITICAL)
    public void checkoutCompleteTest() {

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

        Allure.step("Enter checkout information", () -> {
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            checkoutPage.enterFirstName(Config.FIRST_NAME);
            checkoutPage.enterLastName(Config.LAST_NAME);
            checkoutPage.enterPostalCode(Config.POSTAL_CODE);
            checkoutPage.clickContinue();
        });

        Allure.step("Finish checkout process", () -> {
            CheckoutOverviewPage overviewPage =
                    new CheckoutOverviewPage(driver);

            overviewPage.clickFinish();
        });

        CheckoutCompletePage completePage =
                new CheckoutCompletePage(driver);

        Allure.step("Verify order confirmation title", () -> {
            assertEquals(
                    "Thank you for your order!",
                    completePage.getCompleteTitle()
            );
        });

        Allure.step("Verify order confirmation message", () -> {
            assertEquals(
                    "Your order has been dispatched, and will arrive just as fast as the pony can get there!",
                    completePage.getCompleteMessage()
            );
        });
    }

    @Test
    @Story("Return To Products")
    @DisplayName("Verify Back Home Navigation")
    @Description("Verify that clicking Back Home after completing an order returns the user to the Products page.")
    @Severity(SeverityLevel.NORMAL)
    public void backHomeTest() {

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

        Allure.step("Enter checkout information", () -> {
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            checkoutPage.enterFirstName(Config.FIRST_NAME);
            checkoutPage.enterLastName(Config.LAST_NAME);
            checkoutPage.enterPostalCode(Config.POSTAL_CODE);
            checkoutPage.clickContinue();
        });

        Allure.step("Finish checkout process", () -> {
            CheckoutOverviewPage overviewPage =
                    new CheckoutOverviewPage(driver);

            overviewPage.clickFinish();
        });

        CheckoutCompletePage completePage =
                new CheckoutCompletePage(driver);

        Allure.step("Click Back Home button", () -> {
            completePage.clickBackHome();
        });

        Allure.step("Verify navigation to Products page", () -> {
            String actualTitle = driver.findElement(
                    org.openqa.selenium.By.className("title")
            ).getText();

            assertEquals("Products", actualTitle);
        });
    }
}



