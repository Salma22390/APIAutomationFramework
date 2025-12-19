package api.utilities;

import com.aventstack.extentreports.ExtentTest;

public class ExtentLogger {

    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static void setTest(ExtentTest test) {
        extentTest.set(test);
    }

    private static ExtentTest getTest() {
        if (extentTest.get() == null) {
            throw new RuntimeException(
                "ExtentTest is NULL. Did you forget ExtentLogger.setTest()?"
            );
        }
        return extentTest.get();
    }

    public static void info(String message) {
        getTest().info(message);
    }

    public static void pass(String message) {
        getTest().pass(message);
    }

    public static void fail(String message) {
        getTest().fail(message);
    }

    public static void logRequest(Object payload) {
        getTest().info("<b>Request Payload:</b><pre>" + payload + "</pre>");
    }

    public static void logResponse(String response) {
        getTest().info("<b>Response Body:</b><pre>" + response + "</pre>");
    }
}
