package listenersUtils;

import org.testng.ITestResult;

import engine.Keyword;


public class MyListeners {
	Keyword keyword=new Keyword();
	public void onTestFailure(ITestResult result) {
		//keyword.takeScreenshot();
		
	}
public void onTestSuccess(ITestResult result) {
	//keyword.takeScreenshot();
}
}
