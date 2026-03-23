package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class ProfileNegativeTests extends BaseTest {

    @Test
    public void accessProfileWithoutLogin() {

        driver.get("https://practicesoftwaretesting.com/account");

        System.out.println("User tried accessing profile without login");

        // Check if login form is visible
        boolean loginFormVisible = driver.findElement(By.id("email")).isDisplayed();

        Assert.assertTrue(loginFormVisible, "Login form should appear when accessing account without login");

        System.out.println("Access to profile blocked successfully. Login page displayed.");
    }
}