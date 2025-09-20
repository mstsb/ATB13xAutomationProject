package ex_03_methods;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class Non_BDD_PutMethod
{
    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

@Test

public void Put_Method()
{
    String bookingId = "361";
    String token = "769dcd595994635";
    String payload = "{\n" +
            "    \"firstname\" : \"Tanuja\",\n" +
            "    \"lastname\" : \"Bisht\",\n" +
            "    \"totalprice\" : 3000,\n" +
            "    \"depositpaid\" : true,\n" +
            "    \"bookingdates\" : {\n" +
            "        \"checkin\" : \"2018-08-01\",\n" +
            "        \"checkout\" : \"2019-08-02\"\n" +
            "    },\n" +
            "    \"additionalneeds\" : \"Breakfast\"\n" +
            "}";

    r = RestAssured.given();
    r.baseUri("https://restful-booker.herokuapp.com");
    r.basePath("/booking/" + bookingId );
    r.contentType(ContentType.JSON);
    r.cookie("token",token);
    r.body(payload).log().all();

    response = r.when().log().all().put();

    vr = response.then().log().all();
    vr.statusCode(200);
}
}
