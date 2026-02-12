import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com");

        // Fluent Wait
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))      // Max wait time
                .pollingEvery(Duration.ofSeconds(2))      // Check every 2 seconds
                .ignoring(NoSuchElementException.class);  // Ignore exception

        // Wait for username field
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
        );
        username.sendKeys("standard_user");

        // Wait for password field
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("password"))
        );
        password.sendKeys("secret_sauce");

        // Wait for login button
        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("login-button"))
        );
        loginBtn.click();

        // driver.quit();
    }
}
