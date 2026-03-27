package POM;
import static org.testng.Assert.assertTrue;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;
import com.pom.admin.Admin;
import com.pom.dashboard.DashBoard;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.*;

import com.pom.admin.Admin;
import com.pom.dashboard.DashBoard;

public class TestFlow {

    WebDriver driver;
    logi login;
    DashBoard db;
    Admin ad;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        login = new logi(driver);
        db = new DashBoard(driver);
        ad = new Admin(driver);
    }

    @Test
    public void loginTest() {
        login.loginToApp("Admin", "admin123");

        // ✅ Wait after login (VERY IMPORTANT)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    @Test(dependsOnMethods = "loginTest")
    public void assignTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(db.assign())).click();
        wait.until(ExpectedConditions.visibilityOf(db.form()));

        Assert.assertTrue(db.form().isDisplayed(), "Form not displayed");
    }

    @Test(dependsOnMethods = "assignTest")
    public void leaveTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(db.leaveList())).click();

        String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/leave/viewLeaveList";
        String actualUrl = driver.getCurrentUrl();

        Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch");

        Assert.assertTrue(ad.getAdminMenu().isDisplayed(), "Admin menu not visible");
        ad.clickAdminMenu();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}