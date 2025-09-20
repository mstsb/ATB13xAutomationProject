package com.google.sample.ex_01_RA_Basics;

import io.restassured.RestAssured;

import java.util.Scanner;

public class Lab_02 {
    public static void main(String[] args) {
        System.out.println("Enter pin");
        Scanner sc = new Scanner(System.in);
        String pin = sc.next();
        RestAssured.given()
                            .baseUri("https://api.zippopotam.us")
                            .basePath("/IN/" + pin)
                    .when()
                            .log().all().get()
                    .then()
                            .log().all().statusCode(200);
    }
}
