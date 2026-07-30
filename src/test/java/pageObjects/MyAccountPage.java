package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

    public MyAccountPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h2[normalize-space()='My Account']")
    WebElement lblMyAccount;

    public boolean verifyLogin(){
        try {
            boolean value = lblMyAccount.isDisplayed();
            return value;
        } catch (Exception e){
            return false;
        }
    }

}
