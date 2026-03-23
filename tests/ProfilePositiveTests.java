package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class ProfilePositiveTests extends BaseTest {

    @Test
    public void viewProfileAfterLogin() {

        driver.get("https://practicesoftwaretesting.com/auth/login");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("customer@practicesoftwaretesting.com");
        login.enterPassword("welcome01");
        login.clickLogin();

        boolean loginSuccess = login.isLoginSuccessful();

        System.out.println("User logged in successfully");

        Assert.assertTrue(loginSuccess);
    }
}