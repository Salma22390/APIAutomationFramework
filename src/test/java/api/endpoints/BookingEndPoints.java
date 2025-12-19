package api.endpoints;

import static io.restassured.RestAssured.*;

import api.payload.BookingPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BookingEndPoints {

	public static Response createBooking(BookingPayload payload) {

	    return given()
	            .contentType(ContentType.JSON)
	            .header("Accept", "application/json")  
	            .body(payload)
	            .log().all()
	    .when()
	            .post(Routes.create_booking);
	}

    public static Response getBooking(int id) {
       Response response= given()
    		   
    		   .header("Accept", "application/json")  
    		   .pathParam("id", id)
        .when()
                .get(Routes.get_booking);
       return response;
    }
    
    // Get all bookings
    public static Response getAllBookings() {
        Response response= given()
        .when()
                .get(Routes.get_all_booking);
        
        return response;
    }
    // Get all booking(filter by name)
    public static Response getBookingsWithFilter(String key, String value) {
        Response response= given().queryParam(key, value)
                .when().get(Routes.get_all_booking);
        
        return response;
    }
    
    //Update Booking(PUT)
    public static Response updateBooking(int id, BookingPayload payload, String token) {
    	 Response response= given()
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .cookie("token", token)
               .header("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                .pathParam("id", id)
                .body(payload)
        .when()
                .put(Routes.update_booking);
    	 return response;
    }

    public static Response partialUpdateBooking(int id, BookingPayload payload, String token) {
    	 Response response= given()
    			 .contentType(ContentType.JSON)
                 .header("Accept", "application/json")
                 .cookie("token", token)
                .header("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
                 .pathParam("id", id)
                 .body(payload)
        .when()
                .patch(Routes.partial_update_booking);
    	 return response;
    }

    public static Response deleteBooking(int id, String token) {
    	 Response response=given()
    			 .pathParam("id", id)
    			 .cookie("token", token)
                 .header("Authorization", "Basic YWRtaW46cGFzc3dvcmQ=")
        .when()
                .delete(Routes.delete_booking);
    	 
    	 return response;
    }
}
