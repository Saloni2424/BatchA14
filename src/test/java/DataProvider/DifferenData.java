package DataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DifferenData {
	@DataProvider(name="dwslogin")
	public Object[][]sender()
	{
		Object[][] obj=new Object[3][2];
		obj[0][0]="admin01gmail.com";
		obj[0][1]="amin01";
		obj[1][0]="admin02gmail.com";
		obj[1][1]="admin02";
		obj[2][0]="admin03gmail.com";
		obj[2][1]="admin03";
		return obj;
	}
@Test(dataProvider="dwslogin")
public void receiver(String username,String password) throws InterruptedException
{
	
      WebDriver driver=new ChromeDriver();
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	Thread.sleep(1000);
	  
	 driver.get("https://demowebshop.tricentis.com/");

	 driver.findElement(By.className("ico-login")).click();
	 driver.findElement(By.id("Email")).sendKeys("salonilondhe24@gmail.com");
	 driver.findElement(By.name("Password")).sendKeys("Saloni@123");
	 driver.findElement(By.cssSelector(".button-1.login-button")).click();
	 Thread.sleep(1000);
	 driver.close();
}}
