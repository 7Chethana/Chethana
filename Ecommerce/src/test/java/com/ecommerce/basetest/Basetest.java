package com.ecommerce.basetest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.browserfactory.BrowserManager;
import com.ecommerce.utils.AcessPropertyFiles;
import com.ecommercepageobject.AutehnciationPage;

public class Basetest {
	private WebDriver driver;
	protected AutehnciationPage ap;
	private AccessPropertyFiles porpFile;
	@BeforeMethod
	public void precondition() {
		BrowserManager manager=new BrowserManager();
		driver=manager.browserInit("CHROME");
		driver.manage().window().maximize();
		porpFile =new AcessPropertyFiles();
		String wait=porpFile.prop.getProperty("wait");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(wait)));
		driver.manage().deleteAllCookies();
		String url=porpFile.prop.getProperty("url");
		driver.get(url);
		ap=new AutehnciationPage(driver);
	}
	@AfterMethod
	public void postcondition() {
		driver.quit();
	}
}
