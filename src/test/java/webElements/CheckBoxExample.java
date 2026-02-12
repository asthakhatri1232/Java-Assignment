import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class CheckBoxExample {
    public static void main(String[] args) {

        // Selenium 4.6+ → no need to set chromedriver path
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        // Single checkbox
        WebElement monday = driver.findElement(By.id("monday"));
        if (!monday.isSelected()) {
            monday.click();
        }

        // Multiple checkboxes
        String[] days = {"sunday", "tuesday", "wednesday"};
        for (String day : days) {
            WebElement checkbox = driver.findElement(By.id(day));
            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }

        driver.quit();
    }
}
