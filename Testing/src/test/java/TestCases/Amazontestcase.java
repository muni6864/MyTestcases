package TestCases;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import BaseTest.BaseAmazontest;
import PageObjectClass.Amazonhomepage;

public class Amazontestcase extends BaseAmazontest {	
	Amazonhomepage amazonPage;
	@BeforeMethod
	public void setupPOM() {
		amazonPage = new Amazonhomepage(driver);
	}
	
	@Test
	public void verifyAmazonSearchSuggestions() {
		amazonPage.enterSearchText("Iphone");
		List<WebElement> textSearchList = amazonPage.getSuggestionElements();
		for (int i = 0; i < textSearchList.size(); i++) {
			WebElement element = textSearchList.get(i);
			System.out.println("Suggestion " + (i + 1) + ": " + element.getText());
		}
	}
}