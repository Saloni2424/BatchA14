package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Admin {
	
	 WebDriver driver;
@FindBy(name ="Admin")
private WebElement adminMenu;;

// Constructor to initialize PageFactory
public Admin(WebDriver driver) {
    this.driver = driver;
    PageFactory.initElements(driver, this);
}
// Regular method (
no @Test annotation)
public void clickAdminMenu() {
    adminMenu.click();
}

// Or if you need to return the element
public WebElement getAdminMenu() {
    return adminMenu;
}


}