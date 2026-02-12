import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingRadioButton{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        Thread.sleep(2000);

        // Select Male
        WebElement male = driver.findElement(By.id("male"));
        if (!male.isSelected()) {
            male.click();
        }

        Thread.sleep(2000);

        // Select Female
        WebElement female = driver.findElement(By.id("female"));
        if (!female.isSelected()) {
            female.click();
        }

        driver.quit();
    }
}
