package TestCases;

import static PropertiesUtil.PropertiesUtils.envDataFilePath;
import static PropertiesUtil.PropertiesUtils.getValueFromPropertiesFile;

import java.time.Duration;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.Pages.LoginPage;
import engine.BaseClass;
import engine.Keyword;

public class LoginPageTC extends BaseClass {
	private static final Logger log = Logger.getLogger(LoginPageTC.class);
	Keyword keyword = new Keyword();

	@Test
	public void toVarifySuccessfulLogin() {
		LoginPage loginPage = new LoginPage();
//		String actualLoginTitle = loginPage.getLoginTitle();
//		Assert.assertEquals(actualLoginTitle, "Login", "Login Page Not Found");
		keyword.implicitWait();
		loginPage.enterUserName(getValueFromPropertiesFile(envDataFilePath, "userName"));
		loginPage.enterPassword(getValueFromPropertiesFile(envDataFilePath, "password"));
		loginPage.clickOnLoginBtn();
String expectedDashboardLink="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		String actualDashbrdLink =keyword.driver.getCurrentUrl() ;
		Assert.assertEquals(actualDashbrdLink, expectedDashboardLink, "Dashboard Page Not Found");
//loginPage.clickOnLogOutDrop();
//loginPage.clickOnLogOut();
	}

	public void toVarifySuccessfulFotgotPasswordLink() {
		LoginPage loginPage = new LoginPage();
		Keyword.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		loginPage.clickOnForgtPwLink();
		loginPage.enterUserNameToResetPw(getValueFromPropertiesFile(envDataFilePath, "userName"));
		loginPage.clickOnResetPasswordBtn();
		String actualTxtAftrResetPW = loginPage.getaftrResetPwText();
		Assert.assertEquals(actualTxtAftrResetPW, "Reset Password link sent successfully");
		Keyword.driver.quit();
	}

	@Test
	public void toVarifyLoginFooter() {
		LoginPage loginPage = new LoginPage();
		Keyword.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		loginPage.toCheckPresensOfLoginFooter();
	}

	@Test
	public void toVarifyRightSideLogo() {
		LoginPage loginPage = new LoginPage();
		Keyword.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		loginPage.isRightSideLogoPresent();
	}
}
