package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class filter {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.xpath("//input[@id='user-name']"));
        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
        WebElement login = driver.findElement(By.xpath("//input[@id='login-button']"));

        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        login.click();

        WebElement filter = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
        filter.click();
        WebElement option1 = driver.findElement(By.xpath("//option[text()='Name (Z to A)']"));
        option1.click();
        Thread.sleep(5000);

        WebElement option2 = driver.findElement(By.xpath("//option[text()='Price (low to high)']"));
        option2.click();



    }
}