package api.test;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.endpoints.BookingEndPoints;
import api.payload.BookingDates;
import api.payload.BookingPayload;
import api.utilities.BaseClass;
import api.utilities.DataProviders;
import api.utilities.ExtentLogger;
import api.utilities.ExtentReportManager;
import io.restassured.response.Response;

public class TC_BookingTests extends BaseClass {

    int bookingId;
    BookingPayload payload;

    @BeforeClass
    public void setupAuth() {
        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Auth Setup")
        );
        TC_AuthTest authTest = new TC_AuthTest();
        authTest.generateAuthToken();
        ExtentLogger.pass("Auth token generated successfully");
    }

    //CREATE BOOKING 
    @Test(priority = 1, dataProvider = "bookingData", dataProviderClass = DataProviders.class)
    public void createBookingTest(BookingPayload bookingPayload) {

        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Create Booking Test")
        );

        ExtentLogger.logRequest(bookingPayload);

        Response response = BookingEndPoints.createBooking(bookingPayload);
        ExtentLogger.logResponse(response.asPrettyString());

        AssertJUnit.assertEquals(response.getStatusCode(), 200);
        ExtentLogger.pass("Status code verified as 200");

        bookingId = response.jsonPath().getInt("bookingid");
        ExtentLogger.pass("Booking created with ID: " + bookingId);
    }

    //GET BOOKING BY ID 
    @Test(priority = 2, dependsOnMethods = "createBookingTest")
    public void getBookingById() {

        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Get Booking By ID")
        );

        Response res = BookingEndPoints.getBooking(bookingId);
        ExtentLogger.logResponse(res.asPrettyString());

        AssertJUnit.assertEquals(res.getStatusCode(), 200);
        ExtentLogger.pass("Status code verified as 200");
        ExtentLogger.pass("Booking retrieved successfully for ID: " + bookingId);
    }

    //GET ALL BOOKINGS
    @Test(priority = 3)
    public void getAllBookings() {

        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Get All Bookings")
        );

        Response response = BookingEndPoints.getAllBookings();

        AssertJUnit.assertEquals(response.getStatusCode(), 200);
        ExtentLogger.pass("Status code verified as 200");
        

        List<Map<String, Object>> bookings =
                response.jsonPath().getList("$");

        AssertJUnit.assertTrue(bookings.size() > 0);
        ExtentLogger.pass("Bookings list is not empty");

        AssertJUnit.assertTrue(
            bookings.stream().allMatch(b -> b.containsKey("bookingid"))
        );
        ExtentLogger.pass("All records contain bookingid");
        ExtentLogger.logResponse(response.asPrettyString());
    }
 // GET BOOKINGS BY NAME 
    @Test(priority = 4, dependsOnMethods = "createBookingTest")
    public void getBookingByName() {
    	  ExtentLogger.setTest(
    	            ExtentReportManager.extent.createTest("Get Booking(filter By Name)") );

        Response response = BookingEndPoints.getBookingsWithFilter("Jane","Smith");


        AssertJUnit.assertEquals(response.getStatusCode(), 200);
        ExtentLogger.pass("Status code verified as 200");

        List<Map<String, Object>> bookings = response.jsonPath().getList("$");

        AssertJUnit.assertTrue(bookings.size() > 0);
        ExtentLogger.pass("Bookings found for filter");

        AssertJUnit.assertTrue(bookings.stream().allMatch(b -> b.containsKey("bookingid")) );
        ExtentLogger.pass("All filtered results contain bookingid");
        
        ExtentLogger.logResponse(response.asPrettyString());
    }


    // UPDATE BOOKING (PUT) 
    @Test(priority = 5, dependsOnMethods = "createBookingTest")
    public void updateBooking() {

        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Update Booking (PUT)")
        );

        payload = new BookingPayload();
        payload.setFirstname("Updated");
        payload.setLastname("User");
        payload.setTotalprice(600);
        payload.setDepositpaid(true);

        BookingDates dates = new BookingDates();
        dates.setCheckin("2025-12-20");
        dates.setCheckout("2025-12-25");
        payload.setBookingdates(dates);
        payload.setAdditionalneeds("Dinner");

        ExtentLogger.logRequest(payload);

        String authToken = TC_AuthTest.token;
        Assert.assertNotNull(authToken);
        ExtentLogger.pass("Auth token validated");

        Response response =
                BookingEndPoints.updateBooking(bookingId, payload, authToken);

        ExtentLogger.logResponse(response.asPrettyString());
        AssertJUnit.assertEquals(response.getStatusCode(), 200);
        ExtentLogger.pass("Status code verified as 200");
        
        ExtentLogger.pass("Booking updated successfully");

        Response getRes = BookingEndPoints.getBooking(bookingId);
        ExtentLogger.logResponse(getRes.asPrettyString());

        AssertJUnit.assertEquals(getRes.jsonPath().getString("firstname"), "Updated");
        AssertJUnit.assertEquals(getRes.jsonPath().getString("lastname"), "User");
        ExtentLogger.pass("Updated values verified");
    }

    // PARTIAL UPDATE (PATCH) 
    @Test(priority = 6, dependsOnMethods = "updateBooking")
    public void partialUpdateBooking() {

        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Partial Update Booking (PATCH)") );

        payload = new BookingPayload();
        payload.setFirstname("PartiallyUpdated");
        ExtentLogger.logRequest(payload);

        Response response =
                BookingEndPoints.partialUpdateBooking(bookingId, payload, TC_AuthTest.token);

        ExtentLogger.logResponse(response.asPrettyString());
        AssertJUnit.assertEquals(response.getStatusCode(), 200);
        ExtentLogger.pass("Status code verified as 200");
        ExtentLogger.pass("Partial update successful");

        Response getRes = BookingEndPoints.getBooking(bookingId);
        AssertJUnit.assertEquals(getRes.jsonPath().getString("firstname"), "PartiallyUpdated");
        ExtentLogger.pass("Partial update verified via GET");
    }

    //DELETE BOOKING --
    @Test(priority = 7)
    public void deleteBooking() {

        ExtentLogger.setTest(
            ExtentReportManager.extent.createTest("Delete Booking")
        );

        Response response =
                BookingEndPoints.deleteBooking(bookingId, TC_AuthTest.token);

        ExtentLogger.logResponse(response.asPrettyString());
        AssertJUnit.assertEquals(response.getStatusCode(), 201);
        ExtentLogger.pass("Status code verified as 200");
        ExtentLogger.pass("Booking deleted successfully");
    }
}
