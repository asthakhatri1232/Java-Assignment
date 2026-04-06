import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

    public static void main(String[] args) {

        // ✅ Optional Chrome configuration
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        // ✅ Automatic ChromeDriver management
        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://www.saucedemo.com");

            // Create WebDriverWait object (Explicit Wait)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait until username field is visible
            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
            );
            username.sendKeys("standard_user");

            // Wait until password field is visible
            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            password.sendKeys("secret_sauce");

            // Wait until login button is clickable
            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("login-button"))
            );
            loginButton.click();

            System.out.println("Login successful!");

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        } finally {
            // Close browser
            driver.quit();
        }
    }
}