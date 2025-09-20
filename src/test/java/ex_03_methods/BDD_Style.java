package ex_03_methods;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
public class BDD_Style {

    @Test
    public void get_BDD()
    {
        String pincode = "244716";
        RestAssured.given()
                            .baseUri("https://api.zippopotam.us")
                            .basePath("/IN/" + pincode)
                    .when()
                            .log().all().get()
                    .then()
                            .log().all().statusCode(200);
    }
}
