package featureRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



	@CucumberOptions(features="src/test/resources",glue="stepDefinations",
			dryRun=false,
			plugin = {
            "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" })
	public class FeatureRunner extends AbstractTestNGCucumberTests{
}
