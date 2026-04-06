package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAutomation {
    public static void main(String[] args) {
        //ID
        //      WebDriver driver = new ChromeDriver();
        //    driver.manage().window().maximize();
        //  driver.get("https://www.saucedemo.com/");
        //WebElement username= driver.findElement(By.id("user-name"));
        //username.sendKeys("standard_user");
        //WebElement password= driver.findElement(By.id("password"));
        //password.sendKeys("secret_sauce");
        //WebElement login = driver.findElement(By.id("login-button"));
        //login.click();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        //name
        //  WebElement userNameField= driver.findElement(By.name("user-name"));
        //    userNameField.sendKeys("standard_user");
        //  WebElement passwordField= driver.findElement(By.name("password"));
        //passwordField.sendKeys("secret_sauce");
        //WebElement loginField = driver.findElement(By.name("login-button"));
        //loginField.click();
        WebElement userNameField= driver.findElement(By.className("input_error"));
        userNameField.sendKeys("standard_user");
        WebElement passwordField= driver.findElement(By.name("password"));
        passwordField.sendKeys("secret_sauce");
        WebElement loginField = driver.findElement(By.className("submit-button"));
        loginField.click();


    }
}
