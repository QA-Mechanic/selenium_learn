import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLoginTest {
    public static void main(String[] args) {
        // 1. Set path to your ChromeDriver (adjust the path for your system)
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        // 2. Create WebDriver instance
        WebDriver driver = new ChromeDriver();

        try {
            // 3. Open Facebook
            driver.get("https://www.facebook.com/");

            // 4. Maximize window
            driver.manage().window().maximize();

            // 5. Locate elements and interact
            WebElement emailField = driver.findElement(By.id("email"));
            WebElement passwordField = driver.findElement(By.id("pass"));
            WebElement loginButton = driver.findElement(By.name("login"));

            // 6. Enter data (use dummy values in practice)
            emailField.sendKeys("testuser@example.com");
            passwordField.sendKeys("dummyPassword123");

            // 7. Click on Log In
            loginButton.click();

            // 8. Optionally wait a bit to see the result
            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 9. Close browser
            //driver.quit();
        }
    }
}
