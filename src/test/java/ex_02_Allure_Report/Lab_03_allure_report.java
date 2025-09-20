package ex_02_Allure_Report;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class Lab_03_allure_report {
    String pincode;

    @Test
    public void TC1_Valid()
    {
    pincode = "244716";
    RestAssured.given()
                    .baseUri("https://api.zippopotam.us")
                    .basePath("/IN/" + pincode)
                .when()
                    .log().all().get()
                .then()
                    .log().all().statusCode(200);
    }

    @Test
    public void TC2_InValid()
    {
    pincode = "@";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" + pincode)
                .when()
                .log().all().get()
                .then()
                .log().all().statusCode(404);
    }

    @Test
    public void TC3_InValid()
    {
    pincode = " ";
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" + pincode)
                .when()
                .log().all().get()
                .then()
                .log().all().statusCode(404);
    }
}
