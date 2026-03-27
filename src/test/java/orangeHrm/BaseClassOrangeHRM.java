package orangeHrm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class BaseClassOrangeHRM {

@Test( priority=0)
public void Login() throws InterruptedException{
	WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    driver.findElement(By.xpath("//div//input[@placeholder='Username']")).sendKeys("Admin");
    driver.findElement(By.xpath("//div//input[@placeholder='Password']")).sendKeys("admin123");
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    Thread.sleep(1000);
    driver.findElement(By.xpath("//span[text()='Admin']")).click();
    Thread.sleep(5000);
    
     driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
     Thread.sleep(7000);
     
    // Select s = new Select(driver.findElement.(By.cssSelector(class="oxd-select-text-input"));
     

     
    }

}
