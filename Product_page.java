package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

public class Product_page {
	WebDriver driver;
	
	@FindBy(xpath="//div[@class='app_logo']")
	WebElement logo;
	
	@FindBy(xpath="//button[text()=\"Add to cart\"]")
	List<WebElement>cartbutton;
	
	@FindBy(xpath="//div[@class=\"inventory_item_label\"]")
	List<WebElement>productdetails;
	
	public Product_page(WebDriver driver)
    {
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
	
	public WebElement logoverify()
	{
		return logo;
	}
	public void additems() throws InterruptedException
	{
		for(WebElement items:cartbutton) {
			Thread.sleep(3000);
			//wait.until(ExpectedConditions.elementToBeClickable(items));
		    System.out.println("items "+items.getText());
		    items.click();
		}
	}
	public List<WebElement> productdtls()
	{
		return productdetails;
	}
}
