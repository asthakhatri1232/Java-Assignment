package seleniumwaits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasicWait {
    public static void main(String[] args) {

        // ✅ Optional Chrome configuration
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // Open browser maximized

        // ✅ Automatic ChromeDriver management (no manual download required)
        WebDriver driver = new ChromeDriver(options);

        try {
            // ✅ Implicit wait: waits up to 10 seconds for elements to appear
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Open Sauce Demo login page
            driver.get("https://www.saucedemo.com/");

            // Enter Username
            WebElement userNameField = driver.findElement(By.id("user-name"));
            userNameField.sendKeys("standard_user");

            // Enter Password
            WebElement passwordField = driver.findElement(By.id("password"));
            passwordField.sendKeys("secret_sauce");

            // Click Login
            WebElement loginButton = driver.findElement(By.id("login-button"));
            loginButton.click();

            // ✅ Explicit wait: wait until the URL contains "inventory.html"
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlContains("inventory.html"));

            System.out.println("Login successful!");

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}