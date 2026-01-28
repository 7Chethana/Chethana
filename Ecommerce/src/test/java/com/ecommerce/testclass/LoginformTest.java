package com.ecommerce.testclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommercepageobject.AutehnciationPage;

public class LoginformTest {
	WebDriver driver;
	AutehnciationPage ap;

	@BeforeMethod
	public void preconditions() {
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.automationpractice.pl/index.php?controller=authentication");
		 ap=new AutehnciationPage(driver);
	}
	@AfterMethod
	public void postcondition() {
		driver.close();
	}
	
	@Test
	public void empty_fields() {
		AutehnciationPage ap=new AutehnciationPage(driver);
		ap.doLogin(" ", " ");
	}
	
	public void invalidformat() {
		AutehnciationPage ap=new AutehnciationPage(driver);
	}
}
