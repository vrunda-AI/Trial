package engine;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import static PropertiesUtil.PropertiesUtils.*;

public class BaseClass {
	Keyword keyword=new Keyword();
	@BeforeTest
	public void setUp() {
		keyword.launchBrowser("chrome");
		keyword.launchURL(getValueFromPropertiesFile(envDataFilePath,"appUrlQA"));
	}
	//@AfterMethod
	public void tearDown() {
		keyword.driver.quit();
	}
}
