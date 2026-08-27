import java.io.File;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestProject {
	
	WebDriver driver;
	WebDriverWait wait;
	@BeforeTest
	void tearup() {
		
		driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		System.out.print("Browser lanuched successfully");
		  driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	
	@Test(priority=1)
	void testmethod1() {
	
WebElement text = driver.findElement(By.xpath("//input[@id=\"name\"]"));
text.sendKeys("muniraju");

WebElement radio= driver.findElement(By.xpath("//label[contains(text(),\"Male\")]"));
if(!radio.isSelected()) {
	radio.click();
	
}

WebElement dropdown= driver.findElement(By.xpath("//select[@id=\"country\"]"));
Select sp = new Select(dropdown);
sp.selectByVisibleText("Canada");

WebElement date= driver.findElement(By.xpath("//input[@id=\"start-date\"]"));
date.sendKeys("12/06/2026");

WebElement simplepromt= driver.findElement(By.xpath("//button[contains(text(),\"Simple Alert\")]"));
simplepromt.click();
driver.switchTo().alert();
String promttext= simplepromt.getText();
System.err.println(promttext);

((Alert) simplepromt).accept();


List<String> choicesToSelect = List.of("Sunday", "Wednesday", "Saturday");

List<WebElement> checkboxes = driver.findElements(By.xpath("//input[contains(@class,'form-check-input') and @type='checkbox']"));

for (WebElement checkbox : checkboxes) {
 
    String checkboxValue = checkbox.getAttribute("Sunday"); 

    if (choicesToSelect.contains(checkboxValue) && !checkbox.isSelected()) {
        checkbox.click();
    }
}


	}
	
	
	
	
	}


