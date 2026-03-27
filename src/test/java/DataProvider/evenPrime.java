package DataProvider;




import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class evenPrime{

	@DataProvider(name="stringdata")
	public Object[][] sender() throws EncryptedDocumentException, IOException
	{
	    FileInputStream fis = new FileInputStream("C:\\Selenium\\reversstringBook.xlsx");

	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet1");

	    int rows = sh.getPhysicalNumberOfRows();

	    Object[][] data = new Object[rows][1];

	    for(int i=0;i<rows;i++)
	    {
	    	data[i][0] = sh.getRow(i).getCell(0).toString();
	    }

	    return data;
	}
	@Test(dataProvider="stringdata")
	public void reverseString(String str)
	{
		
	    String rev="";

	    for(int i=str.length()-1;i>=0;i--)
	    {
	        rev = rev + str.charAt(i);
	    }

	    System.out.println("Original String : " + str);
	    System.out.println("Reversed String : " + rev);
	    System.out.println("---------------------------");
	}

	}