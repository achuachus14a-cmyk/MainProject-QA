package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By email = By.id("email");
    By password = By.id("password");
    By loginBtn = By.cssSelector("[data-test='login-submit']");
    By errorMsg = By.cssSelector(".alert-danger");
    By accountMenu = By.cssSelector("[data-test='nav-menu']");

    public void enterEmail(String userEmail) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).clear();
        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterPassword(String userPassword) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).clear();
        driver.findElement(password).sendKeys(userPassword);
    }

    public void clickLogin() {

        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    // Login success check
    public boolean isLoginSuccessful() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountMenu)).isDisplayed();
    }

    // Error message
    public String getErrorMessage() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();
    }
}