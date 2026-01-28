package com.ecommercepageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutehnciationPage {
	private WebDriver driver;
	
	final private By emailTf=By.id("email");
	final private By pswTf=By.id("passwd");
	final private By signInBtn=By.id("SubmitLogin");
	
	//Elements for verification
	final private By cartText1=By.xpath("//b[.='Cart']");
	final private By womenElement=By.xpath("//a[@title='Women']");
	final private By dressesElement=By.xpath("//a[.='Dresses']");
	final private By tshirtElement=By.xpath("//b[.='Cart']");
	final private By cartText=By.xpath("//b[.='Cart']");
	
	final private By cartText=By.xpath("//b[.='Cart']");
	
	
	public  AutehnciationPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enterEmailValue(String emailValue) {
		driver.findElement(emailTf).sendKeys(emailValue);
	}
	
	public void enterPswValue(String pswdValue) {
		driver.findElement(pswTf).sendKeys(pswdValue);
	}
	
	public void clicksignInBtn() {
		driver.findElement(signInBtn).click();
	}
	
	public void doLogin(String emailValue,String pswdValue ) {
		driver.findElement(emailTf).sendKeys(emailValue);
		driver.findElement(pswTf).sendKeys(pswdValue);
		driver.findElement(signInBtn).click();
	}
}
