package tests;

import base.BaseTest;
import config.Config;
import org.openqa.selenium.By;
import pages.LoginPage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Authentication")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that a user can login successfully using valid credentials.")
    public void validLoginTest() {

        driver.get(Config.BASE_URL);

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(Config.STANDARD_USERNAME, Config.PASSWORD);

        String actualTitle = driver.findElement(
                By.className("title")
        ).getText();

        assertEquals("Products", actualTitle);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that a locked user cannot login and receives an error message.")
    public void lockedUserLoginTest() {

        driver.get(Config.BASE_URL);

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(Config.LOCKED_USERNAME, Config.PASSWORD);

        String actualError = driver.findElement(
                By.cssSelector("[data-test='error']")
        ).getText();

        assertEquals(
                "Epic sadface: Sorry, this user has been locked out.",
                actualError
        );
    }

    @ParameterizedTest(name = "Login with user: {0}")
    @MethodSource("loginUsers")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify login functionality with different valid user accounts.")
    public void loginWithMultipleUsersTest(String username, String password) {

        driver.get(Config.BASE_URL);

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        String actualTitle = driver.findElement(
                By.className("title")
        ).getText();

        assertEquals("Products", actualTitle);
    }

    static Stream<Arguments> loginUsers() {

        return Stream.of(
                Arguments.of(Config.STANDARD_USERNAME, Config.PASSWORD),
                Arguments.of(Config.PROBLEM_USERNAME, Config.PASSWORD),
                Arguments.of(Config.PERFORMANCE_USERNAME, Config.PASSWORD)
        );
    }
}



