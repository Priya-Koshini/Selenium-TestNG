package com.demo.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.demo.config.ConfigReader;


public class BasePage {
	/*In the Selenium Page Object Model (POM), a BasePage is commonly a parent 
	class that contains shared functionality used by multiple page classes by extending the base class. */
	
	 protected final WebDriver driver;
	 protected WebDriverWait wait;
	 
	 //constructor
	public BasePage(WebDriver driver)
	 {
		//Once the constructor assigns a WebDriver reference, you cannot reassign the field to another reference.
     //Mandatory
	 this.driver = driver;
	 //Any one wait can be used either implicit or explicit
	 //Implicit Wait - Optional and applicable for all elements in page classes
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 //or - getting the value from cofig.properities
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait.seconds")));
	 //Explicit Wait - Optional and applicable only for specific elements in page classes (wait.until())
	 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 //or
	 this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
	 } 
	
	
	/*public String gettitle()
	{
		return driver.getTitle();
	}*/
	
	public String gettitle()
	{
		String title = driver.getTitle();
		return title;
	}
	
	public String getCurrentURL()
	{
		return driver.getCurrentUrl();
	}
     
	public String pageSource()
	{
		return driver.getPageSource();
	}
	
	public void refreshPage()
	{
		driver.navigate().refresh();
	}
	public void backToPage()
	{
		driver.navigate().back();
	}
	
	public void forward()
	{
		driver.navigate().forward();
	}
	//------Switching to Alert Using Explict Wiat with Expected Condition-------------------
	
	public Alert alertsConceptUsingWait()
	{
	return wait.until(ExpectedConditions.alertIsPresent());
	}
	
	public void acceptAler()
	{
		alertsConceptUsingWait().accept();
	}
	
	//------Switching to Alert Using Switching Command --driver.switchTo().alert()-------------------
	
	public Alert alertsConcept()
	{
		return driver.switchTo().alert();
	}
	
	public void acceptAlert()
	{
		alertsConcept().accept();
	}
	
	public void dismissAlert()
	{
		alertsConcept().dismiss();
	}
	
	public String getTextFromAlert()
	{
		return alertsConcept().getText();
	}
	public void sendKeysToAlert(String text)
	{
		alertsConcept().sendKeys(text);
	}
	
	public boolean isAlertPresent()
	{
		try
		{
		driver.switchTo().alert();	
		return true;
		}catch(NoAlertPresentException e) 
		{
		return false;
		}
	}

}
