package utilis;

import org.openqa.selenium.WebDriver;
import pageObject.PageObjectManager;

import java.io.IOException;

public class TestConceptSetup {
    public WebDriver driver;
    public TestBase testBase;
    public PageObjectManager pageObjectManager;
    public TestConceptSetup() throws IOException {
        testBase=new TestBase();
        pageObjectManager=new PageObjectManager(testBase.WebDriverManager());
    }

}



