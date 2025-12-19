package api.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.initReport();
    }

    @Override
    public void onFinish(ITestContext context) {
        if (ExtentReportManager.extent != null) {
            ExtentReportManager.extent.flush();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentLogger.fail(result.getThrowable().toString());
    }
}
