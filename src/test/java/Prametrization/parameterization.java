package Prametrization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameterization {
	public static WebDriver driver;
	//qaqax@Parameters("browser")
	@Test
	public void main1(String browser)throws InterruptedException{
		if(browser.equalsIgnoreCase(browser)) {
			driver=new ChromeDriver();
			
		}else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
	}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		 driver.findElement(By.id("Email")).sendKeys("salonilondhe24@gmail.com");
		 driver.findElement(By.name("Password")).sendKeys("Saloni@24");
		 driver.findElement(By.cssSelector(".button-1.login-button")).click();
}}
