package testCases;


import org.junit.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class AccountRegistrationTest extends BaseClass {

   @Test
    public void verifyAccountRegistration() {
        logger.info("**** Starting this test case ******");
       // System.out.println(System.getProperty("java.class.path"));
        try {
            HomePage homePage = new HomePage(driver);
            RegistrationPage registrationPage = new RegistrationPage(driver);
            //System.out.println(System.getProperty("java.class.path"));
            homePage.clickMyAccount();
            homePage.clickRegister();
            registrationPage.setFirstName(generateRandomString().toUpperCase());
            registrationPage.setLastName(generateRandomString().toUpperCase());
            registrationPage.setEmail(generateRandomString() + "@gmail.com");
            registrationPage.setTelephone(generateRandomNumber());
            String password = generateAlphaNumericString();
            registrationPage.setPassword(password);
            registrationPage.setConfirmPassword(password);
            registrationPage.selectPolicyCheckbox();
            registrationPage.clickContinue();
            logger.info("Validating expected message");
            String cinfirmMsg = registrationPage.getConfirmationMsg();
            Assert.assertEquals(cinfirmMsg, "Your Account Has Been Created!");
        }catch (Exception e){
            logger.error("Test Failed..");
            logger.debug("Debug logs..");
            Assert.fail();
        }
    }


}
