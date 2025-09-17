package TestCases;

import java.time.Duration;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Pages.PIM_Page;

import engine.BaseClass;
import engine.Keyword;

public class PIM_PageTC2 extends BaseClass {
	LoginPageTC logintc=new LoginPageTC();
	private static final Logger log = Logger.getLogger(LoginPageTC.class);
	Keyword keyword = new Keyword();
	
	@Test
	public void varifyUserCanSuccessfullyAddWithAllField() {
		logintc.toVarifySuccessfulLogin();
		PIM_Page pimPage = new PIM_Page();
		
		String randomStrgFristName = keyword.randomString();
		String randomStrgMiddleName = keyword.randomString();
		String randomStrgLastName = keyword.randomString();
		String randomId=keyword.randomNumber();
		
		Keyword.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		pimPage.clickPIM();
		pimPage.clickAddBtn();
		pimPage.enterEmpFirstName(randomStrgFristName);
		pimPage.enterEmpMiddleName(randomStrgMiddleName);
		pimPage.enterEmpLastName(randomStrgLastName);
		pimPage.doClearOldId();
		pimPage.enterEmpId(randomId);
		pimPage.clickOnSaveBtn();
		//keyword.implicitWait();
		
		String actualFullNameElement=pimPage.getEmpNameHeading();
		
	String expectedFullName = randomStrgFristName + "" + randomStrgLastName;
//		Assert.assertEquals(actualFullNameElement.trim(), expectedFullName.trim(),"not matched");
		
		System.out.println("Actual: " + actualFullNameElement);
		System.out.println("Expected: " + expectedFullName);
		
		String actualPersnlDetl=pimPage.getTxtheadindPersnlDetls();
		Assert.assertEquals(actualPersnlDetl, "Personal Details","Personal Details text Not matched");
	}
}
