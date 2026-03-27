package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class RealTimeProperties {
	public  WebDriver driver =null;
	@Test
	public  void login() throws InterruptedException,IOException {
		
		Properties prop= new Properties();
		FileInputStream fis=new FileInputStream("src/main/resources/Configuration.properties");
		prop.load(fis);
		String browser=prop.getProperty("browser");
		System.out.println(browser);
		String url=prop.getProperty("url");
		System.out.println(url);
		String username= prop.getProperty("username");
		System.out.println(username);
		String password = prop.getProperty("password");
		System.out.println(password);
	
	
		if(browser.equalsIgnoreCase("chrome")) 
		{
			 driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")) 
		{
			 driver=new EdgeDriver();	
		}
		else if(browser.equals("firefox")) 
		{
		     driver=new FirefoxDriver();	
		}
		else {
			driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.name("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(3000);
		driver.close();
		
	}
	

}