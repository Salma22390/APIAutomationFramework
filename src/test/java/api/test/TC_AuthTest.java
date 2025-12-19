package api.test;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import api.endpoints.AuthEndPoints;
import api.payload.AuthPayload;
import api.utilities.BaseClass;
import api.utilities.ExtentLogger;
import api.utilities.ExtentReportManager;
import io.restassured.response.Response;

public class TC_AuthTest extends BaseClass {

    public static String token;

    @Test(priority = 0)
    public void generateAuthToken() {

        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Generate Auth Token")
        );

        AuthPayload payload = new AuthPayload();
        payload.setUsername("admin");
        payload.setPassword("password123");

        ExtentLogger.logRequest(payload);

        Response response = AuthEndPoints.generateToken(payload);
        ExtentLogger.logResponse(response.asPrettyString());

        AssertJUnit.assertEquals(response.getStatusCode(), 200);
        ExtentLogger.pass("Status code verified as 200");

        token = response.jsonPath().getString("token");
        Assert.assertNotNull(token);
        ExtentLogger.pass("Auth token generated successfully");
    }
}
