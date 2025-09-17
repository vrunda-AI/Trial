package com.Pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import engine.Keyword;

public class PIM_Page {
	Keyword keyword=new Keyword();

	Logger log=Logger.getLogger(PIM_Page.class);
	@FindBy(xpath="//span[text()='PIM']")
	WebElement pIM;

@FindBy(css="button.oxd-button.oxd-button--medium.oxd-button--secondary>i")
WebElement addBtn;

@FindBy(css="input.oxd-input.oxd-input--active.orangehrm-firstname")
WebElement empFirstName;

@FindBy(css="input[name='middleName']")
WebElement empMiddleName;


@FindBy(css="input[name='lastName']")
WebElement empLastName;

@FindBy(xpath="//label[text()='Employee Id']/following::input[1]")
WebElement empId;

@FindBy(css="button[type='submit']")
WebElement savebtn;

@FindBy(css="h6.oxd-text.oxd-text--h6.--strong")
WebElement empNameHeading;

@FindBy(css="Add Employee")
WebElement pIMTitle;

@FindBy(xpath="//h6[text()='Personal Details']")
WebElement headindPersnlDetls;

public PIM_Page(){
	PageFactory.initElements(Keyword.driver, this);
}
public void clickPIM() {
	pIM.click();
}
public void clickAddBtn() {
	addBtn.click();
}
public void enterEmpFirstName(String FirstName) {
	empFirstName.sendKeys(FirstName);
}

public void enterEmpMiddleName(String middleName) {
	empMiddleName.sendKeys(middleName);
}
public void enterEmpLastName(String lastName) {
	empLastName.sendKeys(lastName);
}
public void doClearOldId() {
	empId.clear();

}
public void enterEmpId(String id) {
	empId.sendKeys(id);
}
public void clickOnSaveBtn() {
	savebtn.click();
}
public String getEmpNameHeading() {
	keyword.waitTillVisibilityOfExpectedCondition(empNameHeading);
	    return empNameHeading.getText().trim();
	
}

public String getTxtheadindPersnlDetls() {
	return headindPersnlDetls.getText();	
}
public String getpIMTitleText() {
	return pIMTitle.getText();
}
}
