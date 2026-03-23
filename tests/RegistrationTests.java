package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class RegistrationTests extends BaseTest {

    @Test
    public void validRegistrationTest() {

        driver.get("https://practicesoftwaretesting.com/auth/register");

        driver.findElement(By.id("first_name")).sendKeys("Ram");
        driver.findElement(By.id("last_name")).sendKeys("Test");
        driver.findElement(By.id("dob")).sendKeys("1995-05-10");
        driver.findElement(By.id("street")).sendKeys("Main Street");
        driver.findElement(By.id("postal_code")).sendKeys("560001");
        driver.findElement(By.id("city")).sendKeys("Dubai");
        driver.findElement(By.id("state")).sendKeys("Dubai");

        driver.findElement(By.id("country")).click();
        driver.findElement(By.xpath("//option[contains(text(),'United Arab Emirates')]")).click();

        driver.findElement(By.id("phone")).sendKeys("9876543210");

        driver.findElement(By.id("email"))
                .sendKeys("automation" + System.currentTimeMillis() + "@test.com");

        driver.findElement(By.id("password")).sendKeys("Maker@10023");

        driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();

        System.out.println("Registration Successful");

        // Wait for redirect to login page
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("login"));

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
}