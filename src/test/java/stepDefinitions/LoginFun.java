package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObject.LoginPageObject;
import pageObject.PageObjectManager;
import utilis.TestConceptSetup;

import java.util.Set;

public class LoginFun
{
    public WebDriver driver;
    TestConceptSetup testConceptSetup;
    LoginPageObject loginPageObject;
    PageObjectManager pageObjectManager;

    public LoginFun(TestConceptSetup testConceptSetup)
    {
        loginPageObject=testConceptSetup.pageObjectManager.getLoginPageObject();
        this.testConceptSetup=testConceptSetup;
    }
    @Given("the user has opened the application URL successfully")
    public void the_user_has_opened_the_application_url_successfully() throws InterruptedException {


    }
    @When("the user clicks on the login button")
    public void the_user_clicks_on_the_login_button() throws InterruptedException {


        loginPageObject.setClickonsign();

        /*testConceptSetup.driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
           String parentWindow= testConceptSetup.driver.getWindowHandle();
           Set<String> allWindows=testConceptSetup.driver.getWindowHandles();
           for (String windowhandle:allWindows)
           {
               if(!windowhandle.equals(parentWindow))
               {
                   testConceptSetup.driver.switchTo().window(windowhandle);
                   break;
               }
           }
        System.out.println("Switched to new window: " + testConceptSetup.driver.getTitle());
        Thread.sleep(4000);*/

    }
    @When("enters valid login credentials")
    public void enters_valid_login_credentials() throws InterruptedException {
        loginPageObject.setUserid();

        /*testConceptSetup.driver.findElement(By.xpath("//input[@id='idToken1']")).sendKeys("vmshejwal");
        testConceptSetup.driver.findElement(By.xpath("//input[@id='idToken2']")).sendKeys("Welcome@1234");
        testConceptSetup.driver.findElement(By.xpath("//input[@id='loginButton_0']")).click();
        Thread.sleep(12000);*/
    }

}
