package ex_03_methods;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class Non_BDD_Delete_Method
{
    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test

    public void Delete_Method()
    {
        String bookingId = "270";
        String token = "67d52c644f551f4";



        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" + bookingId );
        r.contentType(ContentType.JSON);
        r.cookie("token",token);


        response = r.when().log().all().delete();

        vr = response.then().log().all();
        vr.statusCode(201);
    }
}
