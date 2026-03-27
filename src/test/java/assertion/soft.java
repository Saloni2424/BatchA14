package assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class soft {
	
	public  static WebDriver driver=null;
	public  void main() throws InterruptedException{
		
	SoftAssert soft=new SoftAssert();
	 soft.assertNull(driver, "it contains null");
	 System.out.println("it contains null");
	 String  expected_url="https://demowebshop.tricentis.com";
	 driver=new  ChromeDriver();
	 soft.assertNotNull(driver,"contains null");
	 System.out.println();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 driver.get("https://demowebshop.tricentis.com");
	 Thread.sleep(1000);
	 String actual_url=driver.getCurrentUrl();
	 soft.assertEquals(actual_url,expected_url);
	 System.out.println("iam in dws");
	 WebElement excellent =driver.findElement(By.id("pollanswers-1"));
	 excellent.click();
	 soft.assertTrue(excellent.isSelected(),"Excellent radio button is not selected ");
	 soft.assertAll();
	 driver.quit();
	 
	 
	 

	}

}
