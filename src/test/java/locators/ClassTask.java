package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ClassTask {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebElement userNameField = driver.findElement(By.cssSelector("input[name='username']"));

        WebElement passwordField = driver.findElement(By.cssSelector("input[type='password']"));

        WebElement loginButton = driver.findElement(By.cssSelector("button.oxd-button[type='submit']"));

        userNameField.sendKeys("Admin");
        passwordField.sendKeys("admin123");
        loginButton.click();
    }
}
