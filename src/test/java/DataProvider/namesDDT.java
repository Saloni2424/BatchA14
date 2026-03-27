package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class namesDDT {

	@DataProvider(name="dwslogin")
	public Object[][]sender() throws InterruptedException, EncryptedDocumentException, IOException
	{
		Object[][]obj=new Object[3][2];
		FileInputStream fis=new FileInputStream("C:\\Selenium\\reversstringBook.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		int  row  =sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row +"++");
		
		obj[0][0]=sh.getRow(0).getCell(0).toString();
		obj[0][1]=sh.getRow(0).getCell(1).toString();
		obj[1][0]=sh.getRow(1).getCell(0).toString();
		obj[1][1]=sh.getRow(1).getCell(1).toString();
		obj[2][0]=sh.getRow(2).getCell(0).toString();
		obj[2][1]=sh.getRow(2).getCell(1).toString();
		return obj;
	}
	@Test(dataProvider = "dwslogin")public void reciever(String username,String password) throws InterruptedException
	{
	    WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(By.className("ico-login"))).click();
	    

	    driver.get("https://demowebshop.tricentis.com/");
	    String reversedUser = new StringBuilder(username).reverse().toString();


	    driver.findElement(By.className("ico-login")).click();
	    driver.findElement(By.id("Email")).sendKeys(username);
	    driver.findElement(By.name("Password")).sendKeys(password);
	    driver.findElement(By.cssSelector(".button-1.login-button")).click();

	    Thread.sleep(1000);
	    driver.close();
		
	    
	    
		
		
		
	}

}
