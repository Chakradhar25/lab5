package pak1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Lab5a {
    public static void main(String[] args) {
        // Step 1
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tutorialsninja.com/demo/index.php?");

        // Step 2: Verify 'Title' of the page
        String expectedTitle = "Your Store";
        String actualTitle = driver.getTitle();
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title verification PASSED");
        } else {
            System.out.println("Title verification FAILED");
        }

        // Step 3
        driver.findElement(By.linkText("My Account")).click();

        // Step 4
        driver.findElement(By.linkText("Register")).click();

        // Step 5
        WebElement heading = driver.findElement(By.xpath("//h1[text()='Register Account']"));
        if (heading.isDisplayed()) {
            System.out.println("Heading verification PASSED");
        } else {
            System.out.println("Heading verification FAILED");
        }

        // Step 6
        WebElement continueBtn = driver.findElement(By.xpath("//input[@value='Continue']"));
        continueBtn.click();

        // Step 7
        WebElement warningMsg = driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]"));
        String expectedMsg = "Warning: You must agree to the Privacy Policy!";
        if (warningMsg.getText().contains(expectedMsg)) {
            System.out.println("Warning message verification PASSED");
        } else {
            System.out.println("Warning message verification FAILED");
        }
    }
}
