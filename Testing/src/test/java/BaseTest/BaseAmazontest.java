package BaseTest;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseAmazontest {

    protected WebDriver driver;
    
    // @Parameters reads the "browserType" value from the running test block in testng.xml
    @Parameters("browserType")
    @BeforeTest
    public void tearup(String browser) {
        
        System.out.println("Initializing execution on browser: " + browser.toUpperCase());
        
        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
                
            case "edge":
                driver = new EdgeDriver();
                break;
                
            case "ie":
                InternetExplorerOptions ieOptions = new InternetExplorerOptions();
                ieOptions.attachToEdgeChrome();
                ieOptions.ignoreZoomSettings();
                ieOptions.introduceFlakinessByIgnoringSecurityDomains();
                
                driver = new InternetExplorerDriver(ieOptions);
                break;
                
            default:
                throw new IllegalArgumentException("Browser type '" + browser + "' is not supported. Defaulting to Chrome setup.");
        }
        
        driver.get("https://amazon.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    // Getter method so MyTestListener can fetch the correct driver instance for failure screenshots
    public WebDriver getDriver() {
        return this.driver;
    }
    
    @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed cleanly.");
        }
    }
}