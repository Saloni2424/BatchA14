package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginModule {
	public void main1() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("\"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		LOGIN log = new LOGIN(driver);
		log.username.sendKeys("admin");
		log.password.sendKeys("admin123");
		log.login_button.click();
		
		
	}
	
	

}
