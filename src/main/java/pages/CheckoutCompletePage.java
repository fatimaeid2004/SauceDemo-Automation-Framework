
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;

public class CheckoutCompletePage extends BasePage {

    // Locators
    By completeTitle = By.className("complete-header");
    By completeMessage = By.className("complete-text");
    By backHomeButton = By.id("back-to-products");

    // Constructor
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public String getCompleteTitle() {

        String[] actualTitle = new String[1];

        Allure.step("Get checkout completion title", () -> {
            actualTitle[0] = waitForVisibility(completeTitle).getText();
        });

        return actualTitle[0];
    }

    public String getCompleteMessage() {

        String[] actualMessage = new String[1];

        Allure.step("Get checkout completion message", () -> {
            actualMessage[0] = waitForVisibility(completeMessage).getText();
        });

        return actualMessage[0];
    }

    public void clickBackHome() {
        Allure.step("Click Back Home button", () -> {
            waitForClickable(backHomeButton).click();
        });
    }
}



