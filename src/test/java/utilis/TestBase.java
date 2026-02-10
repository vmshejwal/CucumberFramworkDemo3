package utilis;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class TestBase {
    public WebDriver driver;
    TestConceptSetup testConceptSetup;
    public WebDriver WebDriverManager() throws IOException {
        FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+ File.separator+"src"+ File.separator+"test"+ File.separator+"resources"+File.separator+"global.properties");
        Properties proper= new Properties();
        proper.load(fis);
        String url= proper.getProperty("QAUrl");
        if(driver==null) {
            if(proper.getProperty("browser").equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (proper.getProperty("browser").equalsIgnoreCase("firefox")) {
                driver=new FirefoxDriver();
            }
            driver.get(url);
            driver.manage().window().maximize();
        }
          return driver;
    }
}
