package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {
    WebDriver driver;
  //*[@id="user-name"]
//    @FindBy(xpath = "//*[@id="user-name"]")
//    public WebElement username;
    
    @FindBy(id = "user-name")
    public WebElement username;
    
    @FindBy(id = "password")
    public WebElement pass;
    
    @FindBy(name = "login-button")
    public WebElement login;
  //*[@id='root']/div/div[1]
    @FindBy(xpath = "//*[@id='root']/div/div[1]")
    public WebElement logo;
    
    public Login_page(WebDriver driver)
    {
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
    public WebElement logoverification()
    {
    	return logo;
    }
    public void setvalue(String user,String pwd) throws InterruptedException
    {
    	username.clear();
    	username.sendKeys(user);
   	pass.clear();
    	pass.sendKeys(pwd);
    }
    public void login_button()
    {
    	login.click();
    }
}
