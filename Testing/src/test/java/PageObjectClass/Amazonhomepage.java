package PageObjectClass;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Amazonhomepage {
	
	WebDriver driver;

	public Amazonhomepage(WebDriver driver) {
		this.driver = driver;
	}
	 

	private By searchBox = By.id("twotabsearchtextbox");
	private By suggestionItems = By.xpath("//div[@class='left-pane-results-container']//div[contains(@aria-label,'iphone')]");

	public void enterSearchText(String text) {
		WebElement element = driver.findElement(searchBox);
		element.clear();
		element.sendKeys(text);
	}
	
	public List<WebElement> getSuggestionElements() {
		return driver.findElements(suggestionItems);
	}
}