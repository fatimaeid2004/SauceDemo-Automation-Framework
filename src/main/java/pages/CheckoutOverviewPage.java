
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Allure;

public class CheckoutOverviewPage extends BasePage {

    // Locators
    By productName = By.className("inventory_item_name");
    By finishButton = By.id("finish");
    By cancelButton = By.id("cancel");
    By summaryTotal = By.className("summary_total_label");

    // Constructor
    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public String getProductName() {
        String[] actualProduct = new String[1];

        Allure.step("Get product name from checkout overview", () -> {
            actualProduct[0] = waitForVisibility(productName).getText();
        });

        return actualProduct[0];
    }

    public String getSummaryTotal() {
        String[] actualTotal = new String[1];

        Allure.step("Get checkout summary total", () -> {
            actualTotal[0] = waitForVisibility(summaryTotal).getText();
        });

        return actualTotal[0];
    }

    public void clickFinish() {
        Allure.step("Click Finish button", () -> {
            waitForClickable(finishButton).click();
        });
    }

    public void clickCancel() {
        Allure.step("Click Cancel button", () -> {
            waitForClickable(cancelButton).click();
        });
    }
}



