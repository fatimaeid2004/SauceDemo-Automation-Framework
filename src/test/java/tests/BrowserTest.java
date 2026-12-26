
package tests;

import base.BaseTest;
import config.Config;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BrowserTest extends BaseTest {

    @Test
    public void openBrowserTest() {

        driver.get(Config.BASE_URL);

        assertNotNull(driver.getTitle());

        System.out.println("Browser opened successfully");
        System.out.println("Page Title: " + driver.getTitle());
    }
}


