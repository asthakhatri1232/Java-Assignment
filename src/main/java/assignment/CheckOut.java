package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;

import java.time.Duration;

public class CheckOut {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));



        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
        WebElement login = driver.findElement(By.xpath("//input[@id='login-button']"));

        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        login.click();

        WebElement product1 = driver.findElement(By.xpath("//button[@data-test='add-to-cart-sauce-labs-backpack']"));
        product1.click();

        WebElement product2 = driver.findElement(By.xpath("//button[@data-test='add-to-cart-sauce-labs-bike-light']"));
        product2.click();

        WebElement cart = driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
        cart.click();

        WebElement checkout = driver.findElement(By.xpath("//button[@id='checkout']"));
        checkout.click();

        WebElement firstname =driver.findElement(By.xpath("//input[@id='first-name']"));
        firstname.sendKeys("Astha");

        WebElement lastname =driver.findElement(By.xpath("//input[@id='last-name']"));
        lastname.sendKeys("Khatri");

        WebElement postalcode = driver.findElement(By.xpath("//input[@id='postal-code']"));
        postalcode.sendKeys("44600");

        WebElement continue1 = driver.findElement(By.xpath("//input[@id='continue']"));
        continue1.click();

        WebElement element = driver.findElement(By.id("finish"));
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();



    }
}