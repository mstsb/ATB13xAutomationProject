package Test_Assertion;
import io.restassured.RestAssured;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.*;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.http.ContentType;

public class Assertj_Assertion {
    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    Integer bookingId;

@Test
    public void test()
{
    String payload = "{\n" +
            "    \"firstname\" : \"Tanuja\",\n" +
            "    \"lastname\" : \"Singh\",\n" +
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
    r.basePath("/booking");
    r.contentType(ContentType.JSON);
    r.body(payload).log().all();

    response = r.when().log().all().post();
    bookingId = response.then().extract().path("bookingid");
    String firstname = response.then().extract().path("booking.firstname");
    String lastname = response.then().extract().path("booking.lastname");

    assertThat(firstname).isEqualTo("Tanuja").isNotBlank().isNotEmpty();
    assertThat(bookingId).isNotZero().isNotNull();
    assertThat(lastname).isNotEmpty().isNotBlank().isEqualTo("Singh");

    vr = response.then().log().all();
    vr.statusCode(200);
}
}
