
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;

public class CartPage extends BasePage {

    // Locators
    By productName = By.className("inventory_item_name");
    By checkoutButton = By.id("checkout");
    By continueShoppingButton = By.id("continue-shopping");

    // Constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public String getProductName() {

        String[] actualProduct = new String[1];

        Allure.step("Get product name from cart", () -> {
            actualProduct[0] = waitForVisibility(productName).getText();
        });

        return actualProduct[0];
    }

    public void clickCheckout() {
        Allure.step("Click Checkout button", () -> {
            waitForClickable(checkoutButton).click();
        });
    }

    public void continueShopping() {
        Allure.step("Click Continue Shopping button", () -> {
            waitForClickable(continueShoppingButton).click();
        });
    }
}


