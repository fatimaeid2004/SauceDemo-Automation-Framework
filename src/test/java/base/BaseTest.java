
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected WebDriver driver;

    @RegisterExtension
    protected TestExecutionExceptionHandler screenshotHandler =
            new TestExecutionExceptionHandler() {

                @Override
                public void handleTestExecutionException(
                        ExtensionContext context,
                        Throwable throwable
                ) throws Throwable {

                    if (driver != null) {

                        try {
                            byte[] screenshot = ((TakesScreenshot) driver)
                                    .getScreenshotAs(OutputType.BYTES);

                            Allure.attachment(
                                    "Screenshot on Failure.png",
                                    new ByteArrayInputStream(screenshot)
                            );

                        } catch (Exception e) {
                            System.out.println(
                                    "Failed to capture screenshot: " + e.getMessage()
                            );
                        }
                    }

                    throw throwable;
                }
            };

    @BeforeEach
    public void setUp() {

        ChromeOptions options = new ChromeOptions();

        // Chrome Preferences
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        // Initialize Browser
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}





