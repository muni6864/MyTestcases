package TestCases;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import org.testng.annotations.Parameters;

public class Testcase3 {
    WebDriver driver;
    WebDriverWait wait;
    
    @Parameters({"browser"})
    @BeforeTest
    public void tearup(String browser) {
    	
    	if(browser.equalsIgnoreCase(browser)) {
    		driver= new ChromeDriver();
    	}
    	else if(browser.equalsIgnoreCase(browser)) {
    		driver= new EdgeDriver();
    	}
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        // Good practice to keep implicit wait low when mixing with explicit waits
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3)); 
        System.out.println("Browser launched successfully");
    }
    
    @Test
    public void testmethod() {
        WebElement searcharea = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        searcharea.sendKeys("Apple");
        
        // 3. FIXED WAIT: Added a quick wait for elements to load before grabbing the list
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String listXpath = "//ul[@role='listbox']//li//span[contains(., 'App')]";
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(listXpath)));
        
        // 4. FIXED XPATH: Changed from text() to '.' to handle Google's bold tags safely
        List<WebElement> suggestion = driver.findElements(By.xpath(listXpath));
        
        System.out.println("Printing suggestions found in testmethod 1:");
        for(WebElement singleSuggestion : suggestion) {
            String test = singleSuggestion.getText().trim();
            if (!test.isEmpty()) {
                System.out.println(test);
            }
        }   
    }
    
    @Test(dependsOnMethods= {"testmethod"})
    public void testmethod2() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String robustXpath = "//ul[@role='listbox']//div//span[contains(., 'Apple')]";
        
        WebElement suggestion = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(robustXpath)));
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", suggestion);
        System.out.println("Successfully clicked suggestion via JS executor.");
    }
    
    @AfterTest
    public void teardown() {
        if(driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }
}