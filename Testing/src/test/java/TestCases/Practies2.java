package TestCases;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Practies2 {
    
    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest 
    @Parameters({"browser"})
    public void tearup(String browser) {
        
        System.out.println("Initializing test execution...");
        
        if (browser.equalsIgnoreCase("Chrome")) { 
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase("Edge")) { 
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser \"" + browser + "\" is not supported.");
        }

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        System.out.println("Web application launched successfully on: " + browser);
    }

    @Test(priority=1)
    public void AllProduct() {
   
        WebElement allProductDropdown = driver.findElement(By.id("searchDropdownBox"));
        allProductDropdown.click();
        
       
        WebElement amazonLaunchpad = driver.findElement(By.xpath("//a[contains(text(),'Amazon Launchpad')]"));
        amazonLaunchpad.click(); 
        
        System.out.println("Successfully interacted with the product category navigation.");
    }

   
}