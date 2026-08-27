package TestCases;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class Testcase4 {
    
    WebDriver driver;
    
    @Parameters({"browser"})
    @BeforeTest
    public void tearUP(String browser) {
    	if(browser.equalsIgnoreCase(browser)) {
    		driver= new ChromeDriver();
    	}
    	else if(browser.equalsIgnoreCase(browser)) {
    		driver= new EdgeDriver();
    	}

        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        System.out.println("Browser launched successfully");
    }
    
    @Test
    public void TestMethod() {
        By hamburgerMenu = By.id("nav-hamburger-menu");
        By echoProduct = By.xpath("//a/div[contains(text(),'Echo')]");
         
        WebElement menuElement = driver.findElement(hamburgerMenu);
        menuElement.click();
         
       
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement echoElement = wait.until(ExpectedConditions.visibilityOfElementLocated(echoProduct));
         
   
        if(echoElement.isDisplayed()) {
            echoElement.click();
            System.out.println("Test case is pass");
        }
    }
    
    @AfterTest
    public void tearDown() {
         if(driver != null) {
             driver.quit();
             System.out.println("Browser closed Successfully");
         }
    }
}