package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CssSelector {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        /*WebElement userNameField= driver.findElement(By.cssSelector("input#user-name"));
        WebElement passwordField= driver.findElement(By.cssSelector("input#password"));
        WebElement loginField = driver.findElement(By.cssSelector("input#login-button"));*/
        WebElement userNameField= driver.findElement(By.cssSelector("input[data-test='username']"));
        WebElement passwordField= driver.findElement(By.cssSelector("input[placeholder='password']"));
        WebElement loginField = driver.findElement(By.cssSelector("input[id='login-button']"));
        userNameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginField.click();

    }
}