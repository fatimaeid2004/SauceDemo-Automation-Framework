
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;

public class LoginPage extends BasePage {

    // Locators
    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public void enterUsername(String username) {
        Allure.step("Enter username: " + username, () -> {
            waitForVisibility(usernameField).sendKeys(username);
        });
    }

    public void enterPassword(String password) {
        Allure.step("Enter password", () -> {
            waitForVisibility(passwordField).sendKeys(password);
        });
    }

    public void clickLogin() {
        Allure.step("Click Login button", () -> {
            waitForClickable(loginButton).click();
        });
    }

    public void login(String username, String password) {
        Allure.step("Login with username: " + username, () -> {
            enterUsername(username);
            enterPassword(password);
            clickLogin();
        });
    }
}




