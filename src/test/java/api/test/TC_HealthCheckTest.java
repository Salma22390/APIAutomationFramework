package api.test;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import api.endpoints.HealthEndPoints;
import api.utilities.BaseClass;
import api.utilities.ExtentLogger;
import api.utilities.ExtentReportManager;
import io.restassured.response.Response;

public class TC_HealthCheckTest extends BaseClass {

    @Test(priority = 8)
    public void healthCheckTest() {

        // Create Extent test
        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Health Check API Test")
        );

        ExtentLogger.info("Sending Health Check request");

        Response response = HealthEndPoints.checkHealth();

        // Log response
        ExtentLogger.logResponse(response.asPrettyString());

        AssertJUnit.assertEquals(response.getStatusCode(), 201);
        ExtentLogger.pass("Health check successful with status code 201");
    }
}
