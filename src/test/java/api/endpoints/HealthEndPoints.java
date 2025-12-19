package api.endpoints;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class HealthEndPoints {

    public static Response checkHealth() {
       Response response= given()
        .when()
            .get(Routes.health);
       
       return response;
    }
}
