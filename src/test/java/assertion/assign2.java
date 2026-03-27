package assertion;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class assign2 {
	WebDriver driver;

    @Test
    public void testGiftCard() throws InterruptedException {

        // Open browser
        driver = new ChromeDriver();

        // Maximize
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open DWS
        driver.get("https://demowebshop.tricentis.com/");

        // Login
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("salonilondhe24@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Saloni@123");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();

        Thread.sleep(3000);

        // Click $25 Gift Card
        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

        // Fill required details (important)
        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Test User");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("testuser@gmail.com");
        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Your Name");
        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("your@gmail.com");

        // Add to cart
        driver.findElement(By.id("add-to-cart-button-2")).click();

        Thread.sleep(2000);

        // Go to Shopping Cart
        driver.findElement(By.className("ico-cart")).click();

        // Verify product added
        boolean isPresent = driver.getPageSource().contains("$25 Virtual Gift Card");
        assertTrue(isPresent, "Gift card NOT added to cart");

        // Remove gift card
        driver.findElement(By.name("removefromcart")).click();
        driver.findElement(By.name("updatecart")).click();

        Thread.sleep(2000);

        // Verify removal
        boolean isRemoved = !driver.getPageSource().contains("$25 Virtual Gift Card");
        assertTrue(isRemoved, "Gift card NOT removed");

        // Logout
        driver.findElement(By.className("ico-logout")).click();

        // Close browser
        driver.quit();
    }

}








