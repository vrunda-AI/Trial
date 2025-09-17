package stepDefinations;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import static PropertiesUtil.PropertiesUtils.*;
import TestCases.LoginPageTC;
import engine.BaseClass;
import engine.Keyword;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Admin_AddNewUser_StpDefination extends BaseClass {
	private static final Logger log = Logger.getLogger(Admin_AddNewUser_StpDefination.class);
	Keyword keyword = new Keyword();

	@When("user should be logged in")
	public void user_should_be_logged_in() {
		LoginPageTC login = new LoginPageTC();
		login.toVarifySuccessfulLogin();
		log.info("login into the application");
	}

	@When("Click on Admin Module")
	public void click_on_admin_module() {
		keyword.implicitWait();
		//keyword.waitElementTobePresent("xpath", getValueFromPropertiesFile(locatorFilePath, "AdminBtn"));
		keyword.performClick("xpath", getValueFromPropertiesFile(locatorFilePath, "Admin"));
		log.info("Click on admin module");
	}

	@When("User Click on Add Btn to add user")
	public void clickOnAddbtn() {
		keyword.performClick("xpath", getValueFromPropertiesFile(locatorFilePath, "AddAdmin"));
		log.info(" Click on Add Btn");
	}

	@When("The user selects user role {string}")
	public void userRoleSecection(String roleName) {
		keyword.performClick("xpath", getValueFromPropertiesFile(locatorFilePath, "UserRoleSelect"));

		// Construct dynamic key from roleName
		String optionKey = roleName + "option";

		// Click the corresponding role option
		keyword.performClick("xpath", getValueFromPropertiesFile(locatorFilePath, optionKey));
		log.info("The user has selected user role")	;
	}

	@When("The user enters employee name {string}")
	public void enterEmpName(String empName) {
		keyword.implicitWait();
		keyword.enterText("xpath", getValueFromPropertiesFile(locatorFilePath, "EmpName"), empName);
		log.info(" user entered employee name");
	}

	@When("The user enters username {string}")
	public void enterUsername(String userName) {
		keyword.enterText("xpath", getValueFromPropertiesFile(locatorFilePath, "UsernameAdmin"), userName);
		log.info("user entered username ");
	}

	@When("The user selects status {string}")
	public void selects_status(String status) {
	
		keyword.driver.findElement(By.xpath("//label[text()='Status']/following::div[@class='oxd-select-wrapper'][1]")).click();

	    String optionXpath = String.format("//div[@role='option']//span[text()='%s']", status);
	    keyword. driver.findElement(By.xpath(optionXpath)).click();
	}

	@When("The user enters password {string}")
	public void enters_password(String password) {
		keyword.enterText("xpath", getValueFromPropertiesFile(locatorFilePath, "PasswordAdmin"), password);
		log.info("user entered password ");
	}

	@When("The user confirms password {string}")
	public void confirms_password(String password) {
		keyword.enterText("xpath", getValueFromPropertiesFile(locatorFilePath, "ConfirmedPassword"), password);
		log.info("user confirmed password ");
	}

	@When("The user clicks the Save button")
	public void clickOnSaveBtn() {
		keyword.performClick("xpath", getValueFromPropertiesFile(locatorFilePath, "SaveBtnAdmin"));
		log.info("user clicked the Save button");
	}

	//@Then("A success message should be displayed")
//	public void a_success_message_should_be_displayed() {
//		    WebElement successToast = keyword.wait.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.cssSelector("div.oxd-toast.oxd-toast--success")
//		    ));
//		   Assert. assertTrue(successToast.isDisplayed(), "Success message not displayed");
//		}

	

	@Then("The new user {string} should appear in the user list")
	public void newUser_should_appear_in_userList(String expectedUsername) {
		keyword.waitForVisibilityOfElementLocated("xpath", getValueFromPropertiesFile(locatorFilePath, "UserTable"));
		// Construct dynamic XPath based on the username
		String dynamicXpath = "//div[@class='oxd-table-cell' and text()='" + expectedUsername + "']";
		boolean isUserPresent = keyword.isElementDisplayed("xpath",dynamicXpath);
		Assert.assertTrue(isUserPresent, "The user '" + expectedUsername + "' is not present in the user list.");
		log.info("user appeared in the user list");
	}
}
