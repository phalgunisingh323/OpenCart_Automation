package testBase;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {

//    static {
//        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
//            LoggerContext context = (LoggerContext) LogManager.getContext(false);
//            context.stop(); // flushes and closes appenders
//        }));
//    }

    public static WebDriver driver;
    public static Logger logger;
    public static Properties p;

    @BeforeClass
    @Parameters({"os","browser"})
    public void setup(String os, String browser) throws IOException {

        FileReader File= new FileReader("./src//test//resources//config.properties");
        p= new Properties();
        p.load(File);


        logger= LogManager.getLogger(this.getClass());

        switch(browser.toLowerCase())
        {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver= new ChromeDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver= new EdgeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver=new FirefoxDriver();
                break;
            default:
                System.out.println("Invalid browser name...");
                return;
        }

        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.get(p.getProperty("URL"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }
    @AfterClass
    public void tearDown(){
        driver.quit();
    }

    public String generateRandomString(){
        String randomString= RandomStringUtils.randomAlphabetic(7);
        return randomString;
    }

    public String generateRandomNumber(){
        String randomNumber= RandomStringUtils.randomNumeric(10);
        return randomNumber;
    }

    public String generateAlphaNumericString(){
        String randomString= RandomStringUtils.randomAlphabetic(3);
        String randomNumber= RandomStringUtils.randomNumeric(3);
        return (randomString+"@"+randomNumber);
    }
}
