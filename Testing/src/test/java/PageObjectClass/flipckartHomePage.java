package PageObjectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import BaseTest.Basetest1;


public class flipckartHomePage extends Basetest1 {
    
    private WebDriver driver;
    
    private final By accounts = By.xpath("//span[contains(@class,'v1zwn27') and contains(text(),'Account')]");
    
    private final By myprofile = By.xpath("//span[contains(@class,\"v1zwn27\") and contains(text(),'Account')]");
    
    public flipckartHomePage(WebDriver driver) {
        this.driver = driver;
    }

    
    public void Account() {
    	WebElement Account = driver.findElement(accounts);	
    Account.click();
    }
    
    
    public void Myprofile() {
    	WebElement Myprofile = driver.findElement(myprofile);	
    	Myprofile.click();
    }
    
    }

