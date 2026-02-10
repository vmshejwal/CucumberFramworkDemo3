package pageObject;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
    public WebDriver driver;
    public LoginPageObject loginPageObject;
    public LogoutPageObject logoutPageObject;
    public PageObjectManager(WebDriver driver)
    {
        this.driver=driver;
    }
    public LoginPageObject getLoginPageObject()
    {
        loginPageObject=new LoginPageObject(driver);
        return loginPageObject;
    }
    public LogoutPageObject getLogoutPageObject()
    {
        logoutPageObject=new LogoutPageObject(driver);
        return logoutPageObject;
    }
}
