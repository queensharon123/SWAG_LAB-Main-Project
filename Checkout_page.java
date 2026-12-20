package pagepkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Checkout_page {
	WebDriver driver;
	
	@FindBy(xpath="//div[@id='shopping_cart_container']")
	//@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement carticon;
	
	@FindBy(id = "checkout")
	WebElement checkout;
	
	@FindBy(id = "first-name")
	WebElement firstnamecheckout;
	
	@FindBy(id = "last-name")
	WebElement lastnamecheckout;
	
	@FindBy(id = "postal-code")
	WebElement postalcheckout;
	
	@FindBy(id = "continue")
	WebElement continuecheckout;
	
	@FindBy(xpath = "//*[@id=\"finish\"]")
	WebElement finish;
	
	public Checkout_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@Test
	public void cartclick()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500);");
		carticon.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(checkout));
		
		checkout.click();

		
	}
	public void checkoutinfo() throws InterruptedException
	{
		firstnamecheckout.sendKeys("Athira");
		lastnamecheckout.sendKeys("Nair");
		postalcheckout.sendKeys("654390");
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));
	    wait.until(ExpectedConditions.elementToBeClickable(continuecheckout));
		continuecheckout.click();
		Thread.sleep(3000);
		finish.click();
	}
	
	
}
