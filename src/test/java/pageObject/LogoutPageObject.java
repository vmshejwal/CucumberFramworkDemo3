package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPageObject {
    public WebDriver driver;
    public LogoutPageObject(WebDriver driver)
    {
        this.driver=driver;
    }
    By capturingevidence= By.xpath("//div[@class='ml-1 Typography__body-large__a8hFM font-sans']");
    By reachtologoutoption=By.xpath("//button[@aria-label='Account']//*[name()='svg']");
    By clickonlogoutbtn=By.xpath("//span[normalize-space()='Log Out']");
    By capturingsigninpageevidence=By.xpath("//h3[normalize-space()='Sign in']");

    public void setCapturingevidence(){
        String successfulloginevidence=driver.findElement(capturingevidence).getText();
        System.out.println(successfulloginevidence);
    }
    public  void setReachtologoutoption() throws InterruptedException {
        driver.findElement(reachtologoutoption).click();
        driver.findElement(clickonlogoutbtn).click();
        Thread.sleep(8000);
    }
    public  void setCapturingsigninpageevidence(){
        String successfullogoutevidence=driver.findElement(capturingsigninpageevidence).getText();
        System.out.println(successfullogoutevidence);
    }

}
