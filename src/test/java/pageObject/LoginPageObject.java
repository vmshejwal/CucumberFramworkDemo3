package pageObject;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class LoginPageObject {
    public WebDriver driver;
    private String useridname= "vmshejwal";
    private String userpasswordname="Welcome@1234";
    public LoginPageObject(WebDriver driver)
    {
        this.driver=driver;
    }
    By clickonsign= By.xpath("//button[normalize-space()='Sign in']");
    By  userid=By.xpath("//input[@id='idToken1']");
    By userpassword=By.xpath("//input[@id='idToken2']");
    By loginbutton=By.xpath("//input[@id='loginButton_0']");

    public void setClickonsign() throws InterruptedException {
        driver.findElement(clickonsign).click();
        String parentWindow= driver.getWindowHandle();
        Set<String> allWindows=driver.getWindowHandles();
        for (String windowhandle:allWindows)
        {
            if(!windowhandle.equals(parentWindow))
            {
                driver.switchTo().window(windowhandle);
                break;
            }
        }
        System.out.println("Switched to new window: " + driver.getTitle());
        Thread.sleep(4000);
    }

    public void setUserid() throws InterruptedException {
        driver.findElement(userid).sendKeys(useridname);
        driver.findElement(userpassword).sendKeys(userpasswordname);
        driver.findElement(loginbutton).click();
        Thread.sleep(12000);
    }

}
