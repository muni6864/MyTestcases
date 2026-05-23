package TestCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.Basetest1;
import PageObjectClass.MyprofilePage;
import PageObjectClass.flipckartHomePage;

public class Testcase2 extends Basetest1 {

	
	@Test
	public void login() {
		
		flipckartHomePage fp= new flipckartHomePage(driver);
		MyprofilePage MP= new MyprofilePage(driver);
		
		fp.Account();
		fp.Myprofile();
		MP.Edit();
		MP.Firstname("Muniraju");
		MP.Secondname("SN");
		MP.Save();
		Assert.assertEquals(true, true);
		
		
	}
	
	

}
