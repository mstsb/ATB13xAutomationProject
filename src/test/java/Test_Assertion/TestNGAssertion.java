package Test_Assertion;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssertion {

RequestSpecification r;
Response response;
ValidatableResponse vr;
Integer bookingId;

@Test
    public void CreateBooking_Post()
{
    String payload = "{\n" +
            "    \"firstname\" : \"Tanuja\",\n" +
            "    \"lastname\" : \"Singh\",\n" +
            "    \"totalprice\" : 111,\n" +
            "    \"depositpaid\" : true,\n" +
            "    \"bookingdates\" : {\n" +
            "        \"checkin\" : \"2025-01-01\",\n" +
            "        \"checkout\" : \"2025-01-05\"\n" +
            "    },\n" +
            "    \"additionalneeds\" : \"Breakfast\"\n" +
            "}";

    r = RestAssured.given();
    r.baseUri("https://restful-booker.herokuapp.com");
    r.basePath("/booking");
    r.contentType(ContentType.JSON);
    r.body(payload).log().all();

    response = r.when().log().all().post();

    bookingId = response.then().extract().path("bookingid");
    String firstname = response.then().extract().path("booking.firstname");
    String lastname = response.then().extract().path("booking.lastname");

    Assert.assertEquals(firstname,"Tanuja");
    Assert.assertEquals(lastname,"Singh");
    Assert.assertNotNull(bookingId);

    vr = response.then().log().all();
    vr.statusCode(200);
}
}
