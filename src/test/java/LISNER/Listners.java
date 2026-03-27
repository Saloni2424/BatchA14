package LISNER;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listners {
	
	public class smaple  implements ITestListener{

		@Override
		public void onTestStart(ITestResult result) {
			System.out.println("onTestStart");
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			System.out.println("OnTestScuccess");
		}

		@Override
		public void onTestFailure(ITestResult result) {
			System.out.println("Ontestfailure");
		}

		@Override
		public void onTestSkipped(ITestResult result) {
			System.out.println("ontestskipped");
		}

		@Override
		public void onStart(ITestContext context) {
			System.out.println("onstart");
			
		}

		@Override
		public void onFinish(ITestContext context) {
			System.out.println("onfinish");
		}
		
	
		
	}

}
