package webElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingAlert {
    WebDriver driver = new ChromeDriver();
    public void setUp(){

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practice-automation.com/popups/");

    }
    /*public void alertPopup(){
        setUp();
        WebElement popUpButton = driver.findElement(By.xpath("//button[@id='alert']"));
        popUpButton.click();
        driver.switchTo().alert().accept();
    }*/
/*public void confirmPopup(){
        setUp();
    WebElement confirmPopup = driver.findElement(By.id("confirm"));
    confirmPopup.click();
    //driver.switchTo().alert().dismiss();
    driver.switchTo().alert().accept();
}*/
    public void promptPopUp(){
        setUp();
        WebElement promptPopUp = driver.findElement(By.id("Prompt"));
        promptPopUp.click();

        driver.switchTo().alert().sendKeys("Astha");
        driver.switchTo().alert().accept();

    }
    public static void main(String[] args) {
        HandlingAlert hd = new HandlingAlert();
        hd.promptPopUp();
    }
}
