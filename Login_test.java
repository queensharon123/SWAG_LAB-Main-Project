package testpkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import basepkg.Base_class;
import basepkg.Reporterclass;
import pagepkg.Login_page;
import utilitiespkg.Utilities;

public class Login_test extends Base_class{
	Login_page log;
	
	@Test(priority = 1)
	public void fetchtitle()throws IOException
	{
		test = extent.createTest("title validation");
		String act = driver.getTitle();
		String exp = "Swag Labs";
		if(exp.equals(act))
		{
			test.pass("pass");
		}
		else
		{
			String path = Reporterclass.screenshotMethod(driver, exp);
			test.addScreenCaptureFromPath(path);
			test.fail("fail");
					
		}	
	}
   @Test(priority = 2)
   public void logoverification() throws IOException
   {
	   test= extent.createTest("logo validation test");
	   log = new Login_page(driver);
	   WebElement x = log.logoverification();
	    if(x.isDisplayed()) {
	    	test.pass("logo displayed");
	    }
	    else
	    {
	    	String path = Reporterclass.screenshotMethod(driver, "log");
	    	test.addScreenCaptureFromPath(path);
			test.fail("logo not displayed");
	    	
	    }	
   }
   @Test(priority = 3)
   public void buttontextvalidation() throws IOException
   {
	   test= extent.createTest("Button Text Validation"); 
	   log = new Login_page(driver);
	   String text = log.login.getDomAttribute("value");
	   if(text.equals("Login"))
	   {
		   test.pass("pass");
	   }
	   else
	   {
		   String path = Reporterclass.screenshotMethod(driver, text);
		   test.addScreenCaptureFromPath(path);
		   test.fail("fail");
	   }
   }
   @Test(priority = 4)
   public void placeholdervalidation() throws IOException
   {
	   test= extent.createTest("Place Holder Validation"); 
	   log = new Login_page(driver);
	   String username = log.username.getDomAttribute("placeholder");
	   String password = log.pass.getDomAttribute("placeholder");
	   if (username.equals("Username")&&password.equals("Password"))
	   {
		   test.pass("pass");
	   }
	   else
	   {
		   String path = Reporterclass.screenshotMethod(driver, "placeholder");
		   test.addScreenCaptureFromPath(path);
		   test.fail("fail");
	   }
   }
   @Test(priority = 5)
   public void set() throws IOException, InterruptedException
   {
//	   test = extent.createTest("Login test");
//	   log = new Login_page(driver);
//	   String xl = "C:\\Users\\Sharon\\Desktop\\SELENIUM AUTOMATION\\DataSwagminiproject.xlsx";
//	   String Sheet = "DataSwagminiproject";
//	   int rowCount = Utilities.getPhysicalRowCount(xl, Sheet);
//	   
//	    System.out.println("Total rows (including header) = " + rowCount);
//
//	    
//	    for (int i = 1; i < rowCount; i++) {
//	        String userName = Utilities.getCellValue(xl, Sheet, i, 0);
//	        String pswd = Utilities.getCellValue(xl, Sheet, i, 1);
//
//	        System.out.println("Row " + i + " -> Username: " + userName + ", Password: " + pswd);
//
//	        log.setvalue(userName, pswd);
//	        log.login_button();
//
//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//	        wait.until(ExpectedConditions.or(
//	            ExpectedConditions.urlContains("inventory.html"),
//	            ExpectedConditions.urlContains("saucedemo.com")
//	        ));
//
//	        if (driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html")) {
//	            test.pass("Login successful for user: " + userName);
//	            driver.get("https://www.saucedemo.com"); // reset for next iteration
//	        } else {
//	            String path = Reporterclass.screenshotMethod(driver, "Login_fail_" + userName);
//	            test.addScreenCaptureFromPath(path);
//	            test.fail("Login failed for user: " + userName);
//	            driver.get("https://www.saucedemo.com"); // reset for next iteration
//	        }
//	    }	
	   test=extent.createTest("login validation test");
		log=new Login_page(driver);
		String xl="C:\\Users\\Sharon\\Downloads\\Untitled spreadsheet.xlsx";
		String sheet="Sheet1";
		int rowcount=Utilities.getRowCount(xl, sheet);
		System.out.println(rowcount);
		for(int i=1;i<=rowcount;i++) {
			int cellcount=Utilities.getCellCount(xl, sheet, i);
			System.out.println("cell count:"+ cellcount);
			for(int j=0;j<cellcount;j+=2)
			{
	    String username=Utilities.getCellValue(xl, sheet, i, j);
	    System.out.println("username="+username);
	    String password=Utilities.getCellValue(xl, sheet, i, j+1);
		System.out.println("password="+password);
		log.setvalue(username, password);
		log.login_button();
		Thread.sleep(2000);
		if(driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html")) {
		System.out.println("logged in successfully");
		test.pass("pass");
					
		}
		else {
		String path=Reporterclass.screenshotMethod(driver, "loginsuccess_"+username);
		test.addScreenCaptureFromPath(path);
	    Thread.sleep(2000);
		driver.get("https://www.saucedemo.com/");
	    test.fail("fail");
	}
	}
	}
	}

	   
	   
	   
	   
	   
	   
	   
	   
	   
   }

