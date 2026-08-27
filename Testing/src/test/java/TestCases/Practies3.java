package TestCases;


import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.reactivex.rxjava3.functions.Action;
public class Practies3 {
	
	
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeTest
	public void tearup() {
		
		driver= new ChromeDriver();
		wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		System.out.println("Driver lanched succesfully");
	}
	
		@Test
	public void login_verification() {
	    
	    System.out.println("ready to execute test");
	    
	 
	    WebElement Uname = driver.findElement(By.xpath("//input[contains(@class, 'form-control')]"));
	    Uname.sendKeys("Muniraju");
	    

	    WebElement Email = driver.findElement(By.xpath("//input[contains(@class, 'form-control') and contains(@placeholder, 'Enter EMail')]"));
	    Email.sendKeys("munigowda6864@gmail.com"); 
	    
	    WebElement dropdown = driver.findElement(By.xpath("//select[contains(@class, 'form-control') and contains(@id, 'country')]"));
	    Select st = new Select(dropdown);
	    st.selectByVisibleText("Canada");
	    
	    
	    WebElement start = driver.findElement(By.xpath("//button[contains(@class, 'start') and contains(text(), 'START')]"));
	    start.click();
	    
	    

	    // drog and drop 
	    WebElement source = driver.findElement(By.xpath("//p[contains(text(), 'Drag me to my target')]"));

	    WebElement Destination = driver.findElement(By.xpath("//div[contains(@class, 'ui-droppable')]"));
	
	    Actions ac = new Actions(driver); 

	    ac.dragAndDrop(source, Destination).perform();
	    
	    
	    // file upload 
	    
	    WebElement uploadElement = driver.findElement(By.id("//input[contains(@id=\"singleFileInput\")]")); 

	    String filePath = "C:\\Users\\munik\\OneDrive\\Documents\\Research.pptx.pdf";

        uploadElement.sendKeys(filePath);
	    
	        
	}
	

	
	@AfterTest
	public void teardown() throws InterruptedException {
		
		if(driver!=null) {
			
			
		Thread.sleep(10000);
		driver.quit();
		System.out.println("Driver closed succesfully");
		}
	}
	

	@DataProvider(name = "logindata")
	public Object[][] getdata() {
	    return new Object[][] {
	        {"Krishna", "krishna123@gmail.com"},
	        {"Harish", "Harish234@gmail.com"}
	    };
	}

}
