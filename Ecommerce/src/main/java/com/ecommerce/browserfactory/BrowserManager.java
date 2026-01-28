package com.ecommerce.browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserManager {
	public WebDriver browserInit(String browserName) {
		browserName=browserName.toLowerCase();
		switch (browserName) {
		case "chrome":
			new ChromeDriver();
			break;
		case "firefox":
			new FirefoxDriver();
			break;
		case "edge":
			new EdgeDriver();
			break;
		default:
			System.out.println("====Invalid browser passed==");
		}
		return null;
	}
}
