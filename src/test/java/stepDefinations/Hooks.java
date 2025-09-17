package stepDefinations;

import engine.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    BaseClass baseClass = new BaseClass();

	@Before
    public void setupBrowserAndApp() {
		baseClass.setUp();  // Reusing  TestNG BaseClass logic
    }

   // @After
    public void tearDown() {
		baseClass.tearDown();  // Quit browser
    }
}
