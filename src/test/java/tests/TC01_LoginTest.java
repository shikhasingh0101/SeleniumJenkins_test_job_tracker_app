package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC01_LoginTest {


WebDriver driver;

@BeforeMethod
public void setup() {

    WebDriverManager.chromedriver().setup();

    driver = new ChromeDriver();

    driver.manage().window().maximize();

    driver.get("http://localhost:5173/login");
}

@Test
public void loginTest() {

    driver.findElement(By.name("email"))
            .sendKeys("admin@placement.edu");

    driver.findElement(By.name("password"))
            .sendKeys("admin123");

    driver.findElement(By.tagName("button"))
            .click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(driver ->
            driver.getCurrentUrl().contains("dashboard")
                    || driver.getPageSource().contains("Dashboard"));

    System.out.println("Current URL: " + driver.getCurrentUrl());

    Assert.assertTrue(
            driver.getCurrentUrl().contains("dashboard")
                    || driver.getPageSource().contains("Dashboard")
    );
}

@AfterMethod
public void close() {

    if (driver != null) {
        driver.quit();
    }
}


}
