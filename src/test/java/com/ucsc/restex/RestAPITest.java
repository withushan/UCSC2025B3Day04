package com.ucsc.restex;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RestAPITest {


    @BeforeClass
    public void setupBaseURI() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    public void verifyThatListAllTheUsers() {

        given()
                .when()
                .get("users?page=2")
                .then()
                .assertThat()
                .statusCode(200)//201
                .log().all();
    }



    @Test
    public void verifyThatUserIsCreated() {
        String body = """
        {
            "name": "morpheus",
            "job": "leader"
        }
        """;

        given()
                .header("x-api-key", "reqres-free-v1" )
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("users")
                .then()
                .assertThat()
                .statusCode(201)
                .body("name", equalTo("morpheus"))
                .log().all();
    }
}


