package com.demo.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.BasePage;
import com.demo.pages.RadioCheckBoxesPage;


public class RadioCheckBoxesTest extends BaseTest {
	
	private RadioCheckBoxesPage RadioCheckPageMethods;
	private BasePage basePageMethods;
	
	@BeforeMethod(alwaysRun=true)
	public void initPages()
	{
		RadioCheckPageMethods=new RadioCheckBoxesPage(getDriver());	
		basePageMethods = new BasePage(getDriver());
	}
	//--------------------------Radio Buttons--------------------------------------
	@Test(description="Radio Buttons", enabled=false)
	public void radioButtonsTest() throws InterruptedException
	{
		RadioCheckPageMethods.openUrl();
//		Thread.sleep(5000);
//		RadioCheckPageMethods.radioBoxesAll();
//		Thread.sleep(5000);
//		Assert.assertEquals(RadioCheckPageMethods.radio2IsSelected(), true," Radio button 2 is not selected");
		
		Assert.assertEquals(RadioCheckPageMethods.countOfRadioButtons(), 3, "Radio Button count/Size is not matching");
		System.out.println("Count of radio button is " +RadioCheckPageMethods.countOfRadioButtons());
		RadioCheckPageMethods.clickRadioButton("radio3");
		Thread.sleep(5000);
		Assert.assertTrue(RadioCheckPageMethods.radioButtonSelected("radio3"), "Radio3 is not selected");
		//Negative TC  i selected radio 2 but checking for radio 3 
		//Assert.assertTrue(RadioCheckPageMethods.radioButtonSelected("radio2"), "Radio2 is not selected");
		
		Assert.assertFalse(RadioCheckPageMethods.radioButtonSelected("radio2"), "Radio2 is selected");
		Assert.assertFalse(RadioCheckPageMethods.radioButtonSelected("radio1"), "Radio1 is selected");

	}
	
	@Test(description="Radio Buttons", enabled=true)
	public void radioButtonscheck() throws InterruptedException
	{
		
		RadioCheckPageMethods.openUrl();
        // selects Radio Button 2 
		RadioCheckPageMethods.clickRadioButton("radio2");
		//checks if radio2 is selected or not and return either true or false
		System.out.println(RadioCheckPageMethods.getRadioButtonValue());	
	}	
	
//--------------------------Check Boxes--------------------------------------
	
	 // ===================== 2. CHECKBOXES =====================
    @Test(description = "Checkboxes: each one is independent",enabled=false)
    public void checkboxTest() {
        Assert.assertEquals(RadioCheckPageMethods.countCheckboxes(), 3, "Option1, Option2 and Option3");
        Assert.assertTrue(RadioCheckPageMethods.getCheckedValues().isEmpty(), "Nothing is checked at first");
       
        // Step 1: check two boxes
        RadioCheckPageMethods.checkOption(1).checkOption(3);
        Assert.assertTrue(RadioCheckPageMethods.isOptionChecked(1));
        Assert.assertFalse(RadioCheckPageMethods.isOptionChecked(2));
        Assert.assertTrue(RadioCheckPageMethods.isOptionChecked(3));
        Assert.assertEquals(RadioCheckPageMethods.getCheckedValues(), List.of("option1", "option3"));

        // Step 2: uncheck one box
        RadioCheckPageMethods.uncheckOption(1);
        Assert.assertFalse(RadioCheckPageMethods.isOptionChecked(1));
        Assert.assertEquals(RadioCheckPageMethods.getCheckedValues(), List.of("option3"));

        // Step 3: check all, then uncheck all
        RadioCheckPageMethods.checkAllOptions();
        Assert.assertEquals(RadioCheckPageMethods.getCheckedValues(), List.of("option1", "option2", "option3"));
        RadioCheckPageMethods.uncheckAllOptions();
        Assert.assertTrue(RadioCheckPageMethods.getCheckedValues().isEmpty());
    }

}
