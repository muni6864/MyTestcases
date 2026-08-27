package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testcase5 {
	
	@Test
	public void amazonwebsiteluch() {
		
		WebDriver driver;
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		System.out.println("Browser lanched succesfully");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement menu= driver.findElement(By.xpath("//span[contains(@class,\"hm-icon-label\")]"));
		menu.click();	
		WebElement submenu= driver.findElement(By.xpath("//a/div[contains(text(),\"Echo\")]"));
		submenu.click();		
		
		
	}

}
