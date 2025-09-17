package com.Pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import engine.Keyword;

public class LoginPage {
	Logger log = Logger.getLogger(LoginPage.class);
	@FindBy(css = "input[name='username']")
	WebElement userNametxtBx;

	@FindBy(css = "input[name='password']")
	WebElement passwordTxtBx;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement loginBtn;

	@FindBy(css = "p.oxd-text.oxd-text--p.orangehrm-login-forgot-header")
	WebElement forgotPaswrdLink;

	@FindBy(css = "h5.oxd-text.oxd-text--h5.orangehrm-login-title")
	WebElement loginTitlText;

	@FindBy(css = "h6.oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module")
	WebElement dashBoard;

	@FindBy(css = "i.oxd-icon.bi-caret-down-fill.oxd-userdropdown-icon")
	WebElement logoutDrop;

	@FindBy(css = "a[href='/web/index.php/auth/logout']")
	WebElement logOut;

	@FindBy(css = "input.oxd-input.oxd-input--active")
	WebElement resetPwUserName;

	@FindBy(css = "button[type='submit']")
	WebElement resetPasswrdBtn;

	@FindBy(css = "h6.oxd-text.oxd-text--h6.orangehrm-forgot-password-title")
	WebElement aftrResetPwText;

	@FindBy(css = "div.orangehrm-login-footer-sm")
	WebElement loginFooter;

	@FindBy(xpath = "//div[@class='orangehrm-login-logo']")

	WebElement rightSideLogo;

	// Initialitization of WebElement
	public LoginPage() {
		PageFactory.initElements(Keyword.driver, this);
	}

	public void enterUserName(String userName) {
		
		userNametxtBx.sendKeys(userName);
	}

	public void enterPassword(String password) {
		passwordTxtBx.sendKeys(password);
	}

	public void clickOnLoginBtn() {
		loginBtn.click();
	}

	public void clickOnForgtPwLink() {
		forgotPaswrdLink.click();
	}

	public String getLoginTitle() {
		return loginTitlText.getText();
	}

	public String PresenceOfDashboard() {
		String actualText = dashBoard.getText();
		return actualText;
	}

	public void waitForElementToBeVisible() {
		Keyword.wait.until(ExpectedConditions.visibilityOf(userNametxtBx));
	}

	public void clickOnLogOutDrop() {
		logoutDrop.click();
	}

	public void clickOnLogOut() {
		logOut.click();
	}

	public void clickOnforgotPaswrdLink() {
		forgotPaswrdLink.click();
	}

	public void enterUserNameToResetPw(String userName) {
		resetPwUserName.sendKeys(userName);
	}

	public void clickOnResetPasswordBtn() {
		resetPasswrdBtn.click();
	}

	public String getaftrResetPwText() {
		return aftrResetPwText.getText();
	}

	public void toCheckPresensOfLoginFooter() {
		try {

			boolean isPresent = loginFooter.isDisplayed();
			Assert.assertTrue(isPresent);
			log.info("Test passed: loginFooter is present and visible.");

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Test failed: loginFooter is not present or visible.");
		}
	}

	public void isRightSideLogoPresent() {

		try {

			boolean isPresent = rightSideLogo.isDisplayed();
			Assert.assertTrue(isPresent);
			log.info("Test passed: Right side logo is present and visible.");

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Test failed: Right side logo is not present or visible.");
		}
	}

}


