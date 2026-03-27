package assertion;

import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hardasseertion {
	@Test
	public void main() throws InterruptedException
	{
		String exceptedUrl="https://demowebshop.tricentis.com/";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(14));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String actualurl=driver.getCurrentUrl();
		//assertEquals(exceptedUrl,actualurl);
		assertNotEquals(exceptedUrl,actualurl);
		System.out.println("i am dws");
		WebElement excellent=driver.findElement(By.id("pollansers-1"));
		excellent.click();
		//assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
		assertflase(excellent.isSelected(),"Excellent radio button is  selected");
		System.out.println("Excellent radio button is not selected");
	}

	private void assertflase(boolean selected, String string) {
		// TODO Auto-generated method stub
		
	}

}
