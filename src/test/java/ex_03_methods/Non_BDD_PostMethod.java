package ex_03_methods;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class Non_BDD_PostMethod
{

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test

    public void Non_BDD_POST()
    {
        String payload =   "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"    \n" +
                "}";

        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/auth");
        r.contentType(ContentType.JSON);
        r.body(payload).log().all();

        response = r.when().log().all().post();

        vr = response.then().log().all();
        vr.statusCode(200);
    }
}