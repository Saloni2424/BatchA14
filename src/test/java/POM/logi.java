package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logi {

    @FindBy(name = "username")
    public WebElement username;

    @FindBy(css = "input[type='password']")
    public WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement login_button;

    public logi(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }


}