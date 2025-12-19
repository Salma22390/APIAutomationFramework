package api.endpoints;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthEndPoints {

    public static Response generateToken(Object payload) {
     Response response=given()
                .contentType(ContentType.JSON)
                .body(payload)
        .when()
                .post(Routes.auth);
     
     return response;
    }
}
