package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static testBase.BaseClass.p;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h2[normalize-space()='Returning Customer']")
    WebElement lblReturningCustomer;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtpassword;

    @FindBy(xpath = "//input[@value='Login']")
    WebElement btnLogin;

    public void enterCredentials(String userEmail, String userPass){
        if(lblReturningCustomer.isDisplayed()){
            txtEmail.sendKeys(userEmail);
            txtpassword.sendKeys(userPass);
            btnLogin.click();
        }else{
            System.out.println("Login page is not displayed");
        }

    }
}
