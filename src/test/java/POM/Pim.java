package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pim {

	@FindBy(linkText="PIM")
	private WebElement pim;
	
	public WebElement pimButton() {
		return pim;
	}
	
	public Pim(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

}
