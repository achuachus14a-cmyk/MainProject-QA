package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By proceedToCheckout =
            By.xpath("//button[contains(text(),'Proceed to checkout')]");

    public void clickProceedToCheckout() {

        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckout)).click();
    }
}