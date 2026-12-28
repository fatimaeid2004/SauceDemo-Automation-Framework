
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;

public class CheckoutPage extends BasePage {

    // Locators
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");
    By cancelButton = By.id("cancel");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public void enterFirstName(String name) {
        Allure.step("Enter first name", () -> {
            waitForVisibility(firstName).sendKeys(name);
        });
    }

    public void enterLastName(String name) {
        Allure.step("Enter last name", () -> {
            waitForVisibility(lastName).sendKeys(name);
        });
    }

    public void enterPostalCode(String code) {
        Allure.step("Enter postal code", () -> {
            waitForVisibility(postalCode).sendKeys(code);
        });
    }

    public void clickContinue() {
        Allure.step("Click Continue button", () -> {
            waitForClickable(continueButton).click();
        });
    }

    public void clickCancel() {
        Allure.step("Click Cancel button", () -> {
            waitForClickable(cancelButton).click();
        });
    }
}


