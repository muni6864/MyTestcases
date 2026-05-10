package PageObjectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Homepage{
    WebDriver driver;

  
    private By nameInput = By.id("name");

    public Homepage(WebDriver driver) {
        this.driver = driver;
    }

    
    public void enterName(String name) {
        WebElement element = driver.findElement(nameInput);
        element.clear();
        element.sendKeys(name);
    }
}