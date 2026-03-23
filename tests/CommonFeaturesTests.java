package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CommonFeaturesTests extends BaseTest {

    // Explicit Wait object
    WebDriverWait wait;


    // CF_001 Verify Navigation Menu
    @Test(priority = 1)
    public void verifyNavigationMenu() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//nav"))).isDisplayed());
    }


    // CF_003 Verify Search Bar
    @Test(priority = 2)
    public void verifySearchBar() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search']"))).isDisplayed());
    }


    // CF_004 Verify Search Functionality
    @Test(priority = 3)
    public void verifySearchFunctionality() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search']"))).sendKeys("hammer");

        Assert.assertTrue(
                wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                        By.xpath("//img[contains(@class,'card-img-top')]"),0)).size() > 0
        );
    }

    // CF_005 Verify Login Option
    @Test(priority = 4)
    public void verifyLoginOption() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(text(),'Sign in')]"))).isDisplayed());
    }


    // CF_006 Verify Login Navigation
    @Test(priority = 5)
    public void verifyLoginNavigation() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Sign in')]"))).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h3[contains(text(),'Login')]"))).isDisplayed());
    }


    // CF_009 Verify Product Listing
    @Test(priority = 6)
    public void verifyProductListing() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                        By.xpath("//img[contains(@class,'card-img-top')]"),0)).size() > 0
        );
    }
    // CF_010 Verify Pagination
    @Test(priority = 7)
    public void verifyPagination() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@aria-label='Next']"))).click();
        Assert.assertTrue(
        	    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
        	        By.xpath("//img[contains(@class,'card-img-top')]"),0)).size() > 0
        	);
    }


    // CF_011 Verify Product Image
    @Test(priority = 8)
    public void verifyProductImage() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//img[contains(@class,'card-img-top')])[1]"))).isDisplayed());
    }


    // CF_012 Verify Product Price
    @Test(priority = 9)
    public void verifyProductPrice() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
        	    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
        	        By.xpath("//span[contains(text(),'$')]"),0)).size() > 0
        	);
    }


    // CF_013 Verify Footer
    @Test(priority = 10)
    public void verifyFooter() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//app-footer"))).isDisplayed());
    }


    // CF_014 Verify Contact Page
    @Test(priority = 11)
    public void verifyContactPage() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Contact')]"))).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h3[contains(text(),'Contact')]"))).isDisplayed());
    }
}