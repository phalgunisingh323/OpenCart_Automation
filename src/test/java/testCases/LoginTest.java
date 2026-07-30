package testCases;


import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

import static testBase.BaseClass.driver;
import static testBase.BaseClass.logger;

@Test
public class LoginTest extends BaseClass {




    public void  verify_Login(){
        try {
            logger.info("***************Login Test**************");
            HomePage homepage= new HomePage(driver);
            homepage.clickMyAccount();
            homepage.clickLogin();

            LoginPage loginpage= new LoginPage(driver);
            loginpage.enterCredentials(p.getProperty("LoginEmail"), p.getProperty("UserPassword"));

            MyAccountPage myAccount= new MyAccountPage(driver);
            boolean targetPage = myAccount.verifyLogin();
            Assert.assertEquals(targetPage,true, "Test Failed");
        } catch(Exception e){
           System.out.println("Test is failed");
           Assert.fail();
        }
    }
}
