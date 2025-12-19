package api.utilities;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;

public class BaseClass {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ReadConfig.getProperty("base_url");
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
