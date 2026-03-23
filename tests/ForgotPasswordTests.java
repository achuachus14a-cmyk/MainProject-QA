package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class ForgotPasswordTests extends BaseTest {

    @Test
    public void forgotPasswordInvalidEmailTest() {

        driver.get("https://practicesoftwaretesting.com/auth/forgot-password");

        driver.findElement(By.xpath("//input[@placeholder='Your email *']"))
                .sendKeys("invalid@test.com");

        driver.findElement(By.xpath("//button[contains(text(),'Set New Password')]"))
                .click();

        System.out.println("Clicked Set New Password");

        Assert.assertTrue(driver.getCurrentUrl().contains("forgot-password"));
    }
}