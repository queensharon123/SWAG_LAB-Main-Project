package testpkg;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import basepkg.Base_class;
import basepkg.Reporterclass;
import pagepkg.Login_page;
import pagepkg.Product_page;

public class Product_test extends Base_class{
//   Login_page log = new Login_page(driver);
//   Product_page pdt = new Product_page(driver);
   
	Login_page log;
    Product_page pdt;

    @BeforeMethod
    public void setupPages() {
       
        log = new Login_page(driver);
        pdt = new Product_page(driver);
    }
	
	
   @Test(priority = 1)
   public void logo() throws IOException, InterruptedException
   {
	   log.setvalue("standard_user", "secret_sauce");
	   log.login_button();
	   test=extent.createTest("logo validation test");
	   WebElement x = pdt.logoverify();
	   if(x.isDisplayed())
	   {
		   test.pass("logo dispalyed in product page");
	   }
	   else
	   {
		   String path = Reporterclass.screenshotMethod(driver, "logo validation");
		   test.addScreenCaptureFromPath(path);
		   test.fail("logo not displayed");
	   }
   }
   @Test
   public void additemstocart() throws InterruptedException
   {
	   log.setvalue("standard_user", "secret_sauce");
	    log.login_button();
	   
	   pdt.additems();
	   List<WebElement> dtl=pdt.productdtls();
	   System.out.println("Total Number of products: "+dtl.size());
	   for(WebElement product : dtl)
	   {
		   System.out.println(product.getText());
	   }
   }
}
