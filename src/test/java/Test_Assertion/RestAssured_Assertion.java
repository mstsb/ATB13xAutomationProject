package Test_Assertion;

import groovy.json.JsonOutput;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

public class RestAssured_Assertion {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    String token;
    Integer bookingId;

    @Test
     public void CreateBooking_Post()
    {
        String payload = " {\n" +
                "    \"firstname\" : \"Tanuja\",\n" +
                "    \"lastname\" : \"Singh\",\n" +
                "    \"totalprice\" : 3000,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-08-01\",\n" +
                "        \"checkout\" : \"2019-08-02\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "} ";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking");
        r.contentType(ContentType.JSON);
        r.body(payload).log().all();

        response = r.when().log().all().post();

        vr = response.then().log().all();
        vr.statusCode(200);

        vr.body("bookingid",Matchers.notNullValue());
        vr.body("booking.firstname",Matchers.equalTo("Tanuja"));
        vr.body("booking.lastname",Matchers.equalTo("Singh"));
        vr.body("booking.depositpaid",Matchers.equalTo(true));
    }

}
