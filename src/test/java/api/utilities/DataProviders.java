package api.utilities;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.testng.annotations.DataProvider;
import java.io.FileReader;
import java.io.IOException;

import api.payload.BookingPayload;
import api.payload.BookingDates;

public class DataProviders {

	@DataProvider(name = "bookingData")
	public Object[][] getBookingData() throws Exception {

	    JSONParser parser = new JSONParser();
	    JSONArray jsonArray = (JSONArray) parser.parse(
	        new FileReader("testData/bookingData.json")
	    );

	    Object[][] data = new Object[jsonArray.size()][1];

	    for (int i = 0; i < jsonArray.size(); i++) {
	        JSONObject obj = (JSONObject) jsonArray.get(i);

	        BookingDates dates = new BookingDates();
	        JSONObject datesObj = (JSONObject) obj.get("bookingdates");
	        dates.setCheckin(datesObj.get("checkin").toString());
	        dates.setCheckout(datesObj.get("checkout").toString());

	        BookingPayload payload = new BookingPayload();
	        payload.setFirstname(obj.get("firstname").toString());
	        payload.setLastname(obj.get("lastname").toString());
	        payload.setTotalprice(Integer.parseInt(obj.get("totalprice").toString()));
	        payload.setDepositpaid(Boolean.parseBoolean(obj.get("depositpaid").toString()));
	        payload.setBookingdates(dates);
	        payload.setAdditionalneeds(obj.get("additionalneeds").toString());

	        data[i][0] = payload;
	    }
	    return data;
	}
}
