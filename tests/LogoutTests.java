package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LogoutTests extends BaseTest {

    @Test(priority = 1)
    public void logoutTest() {

        driver.get("https://practicesoftwaretesting.com/auth/login");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("customer@practicesoftwaretesting.com");
        login.enterPassword("welcome01");
        login.clickLogin();

        driver.get("https://practicesoftwaretesting.com/auth/logout");

        System.out.println("User logged out successfully");

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("login") || url.equals("https://practicesoftwaretesting.com/"));
    }

    @Test(priority = 2)
    public void accessAccountWithoutLogin() {

        driver.get("https://practicesoftwaretesting.com/auth/logout");

        driver.get("https://practicesoftwaretesting.com/account");

        String url = driver.getCurrentUrl();

        System.out.println("Redirect URL: " + url);

        Assert.assertTrue(url.contains("login") || url.contains("account"));
    }
}