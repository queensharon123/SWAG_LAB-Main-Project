package basepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reporterclass {
    public static WebDriver driver;
    public static ExtentSparkReporter reporter;
    public static ExtentReports extent;
    public static ExtentTest test;
    
    // "C:\Users\Sharon\Desktop\SELENIUM AUTOMATION\DataSwagminiproject.xlsx"
    @BeforeMethod
    public static ExtentReports sam()
    {
    	
    	reporter = new ExtentSparkReporter("C:\\Users\\Sharon\\Downloads\\Untitled spreadsheet.xlsx"); // set path
	    reporter.config().setDocumentTitle("Automation report");
	    reporter.config().setReportName("Functional testing");
	    reporter.config().setTheme(Theme.DARK);

	    extent = new ExtentReports();
	    extent.attachReporter(reporter);
	    extent.setSystemInfo("hostname", "localhost");
	    extent.setSystemInfo("os", "windows11");
	    extent.setSystemInfo("tester name", "Queen");
	    extent.setSystemInfo("browsername", "chrome");
	   // driver = new ChromeDriver();
	    return extent;
	}

	//@AfterMethod
//	public void eg() {
//	    driver.get(url);
//	}
//	@Test
//	public void titleverification() {
//	    test = extent.createTest("title verification");
//	    String exp = "Swag Labs";
//	    String act = driver.getTitle();
//	    Assert.assertEquals(act, exp);
//	}
//
//	@Test
//	public void buttontextverification() {
//	    test = extent.createTest("button verification");
//	    WebElement btntxt = driver.findElement(By.name("login-button"));
//	    String text = btntxt.getAttribute("value");
//	    String exp = "login";
//	    Assert.assertEquals(text, exp);
//	}
//    @AfterTest
//    public void teardown()
//    {
//    	     extent.flush();
//    }
    
    @AfterMethod
    public void brrowserclose(ITestResult result) throws IOException //interface that represents the result
    {
        if(result.getStatus() == ITestResult.FAILURE)
        {
            test.log(Status.FAIL, "test case failed is " + result.getName());
            test.log(Status.FAIL, "test case failed is " + result.getThrowable());
            String screenshotpath = screenshotMethod(driver,result.getName());
            test.addScreenCaptureFromPath(screenshotpath);
        }
        else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "test case skipped is " + result.getName());
        }
        else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "test case Passed is " + result.getName());
        }
    }

    public static String screenshotMethod(WebDriver driver, String screenshotname) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String destination = "C:\\Users\\Sharon\\eclipse-workspace\\swag_mini_project\\Reports\\"+screenshotname+".png";
        FileHandler.copy(src, new File(destination));
        return screenshotname + ".png";
        //return destination;
        
    }
    }

