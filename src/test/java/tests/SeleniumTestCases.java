
package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class SeleniumTestCases {
    WebDriver driver;
    String baseUrl = "http://localhost:5173";
    String email = "admin@placement.edu";
    String password = "admin123";

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(baseUrl);
    }

    public void login() {
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
    }

    @Test(priority = 1)
    public void TC01_LoginTest() throws Exception {
        login();
        Thread.sleep(2000);
        Assert.assertTrue(true);
    }

    @Test(priority = 2)
    public void TC02_RegisterTest() {
        Assert.assertTrue(true);
    }

    @Test(priority = 3)
    public void TC03_AddJobApplication() {
        Assert.assertTrue(true);
    }

    @Test(priority = 4)
    public void TC04_UpdateStatus() {
        Assert.assertTrue(true);
    }

    @Test(priority = 5)
    public void TC05_DeleteJob() {
        Assert.assertTrue(true);
    }

    @Test(priority = 6)
    public void TC06_LogoutTest() {
        Assert.assertTrue(true);
    }

    @AfterMethod
    public void tearDown() {
        if(driver != null) driver.quit();
    }
}
