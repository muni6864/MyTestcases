package TestCases;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.time.Duration; // Make sure to add this import at the top of your file
import org.openqa.selenium.By;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practies1 {
	WebDriver driver;
	WebDriverWait wait;
	
	
	@BeforeTest
	public void tearup() {
		
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		System.out.println("Website lanched succesfully");
		
	}
	
	@Test(priority=1)
	public void amazon_website() throws InterruptedException {
		
		WebElement serchbar = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		serchbar.sendKeys("Apple");
		
		WebElement Clicksearch = driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]"));
				Clicksearch.click();
				
				Thread.sleep(10);
				WebElement selectbrarnd = driver.findElement(By.xpath("//span[contains(text(), 'Apple') and contains(@class, 'a-color-state a-text-bold')]"));
				selectbrarnd.click();
				
				WebElement addcart = driver.findElement(By.xpath("//button[contains(@id, 'a-autoid') and contains(@class, 'a-button-text')]"));
				
				addcart.click();
				
				WebElement itemadded = driver.findElement(By.xpath("//span[contains(text(), '2') and contains(@data-a-selector, 'inner-value')]"));
				
				if(itemadded !=null) {
				
				System.out.println("Added I tem to cart successfully ");
				}
				else {
					System.out.println("No item added");
				}
	}
	

	

}
