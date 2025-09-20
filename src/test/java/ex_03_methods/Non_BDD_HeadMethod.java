package ex_03_methods;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class Non_BDD_HeadMethod
{
    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test

    public void NonBDD_Style()
    {
        String pincode = "244716";

        r = RestAssured.given();
        r.baseUri("https://api.zippopotam.us");
        r.basePath("/IN/" + pincode);

        response = r.when().log().all().head();

        vr = response.then().log().all();
        vr.statusCode(200);
    }

}
