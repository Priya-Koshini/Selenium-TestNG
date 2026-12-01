package com.demo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.demo.config.ConfigReader;

public class RadioCheckBoxesPage extends BasePage {

	public RadioCheckBoxesPage(WebDriver driver) {
		super(driver);
	}
	
	protected static final String url = ConfigReader.get("Rahulshetty.url");
	
	public void openUrl() {
		driver.get(url);
	}              
	
	//--------------------------------------Radio Buttons-------------------------
	   private static final By radioButtons= By.xpath("//input[@name=\"radioButton\"]");
	   
	    // ---------- checkboxes ----------
	    private final By checkboxes = By.cssSelector("input[type='checkbox']");
	    
	    
	   
	   public int countOfRadioButtons()
	   {
		   return driver.findElements(radioButtons).size();
	   }
	   
	   public void clickRadioButton(String value)
	   {
		   driver.findElement(By.xpath("//input[contains(@value,'"+value+"')]")).click();
	   }
	   
	   public boolean radioButtonSelected(String value)
	   {
		   return driver.findElement(By.xpath("//input[contains(@value,'"+value+"')]")).isSelected();
	   }
	   
	   // If any of the radio button is selected then it returns the value else if no radio buttons are selected then it retuns null
	   public String getRadioButtonValue()
	   {
		   for(WebElement radio: driver.findElements(radioButtons))
		   {
			   if(radio.isSelected())
				   return radio.getDomProperty("value");
		   }
	   		   return null;
	   }

	   
	   //-----------
	  /* public void radioBoxesAll()
	   {
		List<WebElement>  radioboxes = driver.findElements(radioButtons);
		
		radioboxes.get(1).click();
		
		           //or
		
		 for(WebElement a:radioboxes)
		 {
			if(a.getAttribute("value").equals("radio2"))
			{
				a.click();
				break;
			}	
		 }
		
		//or selects radio 1 as count=1

	    int count = 1;

	    for (WebElement a : radioboxes) {

	        count++;

	        if (count == 2) {
	            a.click();
	            break;
	        }
	    }
  }
	   public boolean radio2IsSelected()
	   {
		   return driver.findElement(radio2).isSelected();
	   } */
	   
	  //----------------------------------CheckBoxes---------------------------------------
	   

// =====================================================================
// 2. CHECKBOXES   (Option1, Option2, Option3; each is independent)
//    Selenium has no check()/uncheck(): look at isSelected(), click only when needed.
// =====================================================================
public int countCheckboxes() {
return driver.findElements(checkboxes).size();
}

private WebElement option(int number) {
return driver.findElement(By.id("checkBoxOption" + number));
}

public RadioCheckBoxesPage checkOption(int number) {
WebElement box = option(number);
if (!box.isSelected()) {
    box.click();
}
return this;
}

public RadioCheckBoxesPage uncheckOption(int number) {
WebElement box = option(number);
if (box.isSelected()) {
    box.click();
}
return this;
}

public boolean isOptionChecked(int number) {
return option(number).isSelected();
}

public RadioCheckBoxesPage checkAllOptions() {
for (int number = 1; number <= countCheckboxes(); number++) {
    checkOption(number);
}
return this;
}

public RadioCheckBoxesPage uncheckAllOptions() {
for (int number = 1; number <= countCheckboxes(); number++) {
    uncheckOption(number);
}
return this;
}

/** The values (option1, option2 ...) of the checked boxes. */
public List<String> getCheckedValues() {
List<String> values = new ArrayList<>();
for (WebElement box : driver.findElements(checkboxes)) {
    if (box.isSelected()) {
        values.add(box.getDomProperty("value"));
    }
}
return values;
}
}
	   



