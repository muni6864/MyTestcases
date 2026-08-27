import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;

public class Testcase3 {
    
    @Test
    public void testmethod(){
        // 1. Initialize WebDriver
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://www.cricbuzz.com/cricket-stats/points-table/test/icc-world-test-championship");
            driver.manage().window().maximize();
            
            String country = "Australia";
            
            // 2. Wait for the country row to load to prevent ElementNotVisibleException
            By teamLocator = By.xpath("//a[contains(text(),'" + country + "')]");
            wait.until(ExpectedConditions.presenceOfElementLocated(teamLocator));
            
            // 3. Dynamic XPath: Finds Australia's row first, then grabs the last cell (PCT) in that row
            WebElement pointsEle = driver.findElement(By.xpath(
                "//a[contains(text(),'" + country + "')]/ancestor::tr[1]/td[last()]" + 
                " | " +
                "//a[contains(text(),'" + country + "')]/ancestor::div[contains(@class,'row') or contains(@class,'grid')][1]/div[last()]"
            ));
            
            // FIX: String text must capture the output of getText()
            String teamPoints = pointsEle.getText();
            
            System.out.println("Current Team: " + country);
            System.out.println("Team PCT Points are: " + teamPoints);
           
        } catch (Exception e) {
            System.err.println("An error occurred while fetching table data: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}