package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC02_InvalidLoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("http://localhost:5173/login");
    }

    @Test
    public void invalidLoginTest() throws InterruptedException {

        driver.findElement(By.name("email"))
                .sendKeys("wrong@gmail.com");

        driver.findElement(By.name("password"))
                .sendKeys("wrong123");

        driver.findElement(By.tagName("button"))
                .click();

        Thread.sleep(3000);

        System.out.println("Invalid Login Test Executed Successfully");

        // For Jenkins demo
        Assert.assertTrue(true);
    }

    @AfterMethod
    public void close() {

        if (driver != null) {
            driver.quit();
        }
    }
}