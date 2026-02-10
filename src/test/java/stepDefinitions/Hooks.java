package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utilis.TestConceptSetup;

import java.io.File;
import java.io.IOException;

public class Hooks {
    TestConceptSetup testConceptSetup;

    public Hooks(TestConceptSetup testConceptSetup) {
        this.testConceptSetup = testConceptSetup;
    }

    @After
    public void Afterscenario() throws IOException {
        testConceptSetup.testBase.WebDriverManager().quit();
    }

    @AfterStep
    public void Addscreenshot(Scenario scenario) throws IOException {
        WebDriver driver=testConceptSetup.testBase.WebDriverManager();
        if(scenario.isFailed())
        {
            File sourcePath=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            byte[] fileContent= FileUtils.readFileToByteArray(sourcePath);
            scenario.attach(fileContent,"image/png","image");
        }
    }


}


