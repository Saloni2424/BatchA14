package BaeClass;



import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestCase1 extends DWSLOgin {

	
	@Test
	
	public void tc01() throws InterruptedException
	{
		preCondition();
		login();
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		logout();
		PostCondition();
	}
}