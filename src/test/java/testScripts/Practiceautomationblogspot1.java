package testScripts;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import commonutils.Utility;

public class Practiceautomationblogspot1 {
	
	
  WebDriver driver;
	  
  WebDriverWait wait ;
  
  
  @BeforeTest
  
  public void setup() throws IOException {
	  
	  String configpath=System.getProperty("user.dir")+ "//src//test//resources//configFiles//config.properties" ;
	  FileInputStream fin =new FileInputStream(new File(configpath));
	  Properties prop=new Properties();
	  prop.load(fin);
	  
	  String strbrowser=prop.getProperty("browser");
	  String strurl=prop.getProperty("url");
	  
	  if (strbrowser.equalsIgnoreCase("chrome")) {
		  driver=new ChromeDriver();
		  
	  }
	  
	  else if (strbrowser.equalsIgnoreCase("edge")) {
		  
		  driver=new EdgeDriver();
	  }
	  
	
	  wait =new WebDriverWait(driver,Duration.ofSeconds(15));
	  
	  driver.get(strurl);
	  //driver.get("https://testautomationpractice.blogspot.com/");
  }
  
  @Test
 
 public void rdchksoftassertTest() {
	 

	  
	 


	  WebElement chkbox=driver.findElement(By.id("sunday"));
	  
	if (!chkbox.isSelected())
		
	{
		chkbox.click();
		
	}
	 
	SoftAssert soft=new SoftAssert();
	
	soft.assertFalse(chkbox.isSelected());  
	
	  wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("male")))).click();
	  soft.assertTrue(driver.findElement(By.id("male")).isSelected());
	  soft.assertAll();
	  
	  
  }
  
  @Test
  
  
  public void drpDownTest() {
	  
	  Select sel=new Select(driver.findElement(By.id("country")));
	  
	 // sel.selectByIndex(1);
	  
	 // WebElement selectedoptionelement=sel.getFirstSelectedOption();
	 
	 // String selectedoptionvalue=selectedoptionelement.getText();
	  
	 
	  
	// Assert.assertEquals(selectedoptionvalue, "Canada");
	  
	//  System.out.println("1st index Canada selected");
	  
	sel.selectByValue("usa");
	
	  WebElement selectedoptionelement=sel.getFirstSelectedOption();
	 
	 String selectedoptionvalue=selectedoptionelement.getText();
	 
	 Assert.assertEquals(selectedoptionvalue, "United States");
	 
     System.out.println("value usa is selected");
	 
	// sel.selectByVisibleText("United Kingdom");
	 
	// System.out.println("Text UK is selected");
	  
	  
  }
  
  
  @Test
  public void multiselect() throws IOException {
	  
WebElement mulselelement=driver.findElement(By.id("animals"));
	  Select mulsel=new Select(mulselelement);
	  
	 if (mulsel.isMultiple()) {
		 
		 mulsel.selectByIndex(0);
		 mulsel.selectByIndex(1);
		 mulsel.selectByIndex(2);
	 }
	  
List<WebElement> actualoptionvalues= mulsel.getAllSelectedOptions();
List<String> expectedvalues= Arrays.asList("Cat", "Cheetah", "Deer");
List<String> extractedtextlist= new ArrayList<>();

for (WebElement value:actualoptionvalues) {
	
	extractedtextlist.add(value.getText());
	
	
	
}
 
 
 Assert.assertEquals(extractedtextlist, expectedvalues);
 
  
 // TakesScreenshot scr=(TakesScreenshot)driver;
 // File source=scr.getScreenshotAs(OutputType.FILE);
 // String path=System.getProperty("user.dir")+"/screenshots/"+System.currentTimeMillis()+".png";
 // File destination=new File(path);
 // FileUtils.copyFile(source, destination);
 
 
 
  
  }
  
  @AfterMethod 

 public void teardown(ITestResult result ) {
  	
  if (result.getStatus()==result.FAILURE) {
  		
  		//extentTest.log(Status.FAIL, result.getThrowable().getMessage());
  		String path =Utility.getScreenshotPath(driver);
  		System.out.println("screenshots are placed in the mentioned path modified in Git hub 2"+path);
  		//extentTest.fail(MediaEntityBuilder.createScreenCaptureFromPath(path).build());
  		
  }
  	
  }

  
}
