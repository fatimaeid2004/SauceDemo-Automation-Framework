
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;

public class ProductsPage extends BasePage {

    // Locators
    By addToCartButton =
            By.id("add-to-cart-sauce-labs-backpack");

    By shoppingCart =
            By.className("shopping_cart_link");

    // Constructor
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public void addProductToCart() {
        Allure.step("Add Sauce Labs Backpack to cart", () -> {
            waitForClickable(addToCartButton).click();
        });
    }

    public void openShoppingCart() {
        Allure.step("Open shopping cart", () -> {
            waitForClickable(shoppingCart).click();
        });
    }
}


