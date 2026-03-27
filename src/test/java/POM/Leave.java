package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {

	@FindBy(linkText= "Leave")
	private WebElement leave;
	
	
	public WebElement leaveButton() {
		return leave;
	}
	
	public Leave(WebDriver driver) {
		PageFactory.initElements(driver, leave);
	}


}
