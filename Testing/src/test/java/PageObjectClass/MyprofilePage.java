package PageObjectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import BaseTest.Basetest1;

public class MyprofilePage extends Basetest1 {
	
	private WebDriver driver;
	
	private final By edit=By.xpath("//span [contains(@class, \"JrYYhF\")]");
	private final By firstname =By.xpath("//input[contains(@class,\"afiehA QRzexE\") and contains(@name,\"firstName\")]");
    private final By secondname=By.xpath("//input[contains(@class, \"afiehA QRzexE\" ) and contains(@name,\"lastName\")]");
    private final By save= By.xpath("//button[contains(@class,\"dSM5Ub uYZ6bH\") and contains(text(), 'SAVE')] ");

	public MyprofilePage(WebDriver driver) {

		this.driver = driver;
	}
	
	
	public void Edit() {
		
		WebElement Edit = driver.findElement(edit);
		Edit.click();
	}
	
	
	public void Firstname(String name) {
		WebElement Firstname =driver.findElement(firstname);
		Firstname.clear();
		Firstname.sendKeys(name);
	}
	
	public void Secondname(String lastname) {
		WebElement Secondname =driver.findElement(secondname);
		Secondname.clear();
		Secondname.sendKeys(lastname);
	}
	
	public void Save() {
		WebElement Save =driver.findElement(save);
		Save.click();

	}
	
	
	

}
