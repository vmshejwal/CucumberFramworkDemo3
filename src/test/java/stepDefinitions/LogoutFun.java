package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObject.LoginPageObject;
import pageObject.LogoutPageObject;
import pageObject.PageObjectManager;
import utilis.TestConceptSetup;

import java.util.Set;

public class LogoutFun
{
    public WebDriver driver;
    TestConceptSetup testConceptSetup;
    LoginPageObject loginPageObject;
    LogoutPageObject logoutPageObject;
    PageObjectManager pageObjectManager;
    public LogoutFun(TestConceptSetup testConceptSetup)
    {
        loginPageObject=testConceptSetup.pageObjectManager.getLoginPageObject();
        logoutPageObject=testConceptSetup.pageObjectManager.getLogoutPageObject();
        this.testConceptSetup=testConceptSetup;
    }

    @Then("the user captures evidence of successful login")
    public void the_user_captures_evidence_of_successful_login() {
        logoutPageObject.setCapturingevidence();

           /* String successfulloginevidence=testConceptSetup.driver.findElement(By.xpath("//div[@class='ml-1 Typography__body-large__a8hFM font-sans']")).getText();
              System.out.println(successfulloginevidence);*/
    }
    @When("the user clicks on the logout button")
    public void the_user_clicks_on_the_logout_button() throws InterruptedException {
        logoutPageObject.setReachtologoutoption();
       /* testConceptSetup.driver.findElement(By.xpath("//button[@aria-label='Account']//*[name()='svg']")).click();
        testConceptSetup.driver.findElement(By.xpath("//span[normalize-space()='Log Out']")).click();
        Thread.sleep(8000);*/

    }
    @Then("the user captures evidence of the login page displayed correctly")
    public void the_user_captures_evidence_of_the_login_page_displayed_correctly() {

        logoutPageObject.setCapturingsigninpageevidence();
        /*String successfullogoutevidence= testConceptSetup.driver.findElement(By.xpath("//h3[normalize-space()='Sign in']")).getText();
        System.out.println(successfullogoutevidence);*/
    }
}
