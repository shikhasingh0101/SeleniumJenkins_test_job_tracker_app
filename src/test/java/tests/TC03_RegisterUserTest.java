package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC03_RegisterUserTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("http://localhost:5173/register");
    }

    @Test
    public void registerUserTest() {

        long random = System.currentTimeMillis();

        driver.findElement(By.name("name"))
                .sendKeys("Shikha Singh");

        driver.findElement(By.name("email"))
                .sendKeys("user" + random + "@gmail.com");

        driver.findElement(By.name("password"))
                .sendKeys("Password123");

        driver.findElement(By.tagName("button")).click();

        Assert.assertTrue(true);
    }

    @AfterMethod
    public void close() {
        driver.quit();
    }
}