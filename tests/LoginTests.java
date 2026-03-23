package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    // Positive Test
    @Test(priority = 1)
    public void validLoginTest() {

        driver.get("https://practicesoftwaretesting.com/auth/login");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("customer@practicesoftwaretesting.com");
        login.enterPassword("welcome01");
        login.clickLogin();

        boolean success = login.isLoginSuccessful();

        Assert.assertTrue(success, "Login was not successful");
    }

    // Negative Test - Wrong Password
    @Test(priority = 2)
    public void invalidPasswordTest() {

        driver.get("https://practicesoftwaretesting.com/auth/login");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("customer@practicesoftwaretesting.com");
        login.enterPassword("wrong123");
        login.clickLogin();

        boolean stillOnLoginPage = driver.getCurrentUrl().contains("login");

        Assert.assertTrue(stillOnLoginPage);
    }

    // Negative Test - Wrong Email
    @Test(priority = 3)
    public void invalidEmailTest() {

        driver.get("https://practicesoftwaretesting.com/auth/login");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("wrong@email.com");
        login.enterPassword("welcome01");
        login.clickLogin();

        boolean stillOnLoginPage = driver.getCurrentUrl().contains("login");

        Assert.assertTrue(stillOnLoginPage);
    }

    // Negative Test - Blank Login
    @Test(priority = 4)
    public void blankLoginTest() {

        driver.get("https://practicesoftwaretesting.com/auth/login");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("");
        login.enterPassword("");
        login.clickLogin();

        boolean stillOnLoginPage = driver.getCurrentUrl().contains("login");

        Assert.assertTrue(stillOnLoginPage);

        System.out.println("Blank login test passed");
    }
}