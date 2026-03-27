package LISNER;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import BaeClass.DWSLOgin;

public class TakeScreenShotWith  extends DWSLOgin implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onteststart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("ontestsucess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("on testfailure");
	}

	@Override
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void onTestSkipped(ITestResult result) {
		System.out.println("ontestskipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onstart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onfinishhhb");
	}
	
}
