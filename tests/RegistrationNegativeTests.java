package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class RegistrationNegativeTests extends BaseTest {

    @Test
    public void registrationWithBlankFields() {

        driver.get("https://practicesoftwaretesting.com/auth/register");

        driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();

        System.out.println("Blank registration validation executed");

        Assert.assertTrue(driver.getCurrentUrl().contains("register"));
    }
}