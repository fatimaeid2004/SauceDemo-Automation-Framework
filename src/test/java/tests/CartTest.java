
package tests;

import base.BaseTest;
import config.Config;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("E-Commerce Application")
@Feature("Shopping Cart")
public class CartTest extends BaseTest {

    @Test
    @Story("View Products In Cart")
    @DisplayName("Verify Product Details In Cart")
    @Description("Verify that a logged-in user can add a product to the shopping cart, view its name, and continue shopping.")
    @Severity(SeverityLevel.CRITICAL)
    public void cartPageTest() {

        // Open website
        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        // Login
        LoginPage loginPage = new LoginPage(driver);

        Allure.step("Login with valid credentials", () -> {
            loginPage.login(
                    Config.STANDARD_USERNAME,
                    Config.PASSWORD
            );
        });

        // Add product
        ProductsPage productsPage = new ProductsPage(driver);

        Allure.step("Add product to shopping cart", () -> {
            productsPage.addProductToCart();
        });

        // Open cart
        Allure.step("Open shopping cart", () -> {
            productsPage.openShoppingCart();
        });

        // Cart Page
        CartPage cartPage = new CartPage(driver);

        // Verify product name
        String actualProduct = cartPage.getProductName();

        Allure.step("Verify product name in cart", () -> {
            assertEquals("Sauce Labs Backpack", actualProduct);
        });

        // Continue shopping
        cartPage.continueShopping();

        // Verify navigation
        String actualTitle = driver.findElement(
                org.openqa.selenium.By.className("title")
        ).getText();

        Allure.step("Verify navigation to Products page", () -> {
            assertEquals("Products", actualTitle);
        });
    }

    @Test
    @Story("Proceed To Checkout")
    @DisplayName("Verify Checkout Navigation")
    @Description("Verify that a logged-in user can add a product to the shopping cart and navigate to the Checkout: Your Information page.")
    @Severity(SeverityLevel.CRITICAL)
    public void checkoutButtonTest() {

        // Open website
        Allure.step("Open SauceDemo website", () -> {
            driver.get(Config.BASE_URL);
        });

        // Login
        LoginPage loginPage = new LoginPage(driver);

        Allure.step("Login with valid credentials", () -> {
            loginPage.login(
                    Config.STANDARD_USERNAME,
                    Config.PASSWORD
            );
        });

        // Add product
        ProductsPage productsPage = new ProductsPage(driver);

        Allure.step("Add product to shopping cart", () -> {
            productsPage.addProductToCart();
        });

        // Open cart
        Allure.step("Open shopping cart", () -> {
            productsPage.openShoppingCart();
        });

        // Checkout
        CartPage cartPage = new CartPage(driver);

        cartPage.clickCheckout();

        // Verify navigation
        String actualTitle = driver.findElement(
                org.openqa.selenium.By.className("title")
        ).getText();

        Allure.step("Verify navigation to Checkout page", () -> {
            assertEquals("Checkout: Your Information", actualTitle);
        });
    }
}



